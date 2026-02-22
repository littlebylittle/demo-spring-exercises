package features.aaa;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;


@Configuration
@EnableConfigurationProperties(AAAConfiguration.Properties.class)
@EnableScheduling
class AAAConfiguration {
    @Validated
    @ConfigurationProperties(prefix = "feature.aaa")
    public record Properties(
            @Min(1) long timeout,
            @NotBlank String message
    ) {
    }
}
