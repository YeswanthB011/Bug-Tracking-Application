export interface UserStory {
  id: number;
  title: string;
  description: string;
  storyPoints: number;
  status: 'NEW' | 'IN_PROGRESS' | 'COMPLETED';
  projectId: number;
  projectName: string;
  assignedToId?: number;
  assignedToName?: string;
  createdDate: string;
}
