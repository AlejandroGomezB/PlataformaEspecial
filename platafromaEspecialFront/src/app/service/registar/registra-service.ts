import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { RegistroInterface } from '../../interface/registro-interface';
import { OperacionInterface } from '../../interface/operacion-interface';

@Injectable({
  providedIn: 'root',
})
export class RegistraService {
  private url: string = 'http://localhost:8081/plataformaEspecial/1/api/usuario/v1/';
  private url2: string = 'http://localhost:8081/plataformaEspecial/1/api/operacion/v1/';

  constructor(private http: HttpClient){}

  public getRecords(): Observable<any> {
      return this.http.get<any>(this.url);
  }

  public postRecord(registro:RegistroInterface ) {
      return this.http.post(this.url,registro);
  }

  public postOperation(operacion:OperacionInterface ) {
      return this.http.post(this.url,operacion);
  }

}
