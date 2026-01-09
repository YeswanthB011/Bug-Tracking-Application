import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { UserStory } from '../models/user-story.model';
import { AuthService } from './auth.service';

@Injectable({
  providedIn: 'root'
})
export class UserStoryService {
  private apiUrl = 'http://localhost:8080/api/user-stories';

  constructor(private http: HttpClient, private authService: AuthService) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();
    return new HttpHeaders({
      'Authorization': `Bearer ${token}`,
      'Content-Type': 'application/json'
    });
  }

  getAllUserStories(): Observable<UserStory[]> {
    return this.http.get<UserStory[]>(this.apiUrl, { headers: this.getHeaders() });
  }

  getUserStoryById(id: number): Observable<UserStory> {
    return this.http.get<UserStory>(`${this.apiUrl}/${id}`, { headers: this.getHeaders() });
  }

  getUserStoriesByProject(projectId: number): Observable<UserStory[]> {
    return this.http.get<UserStory[]>(`${this.apiUrl}/project/${projectId}`, { headers: this.getHeaders() });
  }

  createUserStory(userStory: Partial<UserStory>): Observable<UserStory> {
    return this.http.post<UserStory>(this.apiUrl, userStory, { headers: this.getHeaders() });
  }

  assignUserStory(userStoryId: number, userId: number | null): Observable<UserStory> {
    return this.http.put<UserStory>(`${this.apiUrl}/${userStoryId}/assign`, { userId }, { headers: this.getHeaders() });
  }

  updateUserStoryStatus(userStoryId: number, status: string): Observable<UserStory> {
    return this.http.put<UserStory>(`${this.apiUrl}/${userStoryId}/status`, { status }, { headers: this.getHeaders() });
  }
}
