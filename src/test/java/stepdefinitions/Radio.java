package stepdefinitions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.examples.hooks.Hooks;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class Radio {

	@Then("I click on radiobutton1")
	public void i_click_on_radiobutton1() throws InterruptedException {
		WebElement radio1 = Hooks.driver.findElement(By.xpath("//input[@value=\"radio1\"]"));
		System.out.println("Radio Button 1:");
		System.out.println("Displayed? " + radio1.isDisplayed());
		System.out.println("Enabled? " + radio1.isEnabled());
		System.out.println("Initially Selected? " + radio1.isSelected());
		radio1.click();
		Thread.sleep(2000);
		System.out.println("After Click Selected? " + radio1.isSelected());
	}

	@Then("I click on radiobutton2")
	public void i_click_on_radiobutton2() throws InterruptedException {
		WebElement radio2 = Hooks.driver.findElement(By.xpath("//input[@value=\"radio2\"]"));
		System.out.println("Radio Button 2:");
		System.out.println("Displayed? " + radio2.isDisplayed());
		System.out.println("Enabled? " + radio2.isEnabled());
		System.out.println("Initially Selected? " + radio2.isSelected());
		radio2.click();
		Thread.sleep(2000);
		System.out.println("After Click Selected? " + radio2.isSelected());
	}

	@And("I click on radiobutton3")
	public void i_click_on_radiobutton3() throws InterruptedException {

		WebElement radio3 = Hooks.driver.findElement(By.xpath("//input[@value=\"radio3\"]"));
		System.out.println("Displayed? " + radio3.isDisplayed());
		System.out.println("Enabled? " + radio3.isEnabled());
		System.out.println("Initially Selected? " + radio3.isSelected());
		radio3.click();
		Thread.sleep(2000);
		System.out.println("After Click Selected? " + radio3.isSelected());

	}

	@Then("I should see radio buttons are selected or not")
	public void i_should_see_radio_buttons_are_selected_or_not() throws InterruptedException {
		List<WebElement> list = Hooks.driver.findElements(By.xpath("//input[@type=\"radio\"]"));

		for (int i = 0; i < list.size(); i++) {
			// System.out.println(list.get(i));
			list.get(i).click();
			Thread.sleep(2000);
		}

	}

}
