package demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfigurationPackage;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.aop.AopAutoConfiguration;
import org.springframework.boot.autoconfigure.availability.ApplicationAvailabilityAutoConfiguration;
import org.springframework.boot.autoconfigure.context.LifecycleAutoConfiguration;
import org.springframework.boot.http.converter.autoconfigure.HttpMessageConvertersAutoConfiguration;
import org.springframework.boot.jackson.autoconfigure.JacksonAutoConfiguration;
import org.springframework.boot.servlet.autoconfigure.HttpEncodingAutoConfiguration;
import org.springframework.boot.servlet.autoconfigure.MultipartAutoConfiguration;
import org.springframework.boot.webmvc.autoconfigure.DispatcherServletAutoConfiguration;
import org.springframework.boot.webmvc.autoconfigure.error.ErrorMvcAutoConfiguration;
import org.springframework.context.annotation.Configuration;

//@SpringBootApplication
public class DemoApplication {
	public static void main(String[] args) {
//		SpringApplication.run(DemoApplication.class, args);
		SpringApplication.run(ExplicitAutoConfigImports.class, args);
	}

	@AutoConfigurationPackage
	@ImportAutoConfiguration({
			org.springframework.boot.webmvc.autoconfigure.WebMvcAutoConfiguration.class,
			org.springframework.boot.validation.autoconfigure.ValidationAutoConfiguration.class,
			org.springframework.boot.tomcat.autoconfigure.TomcatWebServerConfiguration.class,
			org.springframework.boot.tomcat.autoconfigure.servlet.TomcatServletWebServerAutoConfiguration.class,
			org.springframework.boot.autoconfigure.task.TaskSchedulingAutoConfiguration.class,
			org.springframework.boot.autoconfigure.task.TaskExecutionAutoConfiguration.class,
			org.springframework.boot.autoconfigure.ssl.SslAutoConfiguration.class,
			org.springframework.boot.autoconfigure.context.PropertyPlaceholderAutoConfiguration.class,
			MultipartAutoConfiguration.class,
			LifecycleAutoConfiguration.class,
			JacksonAutoConfiguration.class,
			HttpMessageConvertersAutoConfiguration.class,
			HttpEncodingAutoConfiguration.class,
			ErrorMvcAutoConfiguration.class,
			DispatcherServletAutoConfiguration.class,
			ApplicationAvailabilityAutoConfiguration.class,
			AopAutoConfiguration.class

	})
	private static class ExplicitAutoConfigImports {
	}
}
