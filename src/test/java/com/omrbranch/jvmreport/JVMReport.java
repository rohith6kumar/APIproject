package com.omrbranch.jvmreport;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class JVMReport extends BaseClass {

	// 1. Create Object for configuration class
	public static void generateJVMReport(String jsonFileReport) {
		Configuration configuration = new Configuration(new File(getProjectPath() + "\\target"), "Omr Branch API Testing Project");

		// 2. key, value --> Design Purpose - browser, OS, sprint
		configuration.addClassifications("Environment", "QA");
		configuration.addClassifications("Base URL", "https://www.omrbranch.com/api");
		configuration.addClassifications("OS", "WIN 11");
		configuration.addClassifications("Sprint", "35");
		configuration.addClassifications("Sprint", "35");

		// 3. Create Object for ReportBuilder Class -> pass json file to read results
		List<String> jsonFiles = new ArrayList<>();
		jsonFiles.add(jsonFileReport);
		ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);

		// 4. Generate JVM Report
		reportBuilder.generateReports();

	}

}
