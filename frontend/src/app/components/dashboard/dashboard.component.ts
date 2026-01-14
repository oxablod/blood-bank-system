import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatGridListModule } from '@angular/material/grid-list';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatIconModule } from '@angular/material/icon';
import { ApiService, AnalysisResponse } from '../../services/api.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    MatCardModule,
    MatGridListModule,
    MatProgressSpinnerModule,
    MatIconModule
  ],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {
  analise: AnalysisResponse | null = null;
  carregando = true;
  erro: string | null = null;

  constructor(private apiService: ApiService) {}

  ngOnInit(): void {
    this.carregarAnalise();
  }

  carregarAnalise(): void {
    this.carregando = true;
    this.erro = null;
    this.apiService.getCompleteAnalysis().subscribe({
      next: (dados) => {
        this.analise = dados;
        this.carregando = false;
      },
      error: (err) => {
        this.erro = 'Erro ao carregar análise: ' + err.message;
        this.carregando = false;
      }
    });
  }

  obterTotalCandidatos(): number {
    if (!this.analise) return 0;
    return Object.values(this.analise.candidatesByState).reduce((a, b) => a + b, 0);
  }

  obterTotalDoadores(): number {
    if (!this.analise) return 0;
    return Object.values(this.analise.possibleDonorsByBloodType).reduce((a, b) => a + b, 0);
  }

  obterEstadoComMaisCandidatos(): string {
    if (!this.analise) return '-';
    let estadoTopo = '';
    let maxContagem = 0;
    for (const [estado, contagem] of Object.entries(this.analise.candidatesByState)) {
      if (contagem > maxContagem) {
        maxContagem = contagem;
        estadoTopo = estado;
      }
    }
    return estadoTopo;
  }

  obterTipoSanguineoMaisComum(): string {
    if (!this.analise) return '-';
    let tipoTopo = '';
    let maxDoadores = 0;
    for (const [tipo, contagem] of Object.entries(this.analise.possibleDonorsByBloodType)) {
      if (contagem > maxDoadores) {
        maxDoadores = contagem;
        tipoTopo = tipo;
      }
    }
    return tipoTopo;
  }
}
