import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Candidate {
  id?: number;
  nome: string;
  cpf: string;
  rg: string;
  dataNasc: string;
  sexo: string;
  mae: string;
  pai: string;
  email: string;
  cep: string;
  endereco: string;
  numero: number;
  bairro: string;
  cidade: string;
  estado: string;
  telefoneFixo: string;
  celular: string;
  altura: number;
  peso: number;
  tipoSanguineo: string;
  imc?: number;
  age?: number;
  isObese?: boolean;
  isEligibleToDonate?: boolean;
}

export interface AnalysisResponse {
  candidatesByState: { [key: string]: number };
  averageIMCByAgeRange: { [key: string]: number };
  obesePercentageMale: number;
  obesePercentageFemale: number;
  averageAgeByBloodType: { [key: string]: number };
  possibleDonorsByBloodType: { [key: string]: number };
}

// @ts-ignore
@Injectable({
  providedIn: 'root'
})
export class ApiService {
  private apiUrl = 'http://localhost:8080/api/v1';

  constructor(private http: HttpClient) { }

  // Candidates endpoints
  getAllCandidates(): Observable<Candidate[]> {
    return this.http.get<Candidate[]>(`${this.apiUrl}/candidates`);
  }

  getCandidateById(id: number): Observable<Candidate> {
    return this.http.get<Candidate>(`${this.apiUrl}/candidates/${id}`);
  }

  getCandidateByCpf(cpf: string): Observable<Candidate> {
    return this.http.get<Candidate>(`${this.apiUrl}/candidates/cpf/${cpf}`);
  }

  createCandidate(candidate: Candidate): Observable<Candidate> {
    return this.http.post<Candidate>(`${this.apiUrl}/candidates`, candidate);
  }

  updateCandidate(id: number, candidate: Candidate): Observable<Candidate> {
    return this.http.put<Candidate>(`${this.apiUrl}/candidates/${id}`, candidate);
  }

  deleteCandidate(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/candidates/${id}`);
  }

  // Analysis endpoints
  getCompleteAnalysis(): Observable<AnalysisResponse> {
    return this.http.get<AnalysisResponse>(`${this.apiUrl}/analysis/complete`);
  }

  getCandidatesByState(): Observable<{ [key: string]: number }> {
    return this.http.get<{ [key: string]: number }>(`${this.apiUrl}/analysis/candidates-by-state`);
  }

  getAverageIMCByAge(): Observable<{ [key: string]: number }> {
    return this.http.get<{ [key: string]: number }>(`${this.apiUrl}/analysis/average-imc-by-age`);
  }

  getObesityByGender(): Observable<{ [key: string]: number }> {
    return this.http.get<{ [key: string]: number }>(`${this.apiUrl}/analysis/obesity-by-gender`);
  }

  getAverageAgeByBloodType(): Observable<{ [key: string]: number }> {
    return this.http.get<{ [key: string]: number }>(`${this.apiUrl}/analysis/average-age-by-blood-type`);
  }

  getPossibleDonorsByBloodType(): Observable<{ [key: string]: number }> {
    return this.http.get<{ [key: string]: number }>(`${this.apiUrl}/analysis/possible-donors-by-blood-type`);
  }
}
