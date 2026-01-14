import { Injectable } from '@angular/core';

/**
 * Serviço para máscaras e validações de padrão brasileiro
 */
@Injectable({
  providedIn: 'root'
})
export class MaskService {

  /**
   * Máscara para CPF: 000.000.000-00
   */
  readonly CPF_MASK = '000.000.000-00';

  /**
   * Máscara para RG: 00.000.000-0
   */
  readonly RG_MASK = '00.000.000-0';

  /**
   * Máscara para CEP: 00000-000
   */
  readonly CEP_MASK = '00000-000';

  /**
   * Máscara para Telefone Fixo: (00) 0000-0000
   */
  readonly PHONE_MASK = '(00) 0000-0000';

  /**
   * Máscara para Celular: (00) 90000-0000
   */
  readonly MOBILE_MASK = '(00) 90000-0000';

  /**
   * Máscara para Altura: 0.00 (metros)
   */
  readonly HEIGHT_MASK = '0.00';

  /**
   * Máscara para Peso: 000.00 (kg)
   */
  readonly WEIGHT_MASK = '000.00';

  constructor() { }

  /**
   * Valida CPF
   * @param cpf CPF com ou sem máscara
   * @returns true se CPF válido
   */
  isValidCPF(cpf: string): boolean {
    const cleanCPF = this.removeMask(cpf);
    
    if (cleanCPF.length !== 11 || /^(\d)\1{10}$/.test(cleanCPF)) {
      return false;
    }

    let sum = 0;
    let remainder = 0;

    for (let i = 1; i <= 9; i++) {
      sum += parseInt(cleanCPF.substring(i - 1, i)) * (11 - i);
    }

    remainder = (sum * 10) % 11;
    if (remainder === 10 || remainder === 11) {
      remainder = 0;
    }

    if (remainder !== parseInt(cleanCPF.substring(9, 10))) {
      return false;
    }

    sum = 0;
    for (let i = 1; i <= 10; i++) {
      sum += parseInt(cleanCPF.substring(i - 1, i)) * (12 - i);
    }

    remainder = (sum * 10) % 11;
    if (remainder === 10 || remainder === 11) {
      remainder = 0;
    }

    if (remainder !== parseInt(cleanCPF.substring(10, 11))) {
      return false;
    }

    return true;
  }

  /**
   * Valida CEP
   * @param cep CEP com ou sem máscara
   * @returns true se CEP válido
   */
  isValidCEP(cep: string): boolean {
    const cleanCEP = this.removeMask(cep);
    return /^\d{8}$/.test(cleanCEP);
  }

  /**
   * Valida Email
   * @param email Email a validar
   * @returns true se email válido
   */
  isValidEmail(email: string): boolean {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
  }

  /**
   * Remove máscara de um texto
   * @param text Texto com máscara
   * @returns Texto sem máscara
   */
  removeMask(text: string): string {
    return text.replace(/\D/g, '');
  }

  /**
   * Formata CPF com máscara
   * @param cpf CPF sem máscara
   * @returns CPF formatado
   */
  formatCPF(cpf: string): string {
    const clean = this.removeMask(cpf);
    if (clean.length !== 11) return cpf;
    return clean.replace(/(\d{3})(\d{3})(\d{3})(\d{2})/, '$1.$2.$3-$4');
  }

  /**
   * Formata CEP com máscara
   * @param cep CEP sem máscara
   * @returns CEP formatado
   */
  formatCEP(cep: string): string {
    const clean = this.removeMask(cep);
    if (clean.length !== 8) return cep;
    return clean.replace(/(\d{5})(\d{3})/, '$1-$2');
  }

  /**
   * Formata telefone com máscara
   * @param phone Telefone sem máscara
   * @returns Telefone formatado
   */
  formatPhone(phone: string): string {
    const clean = this.removeMask(phone);
    if (clean.length === 10) {
      return clean.replace(/(\d{2})(\d{4})(\d{4})/, '($1) $2-$3');
    } else if (clean.length === 11) {
      return clean.replace(/(\d{2})(\d{5})(\d{4})/, '($1) $2-$3');
    }
    return phone;
  }

  /**
   * Calcula idade a partir da data de nascimento
   * @param birthDate Data de nascimento
   * @returns Idade em anos
   */
  calculateAge(birthDate: string | Date): number {
    const birth = new Date(birthDate);
    const today = new Date();
    let age = today.getFullYear() - birth.getFullYear();
    const monthDiff = today.getMonth() - birth.getMonth();
    
    if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birth.getDate())) {
      age--;
    }
    
    return age;
  }

  /**
   * Calcula IMC
   * @param peso Peso em kg
   * @param altura Altura em metros
   * @returns IMC
   */
  calculateBMI(peso: number, altura: number): number {
    if (altura <= 0) return 0;
    return peso / (altura * altura);
  }

  /**
   * Verifica se é obeso (IMC >= 30)
   * @param bmi IMC
   * @returns true se obeso
   */
  isObese(bmi: number): boolean {
    return bmi >= 30;
  }

  /**
   * Classifica IMC
   * @param bmi IMC
   * @returns Classificação do IMC
   */
  classifyBMI(bmi: number): string {
    if (bmi < 18.5) return 'Abaixo do peso';
    if (bmi < 25) return 'Peso normal';
    if (bmi < 30) return 'Sobrepeso';
    if (bmi < 35) return 'Obesidade grau I';
    if (bmi < 40) return 'Obesidade grau II';
    return 'Obesidade grau III';
  }

  /**
   * Valida altura
   * @param altura Altura em metros
   * @returns true se altura válida
   */
  isValidHeight(altura: number): boolean {
    return altura > 0.5 && altura < 2.5;
  }

  /**
   * Valida peso
   * @param peso Peso em kg
   * @returns true se peso válido
   */
  isValidWeight(peso: number): boolean {
    return peso > 20 && peso < 300;
  }

  /**
   * Obtém mensagem de erro para validação
   * @param field Nome do campo
   * @param errorType Tipo de erro
   * @returns Mensagem de erro
   */
  getErrorMessage(field: string, errorType: string): string {
    const messages: { [key: string]: { [key: string]: string } } = {
      cpf: {
        required: 'CPF é obrigatório',
        pattern: 'CPF deve ter formato 000.000.000-00',
        invalid: 'CPF inválido'
      },
      cep: {
        required: 'CEP é obrigatório',
        pattern: 'CEP deve ter formato 00000-000',
        invalid: 'CEP inválido'
      },
      telefoneFixo: {
        required: 'Telefone fixo é obrigatório',
        pattern: 'Telefone deve ter formato (00) 0000-0000'
      },
      celular: {
        required: 'Celular é obrigatório',
        pattern: 'Celular deve ter formato (00) 90000-0000'
      },
      email: {
        required: 'Email é obrigatório',
        email: 'Email inválido'
      },
      altura: {
        required: 'Altura é obrigatória',
        min: 'Altura mínima é 0.50m',
        max: 'Altura máxima é 2.50m'
      },
      peso: {
        required: 'Peso é obrigatório',
        min: 'Peso mínimo é 20kg',
        max: 'Peso máximo é 300kg'
      },
      nome: {
        required: 'Nome é obrigatório',
        minlength: 'Nome deve ter no mínimo 3 caracteres'
      }
    };

    return messages[field]?.[errorType] || 'Campo inválido';
  }
}
