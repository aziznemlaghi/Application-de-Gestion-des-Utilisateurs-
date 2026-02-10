# Installation Guide - User Management Frontend

## Prerequisites
- Node.js (version 16 or higher)
- npm (version 8 or higher)

## Installation Steps

### 1. Install Dependencies
```bash
npm install
```

### 2. Install Angular CLI (if not already installed)
```bash
npm install -g @angular/cli@16
```

### 3. Start the Development Server
```bash
npm start
```

or

```bash
ng serve
```

The application will be available at: `http://localhost:4200`

## Default Login Credentials
- **Login**: admin
- **Password**: admin123

## Backend Configuration
Make sure your Spring Boot backend is running on `http://localhost:8080`

If your backend runs on a different port, update the API URLs in:
- `src/app/services/auth.service.ts` (line 12)
- `src/app/services/user.service.ts` (line 10)

## Build for Production
```bash
npm run build
```

The build artifacts will be stored in the `dist/` directory.

## Features
✅ JWT Authentication
✅ User CRUD Operations
✅ User List with Search
✅ User Activation/Deactivation
✅ Responsive Design with Bootstrap 5
✅ Form Validation
✅ HTTP Interceptor for Token Management
✅ Route Guards

## Project Structure
```
src/
├── app/
│   ├── components/       # UI Components
│   │   ├── login/
│   │   ├── user-list/
│   │   ├── user-form/
│   │   ├── layout/
│   │   └── navbar/
│   ├── services/         # API Services
│   ├── guards/           # Route Guards
│   ├── interceptors/     # HTTP Interceptors
│   ├── models/           # TypeScript Interfaces
│   └── app.module.ts     # Main Module
└── assets/               # Static Assets
```

## Troubleshooting

### Port Already in Use
If port 4200 is already in use, you can run on a different port:
```bash
ng serve --port 4300
```

### CORS Issues
Make sure your backend has CORS configured for `http://localhost:4200`

### Module Not Found Errors
Run:
```bash
npm install
```

## Support
For issues, check:
1. Node.js version: `node --version` (should be 16+)
2. npm version: `npm --version` (should be 8+)
3. Angular CLI: `ng version`

