import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RetirarCajeroComponent } from './retirar-cajero.component';

describe('RetirarCajeroComponent', () => {
  let component: RetirarCajeroComponent;
  let fixture: ComponentFixture<RetirarCajeroComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RetirarCajeroComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RetirarCajeroComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
