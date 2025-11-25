package co.edu.udea.certificacion.moduloGestionDocumentos.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/document_protection.feature/",
        glue = "co.edu.udea.certificacion.moduloGestionDocumentos.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class RunnerDocumentProtection {}