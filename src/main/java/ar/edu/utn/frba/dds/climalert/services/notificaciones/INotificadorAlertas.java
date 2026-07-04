package ar.edu.utn.frba.dds.climalert.services.notificaciones;

import ar.edu.utn.frba.dds.climalert.model.entities.AlertaClima;

public interface INotificadorAlertas {
  void notificar(AlertaClima alertaClima);
}
