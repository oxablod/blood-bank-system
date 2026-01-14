import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule, PageEvent } from '@angular/material/paginator';
import { MatSortModule, Sort } from '@angular/material/sort';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatDialogModule } from '@angular/material/dialog';
import { MatDialog } from '@angular/material/dialog';
import { ApiService, Candidate } from '../../services/api.service';
import { CandidateFormComponent } from '../candidate-form/candidate-form.component';

@Component({
  selector: 'app-candidates',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatInputModule,
    MatButtonModule,
    MatIconModule,
    MatProgressSpinnerModule,
    MatDialogModule
  ],
  templateUrl: './candidates.component.html',
  styleUrls: ['./candidates.component.scss']
})
export class CandidatesComponent implements OnInit {
  candidatos: Candidate[] = [];
  candidatosFiltrados: Candidate[] = [];
  carregando = true;
  erro: string | null = null;
  termoBusca = '';
  itensPorPagina = 10;
  indicePagina = 0;
  ordenarPor = 'nome';
  ordemOrdenacao: 'asc' | 'desc' = 'asc';

  colunasExibidas: string[] = ['id', 'nome', 'cpf', 'email', 'estado', 'tipoSanguineo', 'idade', 'imc', 'acoes'];

  constructor(
    private apiService: ApiService,
    private dialog: MatDialog
  ) {}

  ngOnInit(): void {
    this.carregarCandidatos();
  }

  carregarCandidatos(): void {
    this.carregando = true;
    this.erro = null;
    this.apiService.getAllCandidates().subscribe({
      next: (dados) => {
        this.candidatos = dados;
        this.aplicarFiltros();
        this.carregando = false;
      },
      error: (err) => {
        this.erro = 'Erro ao carregar candidatos: ' + err.message;
        this.carregando = false;
      }
    });
  }

  aplicarFiltros(): void {
    let filtrado = this.candidatos;

    if (this.termoBusca) {
      const termo = this.termoBusca.toLowerCase();
      filtrado = filtrado.filter(c =>
        c.nome.toLowerCase().includes(termo) ||
        c.cpf.includes(termo) ||
        c.email.toLowerCase().includes(termo) ||
        c.estado.includes(termo)
      );
    }

    // Ordenar
    filtrado.sort((a, b) => {
      let aVal: any = a[this.ordenarPor as keyof Candidate];
      let bVal: any = b[this.ordenarPor as keyof Candidate];

      if (typeof aVal === 'string') {
        aVal = aVal.toLowerCase();
        bVal = (bVal as string).toLowerCase();
      }

      if (aVal < bVal) return this.ordemOrdenacao === 'asc' ? -1 : 1;
      if (aVal > bVal) return this.ordemOrdenacao === 'asc' ? 1 : -1;
      return 0;
    });

    this.candidatosFiltrados = filtrado;
  }

  aoFazerBusca(termo: string): void {
    this.termoBusca = termo;
    this.indicePagina = 0;
    this.aplicarFiltros();
  }

  aoOrdenar(evento: Sort): void {
    this.ordenarPor = evento.active;
    this.ordemOrdenacao = evento.direction as 'asc' | 'desc';
    this.aplicarFiltros();
  }

  aoMudarPagina(evento: PageEvent): void {
    this.indicePagina = evento.pageIndex;
    this.itensPorPagina = evento.pageSize;
  }

  obterDadosPaginados(): Candidate[] {
    const inicio = this.indicePagina * this.itensPorPagina;
    const fim = inicio + this.itensPorPagina;
    return this.candidatosFiltrados.slice(inicio, fim);
  }

  abrirFormulario(candidato?: Candidate): void {
    const dialogRef = this.dialog.open(CandidateFormComponent, {
      width: '600px',
      data: candidato
    });

    dialogRef.afterClosed().subscribe(resultado => {
      if (resultado) {
        this.carregarCandidatos();
      }
    });
  }

  editarCandidato(candidato: Candidate): void {
    this.abrirFormulario(candidato);
  }

  deletarCandidato(id: number | undefined): void {
    if (!id) return;
    if (confirm('Tem certeza que deseja deletar este candidato?')) {
      this.apiService.deleteCandidate(id).subscribe({
        next: () => {
          this.carregarCandidatos();
        },
        error: (err) => {
          alert('Erro ao deletar: ' + err.message);
        }
      });
    }
  }

  obterIdade(candidato: Candidate): number {
    if (!candidato.age) {
      const hoje = new Date();
      const dataNascimento = new Date(candidato.dataNasc);
      let idade = hoje.getFullYear() - dataNascimento.getFullYear();
      const diferenMes = hoje.getMonth() - dataNascimento.getMonth();
      if (diferenMes < 0 || (diferenMes === 0 && hoje.getDate() < dataNascimento.getDate())) {
        idade--;
      }
      return idade;
    }
    return candidato.age;
  }

  obterIMC(candidato: Candidate): string {
    if (!candidato.bmi) {
      const imc = candidato.peso / (candidato.altura * candidato.altura);
      return imc.toFixed(2);
    }
    return candidato.bmi.toFixed(2);
  }
}
