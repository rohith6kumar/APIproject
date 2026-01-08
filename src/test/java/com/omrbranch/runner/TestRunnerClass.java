package com.omrbranch.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.jvmreport.JVMReport;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(tags = "@tc7", dryRun = false, plugin = { "pretty", "html:target\\output.html",
		"json:target\\output.json" }, glue = "com.omrbranch.stepdefinition", features = "src\\test\\resources\\Features")
public class TestRunnerClass extends BaseClass {

	@AfterClass
	public static void afterClass() {
		JVMReport.generateJVMReport(getProjectPath() + "\\target\\output.json");
	}

}
