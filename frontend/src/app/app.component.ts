import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HelpRequest } from './models/help-request.model';
import { RequestService } from './services/request.service';
import { HelpRequestFormComponent } from './components/help-request-form/help-request-form.component';
import { HelpRequestListComponent } from './components/help-request-list/help-request-list.component';
import { AiAssistantComponent } from './components/ai-assistant/ai-assistant.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, HelpRequestFormComponent, HelpRequestListComponent, AiAssistantComponent],
  templateUrl: './app.component.html'
})
export class AppComponent implements OnInit {
  private readonly requestService = inject(RequestService);

  requests: HelpRequest[] = [];

  ngOnInit(): void {
    this.loadRequests();
  }

  loadRequests(): void {
    this.requestService.getRequests().subscribe({
      next: (requests) => this.requests = requests,
      error: () => this.requests = []
    });
  }

  acceptRequest = (id: string): void => {
    const acceptedBy = prompt('Who is accepting this task?', 'Helpful Student') ?? 'Helpful Student';
    this.requestService.acceptRequest(id, acceptedBy).subscribe({
      next: () => this.loadRequests(),
      error: () => alert('Could not accept the request.')
    });
  };
}
