package ar.edu.utn.frba.dds.climalert.services.notificaciones.impl;

import ar.edu.utn.frba.dds.climalert.config.NotificadorProperties;
import ar.edu.utn.frba.dds.climalert.model.entities.AlertaClima;
import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import ar.edu.utn.frba.dds.climalert.services.notificaciones.INotificadorAlertas;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificadorAlertas implements INotificadorAlertas {
  private final JavaMailSender javaMailSender;
  private final NotificadorProperties properties;

  public NotificadorAlertas(JavaMailSender javaMailSender, NotificadorProperties properties) {
    this.javaMailSender = javaMailSender;
    this.properties = properties;
  }

  @Override
  public void notificar(AlertaClima alertaClima) {
    if(!properties.getHabilitado()) {
      log.warn("Envio de mail deshabilitado. Alerta {}", alertaClima.getDetalle());
      return;
    }

    SimpleMailMessage message = new SimpleMailMessage();
    message.setFrom(properties.getFrom());
    message.setTo(properties.getDestinatarios().toArray(String[]::new));
    message.setSubject("Climalert - alerta meteorologica");
    message.setText(crearCuerpo(alertaClima));
    javaMailSender.send(message);
  }

  private String crearCuerpo(AlertaClima alertaClima) {
    LecturaClima lectura = alertaClima.getLecturaClima();
    return """
           Se detectaron condiciones climaticas criticas.
           
           Detalle: %s
           Ubicacion: %s
           Fecha/hora: %s
           Temperatura: %.1f C
           Humedad: %d%%
           Condicion: %s
           Viento: %.1f kph
           """.formatted(
           alertaClima.getDetalle(),
           lectura.getCiudad(),
           lectura.getFechaHora(),
           lectura.getTemperatura(),
           lectura.getHumedad(),
           lectura.getCondicion(),
           lectura.getVelViento()
    );
  }
}
