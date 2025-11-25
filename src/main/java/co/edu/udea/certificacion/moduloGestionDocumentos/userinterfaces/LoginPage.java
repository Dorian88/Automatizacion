package co.edu.udea.certificacion.moduloGestionDocumentos.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage extends PageObject {
    public LoginPage(){}

    public static final Target INPUT_TEXT = Target.the("Text Box ini").locatedBy("//*[@id='root']/div[2]/div/div[2]/div/div[2]/div[2]/div[2]/div/div[1]/button");
}