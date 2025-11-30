package co.edu.udea.certificacion.moduloGestionDocumentos.interactions;

import co.edu.udea.certificacion.moduloGestionDocumentos.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

public class ClickOnDocument implements Interaction {
    public ClickOnDocument(){}

    private static final Target DOCUMENT = Target.the("document to open").locatedBy("Xpath");


    @Override
    public <T extends Actor> void performAs(T actor) {
        WaitTime.putWaitTimeOf(9000);
        actor.attemptsTo(Click.on(DOCUMENT));
    }

    public static ClickOnDocument called(){
        return Tasks.instrumented(ClickOnDocument.class);
    }
}