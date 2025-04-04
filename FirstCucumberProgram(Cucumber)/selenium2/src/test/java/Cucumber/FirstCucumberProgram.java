package Cucumber;
import static org.testng.Assert.assertTrue;
import org.openqa.selenium.WebDriver;
import Dinshgnada.ShaganCore;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FirstCucumberProgram {
    
    private WebDriver driver;
    private ShaganCore ob;
    
    public FirstCucumberProgram() {
        this.driver = Hooks.getDriver();
        this.ob = new ShaganCore(driver);
    }

    @Given("I am on the dinshagna homepage")
    public void i_am_on_the_dinshagna_homepage() {
        driver.get("https://dinshagnadaco.com/");
    }

    @When("I click on the sikhwedding")
    public void i_click_on_the_sikhwedding() {
        ob.sikhWedding();
    }

    @When("I select a Golden Sword")
    public void i_select_a_golden_sword() {
        ob.goldenSword();
    }

    @When("I add it to the cart")
    public void i_add_the_it_to_the_cart() {
        ob.ClickonAddToCart();
       }

    @When("I view the cart")
    public void i_view_the_cart() throws InterruptedException  {
    	Thread.sleep(2000);
        ob.clickonViewCart();
    }

    @Then("I should see the Golden Sword in the cart")
    public void i_should_see_the_golden_sword_in_the_cart() {
        assertTrue(driver.getPageSource().contains("Golden Wedding Sword"));
    }
   
    @When("I click on the Casual Kirpan")
    public void i_click_on_the_casual_kirpan() {
        ob.casualKirpan();
    }

    @When("I select a Tega Kirpan")
    public void i_select_a_Tega_kirpan() {
        ob.tegaKirpan();
    }

    @When("I add item to the cart")
    public void i_add_item_to_the_cart()  {
        ob.ClickonAddToCart();
       
    }

    @When("I view the item in the cart")
    public void i_view_the_item_in_the_cart() throws InterruptedException {
        Thread.sleep(2000);
    	ob.clickonViewCart();
    }

    @Then("I should see the Tega Kirpan in the cart")
    public void i_should_see_the_Tega_kirpan_in_the_cart() {
        assertTrue(driver.getPageSource().contains("Tega Kirpan"));
    }
    @When("I click on the Sikh Kirpan")
    public void i_click_on_the_sikh_kirpan() {
    	 ob.SikhKirpan1();
    }

    @When("I select a BoneHandleKirpan")
    public void i_select_a_bone_handle_kirpan() {
    	ob.boneHandle();
    }

    @When("I add item  bone handle to the cart")
    public void i_add_item_bone_handle_to_the_cart() {
    	ob.ClickonAddToCart();
    }
    @When("I view the bonehandle in the cart")
    public void i_view_the_bonehandle_in_the_cart() throws InterruptedException {
 	    Thread.sleep(2000);
 	    ob.clickonViewCart();
    }

    @Then("I should see the Bone Handle Kirpan in the cart")
    public void i_should_see_the_bone_handle_kirpan_in_the_cart() {
    	  assertTrue(driver.getPageSource().contains("Pesh Kabz Kirpan With Bone Handle And Sarabloh Blade"));
    }

    @When("I click on the Kara")
    public void i_click_on_the_kara() {
    	 ob.sKara();
    }

    @When("I select a SarabLoh Kara")
    public void i_select_a_sarab_loh_kara() {
    	 ob.sarabLohkara();
    }

    @When("I Select the size of Kara")
    public void i_select_the_size_of_kara() {
    	  ob.dragSize("6");
    }

    @When("I add Sarabloh Kara  to the cart")
    public void i_add_sarabloh_kara_to_the_cart() {
    	 ob.ClickonAddToCart();
    }

    @When("I view the kara in the cart")
    public void i_view_the_kara_in_the_cart() throws InterruptedException {
    	 Thread.sleep(3000);
         ob.clickonViewCart();  
    }

    @Then("I should see the Sarabloh kara in the cart")
    public void i_should_see_the_sarabloh_kara_in_the_cart() {
       assertTrue(driver.getPageSource().contains("Sarabloh Design Cut Kara"));
    }



}
