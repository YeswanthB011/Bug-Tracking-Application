import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Project } from '../../models/project.model';
import { ProjectService } from '../../services/project.service';

@Component({
  selector: 'app-project-list',
  templateUrl: './project-list.component.html',
  styleUrls: ['./project-list.component.css']
})
export class ProjectListComponent implements OnInit {
  projects: Project[] = [];
  showCreateForm = false;
  newProject: Partial<Project> = { name: '', description: '' };

  constructor(
    private projectService: ProjectService,
    private router: Router
  ) {}

  ngOnInit() {
    this.loadProjects();
  }

  loadProjects() {
    this.projectService.getAllProjects().subscribe({
      next: (projects) => {
        this.projects = projects;
      },
      error: (err) => {
        console.error('Error loading projects:', err);
      }
    });
  }

  createProject() {
    if (this.newProject.name) {
      this.projectService.createProject(this.newProject).subscribe({
        next: (project) => {
          this.projects.push(project);
          this.showCreateForm = false;
          this.newProject = { name: '', description: '' };
        },
        error: (err) => {
          console.error('Error creating project:', err);
        }
      });
    }
  }

  viewProject(projectId: number) {
    this.router.navigate(['/projects', projectId]);
  }
}
