package ar.edu.utn.frba.dds.climalert.model.dtos;

import ar.edu.utn.frba.dds.climalert.model.entities.LecturaClima;
import lombok.Getter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
public class LecturaClimaIDTO {
  private LocationIDTO location;
  private CurrentIDTO current;

  public LecturaClima toEntity() {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    return new LecturaClima(
        "%s, %s, %s".formatted(location.getCountry(), location.getName(), location.getRegion()),
        current.getTemp_c(),
        current.getHumidity(),
        current.getWind_kph(),
        LocalDateTime.parse(current.getLast_updated(), formatter),
        current.getCondition().getText(),
        current.getPrecip_mm()
    );
  }
}
