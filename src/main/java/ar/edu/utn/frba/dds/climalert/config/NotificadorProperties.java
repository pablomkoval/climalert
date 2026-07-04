package ar.edu.utn.frba.dds.climalert.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import java.util.List;

@Getter
@Setter
@ConfigurationProperties(prefix = "climalert.mail")
public class NotificadorProperties {
  private Boolean habilitado;
  private List<String> destinatarios;
  private String from;
}
