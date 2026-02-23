import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SaldoCajeroComponent } from './saldo-cajero.component';

describe('SaldoCajeroComponent', () => {
  let component: SaldoCajeroComponent;
  let fixture: ComponentFixture<SaldoCajeroComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SaldoCajeroComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SaldoCajeroComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
