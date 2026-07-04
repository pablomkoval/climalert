package ar.edu.utn.frba.dds.climalert.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "climalert.weather")
public class WeatherApiProperties {
  private String apiUrl;
  private String apiKey;
  private String ciudad;
}
