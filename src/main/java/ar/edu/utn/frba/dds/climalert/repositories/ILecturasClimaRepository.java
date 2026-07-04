package ar.edu.utn.frba.dds.climalert.repositories;

import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import java.util.List;
import java.util.Optional;

public interface ILecturasClimaRepository {
  List<LecturaClima> findAll();
  LecturaClima findById(Long id);
  void deleteById(Long id);
  LecturaClima save(LecturaClima lectura);
  Optional<LecturaClima> findLatest();
}
