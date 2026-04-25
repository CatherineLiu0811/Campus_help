import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

interface AiResponse {
  answer: string;
}

@Injectable({ providedIn: 'root' })
export class AiService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = `${environment.apiBaseUrl}/ai/chat`;

  ask(question: string): Observable<AiResponse> {
    return this.http.post<AiResponse>(this.apiUrl, { question });
  }
}
