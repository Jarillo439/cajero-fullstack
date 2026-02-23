export interface Billete {
  valor: number;
  cantidad: number;
}

export interface RetiroResponse {
  mensaje: string;
  billetes: Billete[];
}