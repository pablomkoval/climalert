package ar.edu.utn.frba.dds.climalert.services.clima;

import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;

public interface IProveedorClima {
  LecturaClima obtenerClimaActual();
}
