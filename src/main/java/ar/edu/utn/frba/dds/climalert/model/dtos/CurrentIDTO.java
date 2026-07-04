package ar.edu.utn.frba.dds.climalert.model.dtos;

import lombok.Getter;

@Getter
public class CurrentIDTO {
  private String last_updated;
  private Double temp_c;
  private ConditionIDTO condition;
  private Double wind_kph;
  private Integer humidity;
  private Integer precip_mm;
}
