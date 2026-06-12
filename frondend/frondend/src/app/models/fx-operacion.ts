export interface FxOperacion {
  id?: number;
  monedaOrigen: string;
  monedaDestino: string;
  montoOrigen: number;
  tipoCambio: number;
  montoDestino?: number;
  fechaOperacion?: string;
  estado?: string;
}

export interface FxOperacionRequest {
  monedaOrigen: string;
  monedaDestino: string;
  montoOrigen: number;
  tipoCambio: number;
}
