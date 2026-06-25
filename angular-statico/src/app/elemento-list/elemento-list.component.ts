import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Elemento } from '../elemento';

@Component({
  selector: 'app-elemento-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './elemento-list.component.html',
  styleUrl: './elemento-list.component.css'
})
export class ElementoListComponent {

  @Input({ required: true }) categoria = '';
  @Input({ required: true }) elementi: Elemento[] = [];
  @Output() indietro = new EventEmitter<void>();

  get elementiFiltrati(): Elemento[] {
    if (this.categoria === 'Tutti') {
      return this.elementi.slice(0, 4);
    }

    return this.elementi
      .filter(elemento => elemento.categoria === this.categoria)
      .slice(0, 4);
  }

  tornaIndietro(): void {
    this.indietro.emit();
  }
}
