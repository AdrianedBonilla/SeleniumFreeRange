package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/features", // Ruta a las características de Cucumber
                 glue = "src/test/java/steps", // Paquete que contiene los step definitions
                 plugin = {"pretty", "html:target/cucumber-reports.html"}// Genera un informe HTML en la carpeta target
                )

public class TestRunner {

    
}
