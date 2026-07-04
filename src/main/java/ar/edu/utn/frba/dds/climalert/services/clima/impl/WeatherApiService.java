package ar.edu.utn.frba.dds.climalert.services.clima.impl;

import ar.edu.utn.frba.dds.climalert.config.WeatherApiProperties;
import ar.edu.utn.frba.dds.climalert.model.dtos.LecturaClimaIDTO;
import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import ar.edu.utn.frba.dds.climalert.services.clima.IProveedorClima;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class WeatherApiService implements IProveedorClima {
  private final RestClient restClient;
  private final WeatherApiProperties properties;

  public WeatherApiService(RestClient restClient, WeatherApiProperties properties) {
    this.restClient = restClient;
    this.properties = properties;
  }

  @Override
  public LecturaClima obtenerClimaActual() {
    if(!StringUtils.hasText(properties.getApiKey())) {
      throw new RuntimeException("Falta configurar WEATHER_API_KEY");
    }
    try {
      LecturaClimaIDTO response = restClient.get()
          .uri(properties.getApiUrl() + "?key={key}&q={ciudad}&aqi=no", properties.getApiKey(), properties.getCiudad())
          .retrieve()
          .body(LecturaClimaIDTO.class);

      return response.toEntity();
    } catch (RestClientException e) {
      throw new RuntimeException("No se pudo consultar WeatherAPI");
    }
  }
}
