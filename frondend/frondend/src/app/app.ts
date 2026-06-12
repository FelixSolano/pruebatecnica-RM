import { Component } from '@angular/core';
import { FxOperacionComponent } from './components/fx-operacion/fx-operacion.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [FxOperacionComponent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  title = 'frondend';
}
