package com.org.TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\FeatureFile\\TC002assetEdit.feature", glue = {
		                "com.cpt.sbanextgen.StepDefinition" }, plugin = { "pretty", "html:target/cucumber/report.html",
				"json:target/cucumber/report1.json",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
				})

public class RunnerClass {

}