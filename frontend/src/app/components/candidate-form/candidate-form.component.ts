import { Component, Inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators, AbstractControl, ValidationErrors } from '@angular/forms';
import { MatDialogModule, MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatCardModule } from '@angular/material/card';
import { MatTabsModule } from '@angular/material/tabs';
import { MatIconModule } from '@angular/material/icon';
import { MatTooltipModule } from '@angular/material/tooltip';
import { NgxMaskDirective, NgxMaskPipe } from 'ngx-mask';
import { ApiService, Candidate } from '../../services/api.service';
import { MaskService } from '../../services/mask.service';

@Component({
  selector: 'app-candidate-form',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatDialogModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatSelectModule,
    MatProgressSpinnerModule,
    MatDatepickerModule,
    MatNativeDateModule,
    MatCardModule,
    MatTabsModule,
    MatIconModule,
    MatTooltipModule,
    NgxMaskDirective,
    NgxMaskPipe
  ],
  templateUrl: './candidate-form.component.html',
  styleUrls: ['./candidate-form.component.scss']
})
export class CandidateFormComponent implements OnInit {
  form!: FormGroup;
  carregando = false;
  erro: string | null = null;
  isEdit = false;

  tiposSanguineos = ['O+', 'O-', 'A+', 'A-', 'B+', 'B-', 'AB+', 'AB-'];
  estados = ['AC', 'AL', 'AP', 'AM', 'BA', 'CE', 'DF', 'ES', 'GO', 'MA', 'MT', 'MS', 'MG', 'PA', 'PB', 'PR', 'PE', 'PI', 'RJ', 'RN', 'RS', 'RO', 'RR', 'SC', 'SP', 'SE', 'TO'];
  generos = ['Masculino', 'Feminino'];

  constructor(
    private fb: FormBuilder,
    private apiService: ApiService,
    public maskService: MaskService,
    private dialogRef: MatDialogRef<CandidateFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: Candidate | undefined
  ) {
    this.criarFormulario();
  }

  ngOnInit(): void {
    if (this.data) {
      this.isEdit = true;
      this.form.patchValue(this.data);
    }
  }

  /**
   * Cria o formulário com validadores customizados
   */
  criarFormulario(): void {
    this.form = this.fb.group({
      // Dados Pessoais
      nome: ['', [Validators.required, Validators.minLength(3), Validators.maxLength(100)]],
      cpf: ['', [Validators.required, this.validadorCPF.bind(this)]],
      rg: ['', [Validators.required, Validators.maxLength(15)]],
      dataNasc: ['', [Validators.required, this.validadorDataNascimento.bind(this)]],
      sexo: ['', Validators.required],
      mae: ['', [Validators.required, Validators.maxLength(100)]],
      pai: ['', [Validators.required, Validators.maxLength(100)]],
      email: ['', [Validators.required, Validators.email, Validators.maxLength(100)]],

      // Endereço
      cep: ['', [Validators.required, this.validadorCEP.bind(this)]],
      endereco: ['', [Validators.required, Validators.maxLength(100)]],
      numero: ['', [Validators.required, Validators.maxLength(10)]],
      bairro: ['', [Validators.required, Validators.maxLength(50)]],
      cidade: ['', [Validators.required, Validators.maxLength(50)]],
      estado: ['', Validators.required],

      // Contato
      telefoneFixo: ['', [Validators.maxLength(14)]],
      celular: ['', [Validators.required, this.validadorCelular.bind(this)]],

      // Dados Físicos
      altura: ['', [Validators.required, Validators.min(0.5), Validators.max(2.5)]],
      peso: ['', [Validators.required, Validators.min(20), Validators.max(300)]],
      tipoSanguineo: ['', Validators.required]
    });
  }

  /**
   * Validador customizado para CPF
   */
  validadorCPF(control: AbstractControl): ValidationErrors | null {
    if (!control.value) {
      return null;
    }

    if (!this.maskService.isValidCPF(control.value)) {
      return { cpfInvalido: true };
    }

    return null;
  }

  /**
   * Validador customizado para CEP
   */
  validadorCEP(control: AbstractControl): ValidationErrors | null {
    if (!control.value) {
      return null;
    }

    if (!this.maskService.isValidCEP(control.value)) {
      return { cepInvalido: true };
    }

    return null;
  }

  /**
   * Validador customizado para Celular
   */
  validadorCelular(control: AbstractControl): ValidationErrors | null {
    if (!control.value) {
      return null;
    }

    const clean = this.maskService.removeMask(control.value);
    if (clean.length !== 11) {
      return { celularInvalido: true };
    }

    return null;
  }

  /**
   * Validador customizado para Data de Nascimento
   */
  validadorDataNascimento(control: AbstractControl): ValidationErrors | null {
    if (!control.value) {
      return null;
    }

    const idade = this.maskService.calculateAge(control.value);
    if (idade < 18) {
      return { menorDeIdade: true };
    }

    return null;
  }

  /**
   * Envia o formulário
   */
  aoSubmeter(): void {
    if (this.form.invalid) {
      this.erro = 'Por favor, preencha todos os campos corretamente';
      return;
    }

    this.carregando = true;
    this.erro = null;

    const candidato = this.form.value;

    const requisicao = this.isEdit && this.data?.id
      ? this.apiService.updateCandidate(this.data.id, candidato)
      : this.apiService.createCandidate(candidato);

    requisicao.subscribe({
      next: (resultado) => {
        this.carregando = false;
        this.dialogRef.close(resultado);
      },
      error: (err) => {
        this.carregando = false;
        this.erro = 'Erro ao salvar: ' + err.message;
      }
    });
  }

  /**
   * Cancela o formulário
   */
  aoCancelar(): void {
    this.dialogRef.close();
  }

  /**
   * Obtém mensagem de erro do campo
   */
  obterErroDosCampo(nomeDoCampo: string): string {
    const campo = this.form.get(nomeDoCampo);

    if (!campo || !campo.errors || !campo.touched) {
      return '';
    }

    if (campo.hasError('required')) {
      return 'Este campo é obrigatório';
    }

    if (campo.hasError('minlength')) {
      const minLength = campo.getError('minlength').requiredLength;
      return `Mínimo de ${minLength} caracteres`;
    }

    if (campo.hasError('maxlength')) {
      const maxLength = campo.getError('maxlength').requiredLength;
      return `Máximo de ${maxLength} caracteres`;
    }

    if (campo.hasError('email')) {
      return 'Email inválido';
    }

    if (campo.hasError('pattern')) {
      return 'Formato inválido';
    }

    if (campo.hasError('min')) {
      const min = campo.getError('min').min;
      return `Valor mínimo: ${min}`;
    }

    if (campo.hasError('max')) {
      const max = campo.getError('max').max;
      return `Valor máximo: ${max}`;
    }

    if (campo.hasError('cpfInvalido')) {
      return 'CPF inválido';
    }

    if (campo.hasError('cepInvalido')) {
      return 'CEP inválido';
    }

    if (campo.hasError('celularInvalido')) {
      return 'Celular deve ter 11 dígitos';
    }

    if (campo.hasError('menorDeIdade')) {
      return 'Deve ter no mínimo 18 anos';
    }

    return '';
  }

  /**
   * Verifica se um campo tem erro e foi tocado
   */
  temErro(nomeDoCampo: string): boolean {
    const campo = this.form.get(nomeDoCampo);
    return !!(campo && campo.invalid && campo.touched);
  }

  /**
   * Obtém máscara para um campo
   */
  obterMascara(nomeDoCampo: string): string {
    const mascaras: { [key: string]: string } = {
      cpf: this.maskService.CPF_MASK,
      rg: this.maskService.RG_MASK,
      cep: this.maskService.CEP_MASK,
      telefone_fixo: this.maskService.PHONE_MASK,
      celular: this.maskService.MOBILE_MASK,
      altura: this.maskService.HEIGHT_MASK,
      peso: this.maskService.WEIGHT_MASK
    };

    return mascaras[nomeDoCampo] || '';
  }

  /**
   * Calcula e exibe o IMC
   */
  calcularIMC(): string {
    const altura = this.form.get('altura')?.value;
    const peso = this.form.get('peso')?.value;

    if (!altura || !peso) {
      return '-';
    }

    const imc = this.maskService.calculateIMC(peso, altura);
    return imc.toFixed(2);
  }

  /**
   * Classifica o IMC
   */
  classificarIMC(): string {
    const altura = this.form.get('altura')?.value;
    const peso = this.form.get('peso')?.value;

    if (!altura || !peso) {
      return '-';
    }

    const imc = this.maskService.calculateIMC(peso, altura);
    return this.maskService.classifyIMC(imc);
  }

  /**
   * Obtém a idade do candidato
   */
  obterIdade(): number {
    const dataNasc = this.form.get('data_nasc')?.value;
    if (!dataNasc) {
      return 0;
    }
    return this.maskService.calculateAge(dataNasc);
  }

  protected readonly Number = Number;
}
