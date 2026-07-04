package ar.edu.utn.frba.dds.climalert.config;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@AllArgsConstructor
@ConfigurationProperties(prefix = "climalert.alertas")
public class AlertaProperties {
  private Double umbralTemperatura;
  private Integer umbralHumedad;
  private Boolean testAlerta;
}
