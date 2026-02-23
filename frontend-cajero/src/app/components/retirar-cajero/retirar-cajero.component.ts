import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CajeroService } from '../../services/cajero.service';
import { RetiroResponse } from '../../Modelo/RetiroResponse';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-retirar-cajero',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './retirar-cajero.component.html',
  styleUrl: './retirar-cajero.component.css'
})
export class RetirarCajeroComponent {
  monto: number = 0;
  resultado: RetiroResponse | null = null;
  error: string = '';
  billetesArray: any[]=[];

  constructor(private cajeroService: CajeroService, private router:Router) {}

 retirar() {
  this.cajeroService.retirar(this.monto).subscribe({
    next: (data) => {
      console.log(data);
      this.resultado = data;
      this.billetesArray = Object.entries(data).map(([valor, cantidad]) => ({
    valor: Number(valor),
    cantidad: cantidad}));

      // Espera 1 segundo y redirige
      setTimeout(() => {
        this.router.navigate(['/saldo']);
      }, 5000);
    },
    error: (err) => {
      this.error = "No se pudo realizar el retiro";
    }
  });
}

irASaldo() {
  this.router.navigate(['/saldo']);
}
}

    
