package mandatoryField;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CreateFormPage;
import pages.FormsPage;
import pages.LoginPage;

public class MandatoryFieldTest extends BaseTests {

    @Test
    public void verifyMandatoryFieldIsEnforced() throws InterruptedException {

        driver.get("https://www.planradar.com");

        LoginPage login = new LoginPage(driver);
        login.login("eng.omar.hussein@outlook.com", "P@ssW0rdforplanradaracc");

        FormsPage forms = new FormsPage(driver);
        forms.openForms();
        Thread.sleep(2000);

        forms.clickCreateForm();

        CreateFormPage create = new CreateFormPage(driver);
        create.setFormName("Automation Mandatory Field Test");
        create.addMandatoryField();
        create.saveForm();

        Thread.sleep(1500);
        create.submitForm();

        Assert.assertTrue(create.mandatoryErrorVisible(),
                "Mandatory field error message was NOT displayed.");
    }
}
