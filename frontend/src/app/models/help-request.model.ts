export interface HelpRequest {
  id?: string;
  title: string;
  description: string;
  category: string;
  location: string;
  reward: number;
  status?: 'OPEN' | 'ACCEPTED' | 'COMPLETED' | 'CANCELLED';
  postedBy?: string;
  acceptedBy?: string;
  createdAt?: string;
}
