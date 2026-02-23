import { Routes } from '@angular/router';
import { SaldoCajeroComponent } from './components/saldo-cajero/saldo-cajero.component';
import { RetirarCajeroComponent } from './components/retirar-cajero/retirar-cajero.component';

export const routes: Routes = [
// Ruta por defecto
  { path: '', redirectTo: 'saldo', pathMatch: 'full' },

  // Ruta para ver saldo
  { path: 'saldo', component: SaldoCajeroComponent},

  // Ruta para retirar dinero
  { path: 'retirar', component: RetirarCajeroComponent },

  // Ruta para cuando no exista
  { path: '**', redirectTo: 'saldo' }


];
