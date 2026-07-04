package ar.edu.utn.frba.dds.climalert.model.entities;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
public class AlertaClima {
  private LecturaClima lecturaClima;
  private String detalle;
  private LocalDateTime fechaHora;//fechaHora en que se genero la alerta, no de la lectura
  @Setter
  private boolean notificada;

  public AlertaClima(LecturaClima lecturaClima, String detalle) {
    this.lecturaClima = lecturaClima;
    this.detalle = detalle;
    this.fechaHora = LocalDateTime.now();
    this.notificada = false;
  }
}
