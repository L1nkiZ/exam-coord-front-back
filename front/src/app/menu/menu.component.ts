import { Component, inject } from '@angular/core';
import { AsyncPipe, NgFor } from '@angular/common';
import { MenuService } from './menu.service';

@Component({
  selector: 'app-menu',
  standalone: true,
  imports: [AsyncPipe, NgFor],
  templateUrl: './menu.component.html',
})
export class MenuComponent {
  private menuService = inject(MenuService);
  items$ = this.menuService.getAll();
}
