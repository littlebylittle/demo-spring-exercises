package demo;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.EnableScheduling;


@Configuration
@Profile({"feature-aaa", "test-feature-aaa"})
@ComponentScan(basePackages = "features.aaa")
@EnableScheduling
public class BootstrapAAAConfiguration {
}