import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { User } from '../../models/user.model';
import { UserService } from '../../services/user.service';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-user-list',
  templateUrl: './user-list.component.html',
  styleUrls: ['./user-list.component.css']
})
export class UserListComponent implements OnInit {
  users: User[] = [];
  isLoading = false;
  searchTerm = '';
  Math = Math;

  constructor(private userService: UserService, private authService: AuthService, private router: Router) {}

  ngOnInit(): void { this.loadUsers(); }

  loadUsers(): void {
    this.isLoading = true;
    this.userService.getAllUsers().subscribe({
      next: (users) => { this.users = users; this.isLoading = false; },
      error: () => this.isLoading = false
    });
  }

  editUser(id: number): void { this.router.navigate(['/users/edit', id]); }

  deleteUser(id: number): void {
    if (confirm('Supprimer cet utilisateur ?')) {
      this.userService.deleteUser(id).subscribe({ next: () => this.loadUsers() });
    }
  }

  toggleUserStatus(user: User): void {
    if (!user.id) return;
    const obs = user.isActive ? this.userService.deactivateUser(user.id) : this.userService.activateUser(user.id);
    obs.subscribe({ next: () => this.loadUsers() });
  }

  addUser(): void { this.router.navigate(['/users/new']); }

  logout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }
}