package ar.edu.utn.frba.dds.climalert.model.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class LecturaClimaODTO {
  private String ciudad;
  private Double temperatura;
  private Integer humedad;
  private Double velViento;
  private LocalDateTime fechaHora;
  private String condicion;
  private Integer precipitacion;
}
