package ar.edu.utn.frba.dds.climalert.schedulers;

import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import ar.edu.utn.frba.dds.climalert.services.clima.IClimaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ClimaScheduler {
  private final IClimaService climaService;

  public ClimaScheduler(IClimaService climaService) {
    this.climaService = climaService;
  }

  @Scheduled(cron = "${climalert.weather.intervalo}")
  public void obtenerClimaActual() {
    try {
      LecturaClima lectura = climaService.registrarClimaActual();
      log.info("Lectura climatica registrada de {}: {} C, {}% humedad", lectura.getCiudad(), lectura.getTemperatura(), lectura.getHumedad());
    } catch (RuntimeException e) {
      log.error("No se pudo obtener el clima actual: {}", e.getMessage());
    }
  }
}
