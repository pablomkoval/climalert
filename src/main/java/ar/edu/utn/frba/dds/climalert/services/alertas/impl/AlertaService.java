package ar.edu.utn.frba.dds.climalert.services.alertas.impl;

import ar.edu.utn.frba.dds.climalert.config.AlertaProperties;
import ar.edu.utn.frba.dds.climalert.model.entities.AlertaClima;
import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import ar.edu.utn.frba.dds.climalert.services.alertas.IAlertaService;
import ar.edu.utn.frba.dds.climalert.services.clima.IClimaService;
import ar.edu.utn.frba.dds.climalert.services.notificaciones.INotificadorAlertas;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Slf4j
@Service
public class AlertaService implements IAlertaService {
  private final IClimaService climaService;
  private final INotificadorAlertas notificadorAlertas;
  private final AlertaProperties alertaProperties;

  public AlertaService(IClimaService climaService, INotificadorAlertas notificadorAlertas, AlertaProperties alertaProperties) {
    this.climaService = climaService;
    this.notificadorAlertas = notificadorAlertas;
    this.alertaProperties = alertaProperties;
  }

  @Override
  public void analizarUltimaLectura() {
    Optional<LecturaClima> ultimaLectura = climaService.obtenerUltimaLectura();
    if (ultimaLectura.isEmpty()){
      log.info("Todavía no hay lecturas para analizar");
      return;
    }
    LecturaClima lectura = ultimaLectura.get();
    if(!esCritica(lectura) && !alertaProperties.getTestAlerta()) {
      return;
    }
    AlertaClima alerta = new AlertaClima(lectura, crearDetalle(lectura));
    notificadorAlertas.notificar(alerta);
    alerta.setNotificada(true);
  }

  private boolean esCritica(LecturaClima lectura) {
    return lectura.getTemperatura() > alertaProperties.getUmbralTemperatura()
        && lectura.getHumedad() > alertaProperties.getUmbralHumedad();
  }

  private String crearDetalle(LecturaClima lectura) {
    return "Advertencia! la temperatura actual es de %.1f C° y la humedad de %d%%".formatted(lectura.getTemperatura(), lectura.getHumedad());
  }
}
