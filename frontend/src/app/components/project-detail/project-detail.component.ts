import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Project } from '../../models/project.model';
import { UserStory } from '../../models/user-story.model';
import { ProjectService } from '../../services/project.service';
import { UserStoryService } from '../../services/user-story.service';

@Component({
  selector: 'app-project-detail',
  templateUrl: './project-detail.component.html',
  styleUrls: ['./project-detail.component.css']
})
export class ProjectDetailComponent implements OnInit {
  project: Project | null = null;
  userStories: UserStory[] = [];
  showCreateStoryForm = false;
  newStory: Partial<UserStory> = {
    title: '',
    description: '',
    storyPoints: 0,
    projectId: 0
  };

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private projectService: ProjectService,
    private userStoryService: UserStoryService
  ) {}

  ngOnInit() {
    const projectId = this.route.snapshot.params['id'];
    this.loadProject(projectId);
    this.loadUserStories(projectId);
  }

  loadProject(id: number) {
    this.projectService.getProjectById(id).subscribe({
      next: (project) => {
        this.project = project;
        this.newStory.projectId = project.id;
      },
      error: (err) => {
        console.error('Error loading project:', err);
      }
    });
  }

  loadUserStories(projectId: number) {
    this.userStoryService.getUserStoriesByProject(projectId).subscribe({
      next: (stories) => {
        this.userStories = stories;
      },
      error: (err) => {
        console.error('Error loading user stories:', err);
      }
    });
  }

  createUserStory() {
    if (this.newStory.title && this.newStory.projectId) {
      this.userStoryService.createUserStory(this.newStory).subscribe({
        next: (story) => {
          this.userStories.push(story);
          this.showCreateStoryForm = false;
          this.newStory = {
            title: '',
            description: '',
            storyPoints: 0,
            projectId: this.project!.id
          };
        },
        error: (err) => {
          console.error('Error creating user story:', err);
        }
      });
    }
  }

  viewUserStory(storyId: number) {
    this.router.navigate(['/user-stories', storyId]);
  }
}
