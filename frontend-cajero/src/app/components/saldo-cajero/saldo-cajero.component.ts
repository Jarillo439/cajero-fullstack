import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CajeroService } from '../../services/cajero.service';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-saldo-cajero',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './saldo-cajero.component.html',
  styleUrl: './saldo-cajero.component.css'
})
export class SaldoCajeroComponent {
 saldo: number = 0;
 dinero: any[]=[];

  constructor(private cajeroService: CajeroService, private router:Router) {}

  ngOnInit(): void {
    this.obtenerSaldo();
    this.obtenerDinero();
  }

  obtenerSaldo() {
    this.cajeroService.obtenerSaldo().subscribe(data => {
      this.saldo = data;
    });
  }

  obtenerDinero() {
  this.cajeroService.obtenerDinero().subscribe(data => {
    this.dinero = data;
  });
}

volver() {
  this.router.navigate(['/retirar']);
}
}