import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'app-user-form',
  templateUrl: './user-form.component.html',
  styleUrls: ['./user-form.component.css']
})
export class UserFormComponent implements OnInit {
  userForm: FormGroup;
  isEditMode = false;
  userId?: number;
  isLoading = false;
  errorMessage = '';

  constructor(private fb: FormBuilder, private userService: UserService,
              private route: ActivatedRoute, private router: Router) {
    this.userForm = this.fb.group({
      nom: ['', Validators.required],
      prenom: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      login: ['', Validators.required],
      password: [''],
      isActive: [true]
    });
  }

  ngOnInit(): void {
    const id = this.route.snapshot.params['id'];
    if (id) {
      this.isEditMode = true;
      this.userId = +id;
      this.loadUser(this.userId);
    } else {
      this.userForm.get('password')?.setValidators([Validators.required, Validators.minLength(6)]);
    }
  }

  loadUser(id: number): void {
    this.isLoading = true;
    this.userService.getUserById(id).subscribe({
      next: (user) => {
        this.userForm.patchValue(user);
        this.isLoading = false;
      },
      error: () => { 
        this.errorMessage = 'Erreur de chargement'; 
        this.isLoading = false; 
      }
    });
  }

  onSubmit(): void {
    if (this.userForm.invalid) return;
    this.isLoading = true;
    const userData = this.userForm.value;
    if (this.isEditMode && !userData.password) delete userData.password;

    const obs = this.isEditMode && this.userId 
      ? this.userService.updateUser(this.userId, userData)
      : this.userService.createUser(userData);

    obs.subscribe({
      next: () => { 
        this.isLoading = false; 
        this.router.navigate(['/users']); 
      },
      error: (err) => {
        this.isLoading = false;
        this.errorMessage = err.error?.message || "Erreur lors de l'enregistrement";
      }
    });
  }

  cancel(): void { 
    this.router.navigate(['/users']); 
  }
}