package stepdefinitions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.examples.hooks.Hooks;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class Login {

	@Then("I click on checkbox1")
	public void i_click_on_checkbox1() throws InterruptedException {
		WebElement check1 = Hooks.driver.findElement(By.id("checkBoxOption1"));
		System.out.println("Checkbox 1:");
		System.out.println("Displayed? " + check1.isDisplayed());
		System.out.println("Enabled? " + check1.isEnabled());
		System.out.println("Initially Selected? " + check1.isSelected());
		check1.click();
		Thread.sleep(2000);

		System.out.println("After Click Selected? " + check1.isSelected());
	}

	@Then("I click on checkbox2")
	public void i_click_on_checkbox2() throws InterruptedException {
		WebElement check2 = Hooks.driver.findElement(By.id("checkBoxOption2"));
		System.out.println("Checkbox 2:");
		System.out.println("Displayed? " + check2.isDisplayed());
		System.out.println("Enabled? " + check2.isEnabled());
		System.out.println("Initially Selected? " + check2.isSelected());
		check2.click();
		Thread.sleep(2000);
		System.out.println("After Click Selected? " + check2.isSelected());

	}

	@And("I click on checkbox3")
	public void i_click_on_checkbox3() throws InterruptedException {

		WebElement check3 = Hooks.driver.findElement(By.id("checkBoxOption3"));
		System.out.println("Checkbox 3:");
		System.out.println("Displayed? " + check3.isDisplayed());
		System.out.println("Enabled? " + check3.isEnabled());
		System.out.println("Initially Selected? " + check3.isSelected());
		check3.click();
		Thread.sleep(2000);
		System.out.println("After Click Selected? " + check3.isSelected());
	}

	@Then("I should see checkbox selected or not")
	public void i_should_see_checkbox_selected_or_not() throws InterruptedException {
		List<WebElement> list = Hooks.driver.findElements(By.xpath("//input[@type='checkbox']"));

		for (int i = 0; i < list.size(); i++) {
			// System.out.println(list.get(i));
			list.get(i).click();
			Thread.sleep(2000);
		}
	}

}
