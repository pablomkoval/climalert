package ar.edu.utn.frba.dds.climalert.services.clima.impl;

import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import ar.edu.utn.frba.dds.climalert.repositories.ILecturasClimaRepository;
import ar.edu.utn.frba.dds.climalert.services.clima.IClimaService;
import ar.edu.utn.frba.dds.climalert.services.clima.IProveedorClima;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClimaService implements IClimaService {
  private final IProveedorClima proveedorClima;
  private final ILecturasClimaRepository lecturasClimaRepository;

  public ClimaService(IProveedorClima proveedorClima, ILecturasClimaRepository lecturasClimaRepository) {
    this.proveedorClima = proveedorClima;
    this.lecturasClimaRepository = lecturasClimaRepository;
  }

  @Override
  public LecturaClima registrarClimaActual() {
    LecturaClima lectura = proveedorClima.obtenerClimaActual();
    return lecturasClimaRepository.save(lectura);
  }

  @Override
  public Optional<LecturaClima> obtenerUltimaLectura() {
    return lecturasClimaRepository.findLatest();
  }

  @Override
  public List<LecturaClima> obtenerLecturas() {
    return lecturasClimaRepository.findAll();
  }
}
