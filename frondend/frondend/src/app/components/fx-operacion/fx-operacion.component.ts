import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { FxService } from '../../services/fx.service';
import { FxOperacion } from '../../models/fx-operacion';

@Component({
  selector: 'app-fx-operacion',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './fx-operacion.component.html',
  styleUrls: ['./fx-operacion.component.css']
})
export class FxOperacionComponent implements OnInit {
  form!: FormGroup;
  operaciones: FxOperacion[] = [];
  montoDestinoCalculado: number = 0;
  errorMessage: string = '';

  constructor(private fb: FormBuilder, private fxService: FxService) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      monedaOrigen: ['', Validators.required],
      monedaDestino: ['', Validators.required],
      montoOrigen: [null, [Validators.required, Validators.min(0.01)]],
      tipoCambio: [null, [Validators.required, Validators.min(0.000001)]]
    });

    this.form.valueChanges.subscribe(v => {
      const monto = v.montoOrigen || 0;
      const tc = v.tipoCambio || 0;
      this.montoDestinoCalculado = monto * tc;
    });

    this.cargarOperaciones();
  }

  cargarOperaciones(): void {
    this.fxService.listarOperaciones().subscribe({
      next: (data) => this.operaciones = data,
      error: (err) => console.error(err)
    });
  }

  onSubmit(): void {
    if (this.form.invalid) return;
    
    if (this.form.value.monedaOrigen === this.form.value.monedaDestino) {
      this.errorMessage = 'Las monedas de origen y destino deben ser distintas';
      return;
    }
    this.errorMessage = '';

    this.fxService.registrarOperacion(this.form.value).subscribe({
      next: () => {
        this.form.reset();
        this.montoDestinoCalculado = 0;
        this.cargarOperaciones();
      },
      error: (err) => {
        this.errorMessage = err.error?.error || 'Error al registrar';
      }
    });
  }

  anular(id: number | undefined): void {
    if (!id) return;
    this.fxService.actualizarEstado(id, 'ANULADA').subscribe({
      next: () => this.cargarOperaciones(),
      error: (err) => {
        this.errorMessage = err.error?.error || 'Error al anular';
      }
    });
  }

  ejecutar(id: number | undefined): void {
    if (!id) return;
    this.fxService.actualizarEstado(id, 'EJECUTADA').subscribe({
      next: () => this.cargarOperaciones(),
      error: (err) => {
        this.errorMessage = err.error?.error || 'Error al ejecutar';
      }
    });
  }
}
