package ar.edu.utn.frba.dds.climalert.services.clima;

import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import java.util.List;
import java.util.Optional;

public interface IClimaService {
  LecturaClima registrarClimaActual();

  Optional<LecturaClima> obtenerUltimaLectura();

  List<LecturaClima> obtenerLecturas();
}
