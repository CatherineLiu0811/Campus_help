import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { HelpRequest } from '../models/help-request.model';
import { environment } from '../../environments/environment';

@Injectable({ providedIn: 'root' })
export class RequestService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = `${environment.apiBaseUrl}/requests`;

  getRequests(): Observable<HelpRequest[]> {
    return this.http.get<HelpRequest[]>(this.apiUrl);
  }

  createRequest(payload: HelpRequest): Observable<HelpRequest> {
    return this.http.post<HelpRequest>(this.apiUrl, payload);
  }

  acceptRequest(id: string, acceptedBy: string): Observable<HelpRequest> {
    return this.http.patch<HelpRequest>(`${this.apiUrl}/${id}/accept`, { acceptedBy });
  }
}
