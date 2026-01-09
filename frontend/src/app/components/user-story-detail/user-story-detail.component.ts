import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { UserStory } from '../../models/user-story.model';
import { Defect } from '../../models/defect.model';
import { User } from '../../models/user.model';
import { UserStoryService } from '../../services/user-story.service';
import { DefectService } from '../../services/defect.service';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'app-user-story-detail',
  templateUrl: './user-story-detail.component.html',
  styleUrls: ['./user-story-detail.component.css']
})
export class UserStoryDetailComponent implements OnInit {
  userStory: UserStory | null = null;
  defects: Defect[] = [];
  users: User[] = [];
  showAssignForm = false;
  selectedUserId: number | null = null;
  showDefectForm = false;
  newDefect: Partial<Defect> = {
    title: '',
    description: '',
    severity: 'MEDIUM',
    status: 'OPEN',
    userStoryId: 0
  };

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private userStoryService: UserStoryService,
    private defectService: DefectService,
    private userService: UserService
  ) {}

  ngOnInit() {
    const storyId = this.route.snapshot.params['id'];
    this.loadUserStory(storyId);
    this.loadDefects(storyId);
    this.loadUsers();
  }

  loadUserStory(id: number) {
    this.userStoryService.getUserStoryById(id).subscribe({
      next: (story) => {
        this.userStory = story;
        this.newDefect.userStoryId = story.id;
      },
      error: (err) => {
        console.error('Error loading user story:', err);
      }
    });
  }

  loadDefects(storyId: number) {
    this.defectService.getDefectsByUserStory(storyId).subscribe({
      next: (defects) => {
        this.defects = defects;
      },
      error: (err) => {
        console.error('Error loading defects:', err);
      }
    });
  }

  loadUsers() {
    this.userService.getAllUsers().subscribe({
      next: (users) => {
        this.users = users;
      },
      error: (err) => {
        console.error('Error loading users:', err);
      }
    });
  }

  assignUserStory() {
    if (this.userStory && this.selectedUserId !== null) {
      this.userStoryService.assignUserStory(this.userStory.id, this.selectedUserId).subscribe({
        next: (updatedStory) => {
          this.userStory = updatedStory;
          this.showAssignForm = false;
          this.selectedUserId = null;
        },
        error: (err) => {
          console.error('Error assigning user story:', err);
        }
      });
    }
  }

  unassignUserStory() {
    if (this.userStory) {
      this.userStoryService.assignUserStory(this.userStory.id, null).subscribe({
        next: (updatedStory) => {
          this.userStory = updatedStory;
        },
        error: (err) => {
          console.error('Error unassigning user story:', err);
        }
      });
    }
  }

  updateStatus(status: string) {
    if (this.userStory) {
      this.userStoryService.updateUserStoryStatus(this.userStory.id, status).subscribe({
        next: (updatedStory) => {
          this.userStory = updatedStory;
        },
        error: (err) => {
          console.error('Error updating status:', err);
        }
      });
    }
  }

  createDefect() {
    if (this.newDefect.title && this.newDefect.userStoryId) {
      this.defectService.createDefect(this.newDefect).subscribe({
        next: (defect) => {
          this.defects.push(defect);
          this.showDefectForm = false;
          this.newDefect = {
            title: '',
            description: '',
            severity: 'MEDIUM',
            status: 'OPEN',
            userStoryId: this.userStory!.id
          };
        },
        error: (err) => {
          console.error('Error creating defect:', err);
        }
      });
    }
  }

  updateDefectStatus(defectId: number, status: string) {
    this.defectService.updateDefectStatus(defectId, status).subscribe({
      next: (updatedDefect) => {
        const index = this.defects.findIndex(d => d.id === defectId);
        if (index !== -1) {
          this.defects[index] = updatedDefect;
        }
      },
      error: (err) => {
        console.error('Error updating defect status:', err);
      }
    });
  }
}
