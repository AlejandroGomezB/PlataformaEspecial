import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { RegistroInterface } from '../../interface/registro-interface';
import { OperacionInterface } from '../../interface/operacion-interface';

@Injectable({
  providedIn: 'root',
})
export class RegistraService {
  private urlBase: string = 'http://localhost:8081/plataformaEspecial/1/api';

  constructor(private http: HttpClient){}

  public postRecord(registro:RegistroInterface ) {
      return this.http.post(this.urlBase+'/usuario/v1/',registro);
  }

  public postSesion(registro:RegistroInterface ) {
      return this.http.post(this.urlBase+'/usuario/v1/validate',registro);
  }

  public postOperation(operacion:OperacionInterface ) {
      return this.http.post(this.urlBase+'/operacion/v1/',operacion);
  }

}
