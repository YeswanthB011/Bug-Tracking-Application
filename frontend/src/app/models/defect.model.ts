export interface Defect {
  id: number;
  title: string;
  description: string;
  severity: 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL';
  status: 'OPEN' | 'IN_PROGRESS' | 'RESOLVED' | 'CLOSED';
  userStoryId: number;
  userStoryTitle: string;
  reportedById: number;
  reportedByName: string;
  createdDate: string;
  updatedDate: string;
}
