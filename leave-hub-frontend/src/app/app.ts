import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

const API = 'http://localhost:8080/api';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App implements OnInit {
  employees: any[] = [];
  leaveTypes: any[] = [];
  leaveRequests: any[] = [];

  newRequest = { emplId: null, leaveTypeId: null, startDate: '', endDate: '' };
  statusUpdate: { [id: number]: { comment: string } } = {};

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.loadAll();
  }

  loadAll() {
    this.http.get<any[]>(`${API}/employees`).subscribe((d) => (this.employees = d));
    this.http.get<any[]>(`${API}/leave-types`).subscribe((d) => (this.leaveTypes = d));
    this.http.get<any[]>(`${API}/leave-requests`).subscribe((d) => (this.leaveRequests = d));
  }

  createRequest() {
    const body = {
      employee: { emplId: this.newRequest.emplId },
      leaveType: { leaveTypeId: this.newRequest.leaveTypeId },
      startDate: this.newRequest.startDate,
      endDate: this.newRequest.endDate,
    };
    this.http.post(`${API}/leave-requests`, body).subscribe({
      next: () => {
        this.loadAll();
        this.newRequest = { emplId: null, leaveTypeId: null, startDate: '', endDate: '' };
      },
      error: (e) => alert('Eroare: ' + (e.error?.message || e.error || 'necunoscuta')),
    });
  }

  updateStatus(id: number, status: string) {
    const comment = this.statusUpdate[id]?.comment || '';
    if (status === 'REJECTED' && !comment) {
      alert('Comentariul este obligatoriu la respingere');
      return;
    }
    this.http
      .patch(`${API}/leave-requests/${id}/status`, {
        status,
        comment,
        changedByEmplId: 1,
      })
      .subscribe({
        next: () => this.loadAll(),
        error: (e) => alert('Eroare: ' + (e.error?.message || e.error || 'necunoscuta')),
      });
  }

  downloadPdf(id: number) {
    window.open(`${API}/leave-requests/${id}/pdf`, '_blank');
  }
}
