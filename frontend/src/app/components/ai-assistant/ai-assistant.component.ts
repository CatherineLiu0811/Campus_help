import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AiService } from '../../services/ai.service';

@Component({
  selector: 'app-ai-assistant',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './ai-assistant.component.html'
})
export class AiAssistantComponent {
  private readonly aiService = inject(AiService);

  question = 'Summarize the open requests and suggest which one is easiest to finish quickly.';
  answer = '';
  loading = false;

  askAi(): void {
    if (!this.question.trim()) {
      return;
    }

    this.loading = true;
    this.aiService.ask(this.question).subscribe({
      next: (response) => {
        this.answer = response.answer;
        this.loading = false;
      },
      error: () => {
        this.answer = 'The AI service is unavailable. Make sure your Spring Boot backend is running and a real AI provider is configured.';
        this.loading = false;
      }
    });
  }
}
