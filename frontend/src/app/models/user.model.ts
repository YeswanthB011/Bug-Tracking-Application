export interface User {
  id: number;
  username: string;
  email: string;
  name: string;
}

export interface LoginRequest {
  username: string;
  password: string;
}

export interface LoginResponse {
  token: string;
  username: string;
  name: string;
  userId: number;
}

export interface RegisterRequest {
  username: string;
  password: string;
  email: string;
  name: string;
}
