package electronica360;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Electronica360Application {

    public static void main(String[] args) {

        SpringApplication app = new SpringApplication(Electronica360Application.class);

        app.setWebApplicationType(WebApplicationType.SERVLET);

        app.run(args);
    }

}