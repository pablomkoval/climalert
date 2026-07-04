package ar.edu.utn.frba.dds.climalert.schedulers;

import ar.edu.utn.frba.dds.climalert.services.alertas.IAlertaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AlertaScheduler {
  private final IAlertaService alertaService;
  public AlertaScheduler(IAlertaService alertaService) {
    this.alertaService = alertaService;
  }

  @Scheduled(cron= "${climalert.alertas.intervalo}")
  public void analizarUltimaLectura() {
    alertaService.analizarUltimaLectura();
  }
}
