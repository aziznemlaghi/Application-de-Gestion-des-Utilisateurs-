#!/bin/bash

# This script generates all component files for the Angular project

BASE_DIR="/home/claude/user-management-frontend/src/app/components"

# Create Login Component
cat > "$BASE_DIR/login/login.component.ts" << 'EOF'
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {
  loginForm: FormGroup;
  errorMessage: string = '';
  isLoading = false;
  returnUrl: string = '/users';

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.loginForm = this.fb.group({
      login: ['', Validators.required],
      password: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      this.returnUrl = params['returnUrl'] || '/users';
      
      if (this.authService.isAuthenticated()) {
        this.router.navigate([this.returnUrl]);
      }
    });
  }

  onSubmit(): void {
    if (this.loginForm.invalid) {
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';

    this.authService.login(this.loginForm.value).subscribe({
      next: () => {
        this.isLoading = false;
        this.router.navigate([this.returnUrl]);
      },
      error: (error) => {
        this.isLoading = false;
        this.errorMessage = 'Identifiants incorrects';
        console.error('Login error:', error);
      }
    });
  }

  get login() { return this.loginForm.get('login'); }
  get password() { return this.loginForm.get('password'); }
}
EOF

cat > "$BASE_DIR/login/login.component.html" << 'EOF'
<div class="login-container min-h-100 d-flex align-items-center justify-content-center">
  <div class="card login-card shadow-lg">
    <div class="card-header bg-primary text-white text-center py-4">
      <h2 class="mb-0">
        <i class="bi bi-shield-lock me-2"></i>
        Connexion
      </h2>
      <p class="mb-0 mt-2 small opacity-75">Gestion des utilisateurs</p>
    </div>
    
    <div class="card-body p-4 p-md-5">
      <form [formGroup]="loginForm" (ngSubmit)="onSubmit()">
        <div class="mb-4">
          <label for="login" class="form-label fw-bold">
            <i class="bi bi-person-circle me-1"></i>
            Login
          </label>
          <input
            type="text"
            id="login"
            class="form-control form-control-lg"
            formControlName="login"
            [class.is-invalid]="login?.invalid && login?.touched"
            placeholder="Entrez votre login"
          >
          <div class="invalid-feedback">
            Le login est requis
          </div>
        </div>
        
        <div class="mb-4">
          <label for="password" class="form-label fw-bold">
            <i class="bi bi-key me-1"></i>
            Mot de passe
          </label>
          <input
            type="password"
            id="password"
            class="form-control form-control-lg"
            formControlName="password"
            [class.is-invalid]="password?.invalid && password?.touched"
            placeholder="Entrez votre mot de passe"
          >
          <div class="invalid-feedback">
            Le mot de passe est requis
          </div>
        </div>
        
        <div *ngIf="errorMessage" class="alert alert-danger">
          <i class="bi bi-exclamation-triangle me-2"></i>
          {{ errorMessage }}
        </div>
        
        <div class="alert alert-info small">
          <strong>Informations de test:</strong><br>
          Login: <code>admin</code><br>
          Mot de passe: <code>admin123</code>
        </div>
        
        <div class="d-grid">
          <button 
            type="submit" 
            class="btn btn-primary btn-lg"
            [disabled]="loginForm.invalid || isLoading"
          >
            <span *ngIf="!isLoading">
              <i class="bi bi-box-arrow-in-right me-1"></i>
              Se connecter
            </span>
            <span *ngIf="isLoading">
              <span class="spinner-border spinner-border-sm me-1"></span>
              Connexion...
            </span>
          </button>
        </div>
      </form>
    </div>
  </div>
</div>
EOF

cat > "$BASE_DIR/login/login.component.css" << 'EOF'
.login-container {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 1rem;
}

.login-card {
  width: 100%;
  max-width: 450px;
  border: none;
  border-radius: 15px;
  overflow: hidden;
  animation: slideUp 0.5s ease-out;
}

@keyframes slideUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.form-control-lg {
  padding: 0.75rem 1rem;
  border: 2px solid #e9ecef;
}

.form-control-lg:focus {
  border-color: #007bff;
  box-shadow: 0 0 0 0.25rem rgba(0, 123, 255, 0.25);
}
EOF

echo "Login component created successfully"
