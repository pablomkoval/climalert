package ar.edu.utn.frba.dds.climalert.repositories.impl;

import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import ar.edu.utn.frba.dds.climalert.repositories.ILecturasClimaRepository;
import org.springframework.stereotype.Repository;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class LecturasClimaRepository implements ILecturasClimaRepository {
  private final Map<Long, LecturaClima> lecturas = new HashMap<>();
  private Long idActual = 0L;

  @Override
  public List<LecturaClima> findAll() {
    return lecturas.values().stream().toList();
  }

  @Override
  public LecturaClima findById(Long id) {
    LecturaClima lectura = lecturas.getOrDefault(id, null);
    if (lectura == null) throw new RuntimeException("No se encontro la lectura de clima con el id:" + id);
    return lectura;
  }

  @Override
  public void deleteById(Long id) {
    if(lecturas.remove(id) == null) throw new RuntimeException("No se encontro la lectura de clima con el id:" + id);
  }

  @Override
  public LecturaClima save(LecturaClima lectura) {
    if (lectura.getId() == null) lectura.setId(idActual++);
    lecturas.put(lectura.getId(), lectura);
    return lectura;
  }

  //podria traer el de ultimo id pero para una base de datos real seria mas prolijo esto creo
  @Override
  public Optional<LecturaClima> findLatest() {
    return lecturas.values().stream()
        .max(Comparator.comparing(LecturaClima::getFechaHora));
  }
}
