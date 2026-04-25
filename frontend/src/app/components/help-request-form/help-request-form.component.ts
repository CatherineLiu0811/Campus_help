import { Component, EventEmitter, Output, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { RequestService } from '../../services/request.service';

@Component({
  selector: 'app-help-request-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './help-request-form.component.html'
})
export class HelpRequestFormComponent {
  @Output() saved = new EventEmitter<void>();

  private readonly fb = inject(FormBuilder);
  private readonly requestService = inject(RequestService);

  submitting = false;

  form = this.fb.nonNullable.group({
    title: ['', [Validators.required, Validators.maxLength(120)]],
    description: ['', [Validators.required, Validators.maxLength(1000)]],
    category: ['Errand', Validators.required],
    location: ['', [Validators.required, Validators.maxLength(120)]],
    reward: [5, [Validators.required, Validators.min(1)]],
    postedBy: ['Anonymous Student']
  });

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.submitting = true;
    this.requestService.createRequest(this.form.getRawValue()).subscribe({
      next: () => {
        this.form.reset({
          title: '',
          description: '',
          category: 'Errand',
          location: '',
          reward: 5,
          postedBy: 'Anonymous Student'
        });
        this.submitting = false;
        this.saved.emit();
      },
      error: () => {
        this.submitting = false;
        alert('Could not create the request. Check the backend connection.');
      }
    });
  }
}
