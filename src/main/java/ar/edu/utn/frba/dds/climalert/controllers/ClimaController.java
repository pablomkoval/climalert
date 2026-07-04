package ar.edu.utn.frba.dds.climalert.controllers;

import ar.edu.utn.frba.dds.climalert.model.dtos.LecturaClimaODTO;
import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import ar.edu.utn.frba.dds.climalert.services.clima.IClimaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/clima")
public class ClimaController {
  private final IClimaService climaService;

  public ClimaController(IClimaService climaService) {
    this.climaService = climaService;
  }

  @GetMapping("/lecturas")
  public ResponseEntity<List<LecturaClimaODTO>> obtenerLecturas() {
    return ResponseEntity.ok(climaService.obtenerLecturas().stream()
        .map(LecturaClima::toDTO)
        .toList());
  }
}
