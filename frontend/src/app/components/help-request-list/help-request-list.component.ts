import { Component, Input } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { HelpRequest } from '../../models/help-request.model';

@Component({
  selector: 'app-help-request-list',
  standalone: true,
  imports: [CommonModule, DatePipe],
  templateUrl: './help-request-list.component.html'
})
export class HelpRequestListComponent {
  @Input({ required: true }) requests: HelpRequest[] = [];
  @Input({ required: true }) onAccept!: (id: string) => void;
}
