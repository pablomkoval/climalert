package ar.edu.utn.frba.dds.climalert.services.alertas;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ar.edu.utn.frba.dds.climalert.config.AlertaProperties;
import ar.edu.utn.frba.dds.climalert.model.entities.AlertaClima;
import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import ar.edu.utn.frba.dds.climalert.services.alertas.impl.AlertaService;
import ar.edu.utn.frba.dds.climalert.services.clima.IClimaService;
import ar.edu.utn.frba.dds.climalert.services.notificaciones.INotificadorAlertas;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class AlertasServiceTest {
  @Mock
  private IClimaService climaService;
  @Mock
  private INotificadorAlertas notificadorAlertas;

  private final AlertaProperties alertaProperties = new AlertaProperties(35.0, 60, false);

  @InjectMocks
  private AlertaService alertaService;

  @Test
  void generaAlertaCuandoTemperaturaYHumedadSuperanUmbrales() {
    alertaService = new AlertaService(climaService, notificadorAlertas, alertaProperties);
    LecturaClima lectura = new LecturaClima("CABA", 36.5, 70, 15.0, LocalDateTime.now(), "Soleado", 12);

    when(climaService.obtenerUltimaLectura()).thenReturn(Optional.of(lectura));

    alertaService.analizarUltimaLectura();

    verify(notificadorAlertas).notificar(any(AlertaClima.class));
  }

  @Test
  void noGeneraAlertaCuandoSoloSuperaLaTemperatura() {
    alertaService = new AlertaService(climaService, notificadorAlertas, alertaProperties);

    LecturaClima lectura = new LecturaClima(
        "CABA",
        36.5,
        50,
        12.0,
        LocalDateTime.now(),
        "Soleado",
        38
    );

    when(climaService.obtenerUltimaLectura())
        .thenReturn(Optional.of(lectura));

    alertaService.analizarUltimaLectura();

    verify(notificadorAlertas, never()).notificar(any(AlertaClima.class));
  }
}
