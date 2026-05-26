import { Component, signal, PLATFORM_ID, Inject } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';

import { RegistraService } from '../../service/registar/registra-service';
import { RegistroInterface } from '../../interface/registro-interface';
import { form, FormField, required } from '@angular/forms/signals';
import { SecurityService } from '../../service/SecurityService/security-service';
import { OperacionInterface } from '../../interface/operacion-interface';

@Component({
  selector: 'app-principal',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule,FormField],
  templateUrl: './principal.html',
  styleUrl: './principal.css',
})
export class Principal {
  error:boolean = false
  
  message: any = '';
  mostrarMensaje = signal(true);
  mostrarSeccion = signal(false);
  mostrarRegistro = signal(true);

  recordModel = signal<RegistroInterface>({
    name: '',
    password: ''
  });

  operationModel = signal<OperacionInterface>({
    operacion: '',
    importe: 0,
    cliente:'',
    secreto:''
  });

  recordForm = form(this.recordModel, (schemaPath) => {
    required(schemaPath.name, {message: 'Usuario es requerido'});
    required(schemaPath.password, {message: 'Password es requerido'});
  });

   operationForm = form(this.operationModel, (schemaPath) => {
    required(schemaPath.operacion, {message: 'Operacion es requerido'});
    required(schemaPath.importe, {message: 'Importe es requerido'});
    required(schemaPath.cliente, {message: 'Cliente es requerido'});
    required(schemaPath.secreto, {message: 'Secreto es requerido'});
  });

  constructor(
    private service: RegistraService,
    private securityService: SecurityService
  ) {}

  async onSubmit(event: Event): Promise<void> {
    event.preventDefault();
    this.mostrarMensaje.set(true);
    if (this.recordForm().invalid()) return;

    const encryptedUser = await this.securityService.encryptPassword(this.recordModel().name);

    const encryptedPass = await this.securityService.encryptPassword(this.recordModel().password);

    const payload: RegistroInterface = {
      name: encryptedUser,
      password: encryptedPass
    };

    console.log(payload)

    this.service.postRecord(payload).subscribe({
      error: (data: any) => {
          this.error = true
          this.message = data.error.message
          console.log(data)
          this.mostrarMensaje.set(true);
          this.ocultarMensaje();
      },
      next: (data: any) => {
        this.error = false
        this.message = 'Se registro usuario correctamente'
        this.recordModel.set({
          name: '',
          password: '',
         
        });
        this.recordForm().reset();
        this.mostrarMensaje.set(true);
        this.mostrarSeccion.set(true);
        this.mostrarRegistro.set(false);
        this.ocultarMensaje();
      },
    });
  }

  onSubmitOperacion(event: Event): void {
    event.preventDefault();
    
    this.mostrarMensaje.set(true);
    if (this.operationForm().invalid()) return;

    this.service.postOperation(this.operationModel()).subscribe({
      error: (data: any) => {
          this.error = true
          this.message = data.error.details
          console.log(data)
          this.mostrarMensaje.set(true);
          this.ocultarMensaje();
          
        },
      next: (data: any) => {
        console.log(data);
        this.error = false
        this.message = 'Se registro operacion correctamente'
        this.operationModel.set({
          operacion: '',
          importe: 0,
          cliente:'',
          secreto:''
        });
        this.operationForm().reset();
        this.mostrarMensaje.set(true);
        this.mostrarMensaje.set(true);
        this.ocultarMensaje();
      }
    })
  }

  ocultarMensaje(): void {
    setTimeout(() => {
        this.mostrarMensaje.set(false);
        this.message = '';
      }, 10000);
  }

}
