package com.app.projet2.service;

import com.app.projet2.dto.UserRequestDTO;
import com.app.projet2.dto.UserResponseDTO;
import com.app.projet2.entity.User;
import com.app.projet2.exception.DuplicateResourceException;
import com.app.projet2.exception.ResourceNotFoundException;
import com.app.projet2.mapper.UserMapper;
import com.app.projet2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        if (userRepository.existsByLogin(userRequestDTO.getLogin())) {
            throw new DuplicateResourceException("Un utilisateur avec ce login existe déjà");
        }
        if (userRepository.existsByEmail(userRequestDTO.getEmail())) {
            throw new DuplicateResourceException("Un utilisateur avec cet email existe déjà");
        }
        
        User user = userMapper.toEntity(userRequestDTO);
        user.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
        user.setIsActive(userRequestDTO.getIsActive() != null ? userRequestDTO.getIsActive() : true);
        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }
    
    @Transactional(readOnly = true)
    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id: " + id));
        return userMapper.toDto(user);
    }
    
    @Transactional(readOnly = true)
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }
    
    public UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id: " + id));
        
        if (!existingUser.getLogin().equals(userRequestDTO.getLogin()) 
                && userRepository.existsByLogin(userRequestDTO.getLogin())) {
            throw new DuplicateResourceException("Un utilisateur avec ce login existe déjà");
        }
        
        if (!existingUser.getEmail().equals(userRequestDTO.getEmail()) 
                && userRepository.existsByEmail(userRequestDTO.getEmail())) {
            throw new DuplicateResourceException("Un utilisateur avec cet email existe déjà");
        }
        
        existingUser.setNom(userRequestDTO.getNom());
        existingUser.setPrenom(userRequestDTO.getPrenom());
        existingUser.setEmail(userRequestDTO.getEmail());
        existingUser.setLogin(userRequestDTO.getLogin());
        
        if (userRequestDTO.getPassword() != null && !userRequestDTO.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(userRequestDTO.getPassword()));
        }
        
        if (userRequestDTO.getIsActive() != null) {
            existingUser.setIsActive(userRequestDTO.getIsActive());
        }
        
        User updatedUser = userRepository.save(existingUser);
        return userMapper.toDto(updatedUser);
    }
    
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Utilisateur non trouvé avec l'id: " + id);
        }
        userRepository.deleteById(id);
    }
    
    public UserResponseDTO activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id: " + id));
        user.setIsActive(true);
        User activatedUser = userRepository.save(user);
        return userMapper.toDto(activatedUser);
    }
    
    public UserResponseDTO deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id: " + id));
        user.setIsActive(false);
        User deactivatedUser = userRepository.save(user);
        return userMapper.toDto(deactivatedUser);
    }
    
    @Transactional(readOnly = true)
    public java.util.Map<String, Object> getUserStatistics() {
        java.util.Map<String, Object> stats = new java.util.HashMap<>();
        long total = userRepository.count();
        long active = userRepository.countByIsActiveTrue();
        long inactive = userRepository.countByIsActiveFalse();
        
        stats.put("totalUsers", total);
        stats.put("activeUsers", active);
        stats.put("inactiveUsers", inactive);
        stats.put("activePercentage", total > 0 ? (double) active / total * 100 : 0);
        stats.put("inactivePercentage", total > 0 ? (double) inactive / total * 100 : 0);
        
        return stats;
    }
}
