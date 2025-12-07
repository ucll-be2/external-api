package be.ucll.backend2.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

@Validated
// Add omdb configuration properties under the omdb prefix
@ConfigurationProperties(prefix = "omdb")
public record OmdbProperties(
        @DefaultValue("https://www.omdbapi.com") String baseUrl,
        @NotBlank String apiKey) {
}
