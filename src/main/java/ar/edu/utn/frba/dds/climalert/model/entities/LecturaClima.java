package ar.edu.utn.frba.dds.climalert.model.entities;

import ar.edu.utn.frba.dds.climalert.model.dtos.LecturaClimaODTO;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
public class LecturaClima {
  @Setter
  private Long id;
  private String ciudad;
  private Double temperatura;
  private Integer humedad;
  private Double velViento;
  private LocalDateTime fechaHora;
  private String condicion;
  private Integer precipitacion;
  public LecturaClima(String ciudad, Double temperatura, Integer humedad, Double velViento, LocalDateTime fechaHora, String condicion, Integer precipitacion) {
    this.ciudad = ciudad;
    this.temperatura = temperatura;
    this.humedad = humedad;
    this.velViento = velViento;
    this.fechaHora = fechaHora;
    this.condicion = condicion;
    this.precipitacion = precipitacion;
  }

  public LecturaClimaODTO toDTO() {
    return new LecturaClimaODTO(
        ciudad,
        temperatura,
        humedad,
        velViento,
        fechaHora,
        condicion,
        precipitacion
    );
  }
}
