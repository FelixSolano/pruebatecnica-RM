import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { FxOperacion, FxOperacionRequest } from '../models/fx-operacion';

@Injectable({
  providedIn: 'root'
})
export class FxService {
  private apiUrl = 'http://localhost:8081/api/fx/operaciones';

  constructor(private http: HttpClient) {}

  listarOperaciones(estado?: string): Observable<FxOperacion[]> {
    let url = this.apiUrl;
    if (estado) {
      url += `?estado=${estado}`;
    }
    return this.http.get<FxOperacion[]>(url);
  }

  registrarOperacion(operacion: FxOperacionRequest): Observable<FxOperacion> {
    return this.http.post<FxOperacion>(this.apiUrl, operacion);
  }

  actualizarEstado(id: number, estado: string): Observable<FxOperacion> {
    return this.http.patch<FxOperacion>(`${this.apiUrl}/${id}/estado`, { estado });
  }
}
