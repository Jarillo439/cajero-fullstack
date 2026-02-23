import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class CajeroService {
 // URL de tu backend
  private apiUrl = 'http://localhost:7575/api/v1/cajero';

  constructor(private http: HttpClient) { }

  // 🔹 Método para retirar dinero
  retirar(monto: number): Observable<any> {
    return this.http.post<any>(
      `${this.apiUrl}/retirar?monto=${monto}`,
      {}
    );
  }

  // 🔹 Método para consultar saldo
  obtenerSaldo(): Observable<number> {
    return this.http.get<number>(
      `${this.apiUrl}/saldo`
    );
  }

  obtenerDinero() {
  return this.http.get<any[]>('http://localhost:7575/api/v1/cajero/dinero');
}
}