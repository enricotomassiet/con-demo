import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Elemento } from './elemento';
import { ElementoListComponent } from './elemento-list/elemento-list.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, ElementoListComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {

  categoriaSelezionata = '';

  categorie: string[] = [
    'Utilitarie',
    'SUV',
    'Sportive',
    'Elettriche'
  ];

  elementi: Elemento[] = [
    {
      id: 1,
      nome: 'Fiat Panda',
      categoria: 'Utilitarie',
      descrizione: 'Anno 2024',
      prezzo: 16500.00,
      immagine: 'images/panda.jpeg'
    },
    {
      id: 2,
      nome: 'Renegade',
      categoria: 'SUV',
      descrizione: 'Anno 2023',
      prezzo: 30000.00,
      immagine: 'https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=900&q=80'
    },
    {
      id: 3,
      nome: 'Il nome della rosa',
      categoria: 'Gialli',
      descrizione: 'Eco',
      prezzo: 24.00,
      immagine: 'https://images.unsplash.com/photo-1503736334956-4c8f8e92946d?auto=format&fit=crop&w=900&q=80'
    },
    {
      id: 4,
      nome: 'I promessi sposi',
      categoria: 'Classico',
      descrizione: 'Manzoni',
      prezzo: 9.90,
      immagine: 'https://images.unsplash.com/photo-1547592180-85f173990554?auto=format&fit=crop&w=900&q=80'
    }
  ];

  mostraTutti(): void {
    this.categoriaSelezionata = 'Tutti';
  }

  selezionaCategoria(categoria: string): void {
    this.categoriaSelezionata = categoria;
  }

  tornaAlleCategorie(): void {
    this.categoriaSelezionata = '';
  }
}
