import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Defect } from '../models/defect.model';
import { AuthService } from './auth.service';

@Injectable({
  providedIn: 'root'
})
export class DefectService {
  private apiUrl = 'http://localhost:8080/api/defects';

  constructor(private http: HttpClient, private authService: AuthService) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();
    return new HttpHeaders({
      'Authorization': `Bearer ${token}`,
      'Content-Type': 'application/json'
    });
  }

  getAllDefects(): Observable<Defect[]> {
    return this.http.get<Defect[]>(this.apiUrl, { headers: this.getHeaders() });
  }

  getDefectById(id: number): Observable<Defect> {
    return this.http.get<Defect>(`${this.apiUrl}/${id}`, { headers: this.getHeaders() });
  }

  getDefectsByUserStory(userStoryId: number): Observable<Defect[]> {
    return this.http.get<Defect[]>(`${this.apiUrl}/user-story/${userStoryId}`, { headers: this.getHeaders() });
  }

  createDefect(defect: Partial<Defect>): Observable<Defect> {
    return this.http.post<Defect>(this.apiUrl, defect, { headers: this.getHeaders() });
  }

  updateDefect(id: number, defect: Partial<Defect>): Observable<Defect> {
    return this.http.put<Defect>(`${this.apiUrl}/${id}`, defect, { headers: this.getHeaders() });
  }

  updateDefectStatus(id: number, status: string): Observable<Defect> {
    return this.http.put<Defect>(`${this.apiUrl}/${id}/status`, { status }, { headers: this.getHeaders() });
  }
}
