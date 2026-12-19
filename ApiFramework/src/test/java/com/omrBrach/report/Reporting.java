package com.omrBrach.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;





public class Reporting extends com.omrBrach.utility.BaseClass {
	
	public static void generateJvmReport(String jsonFile) {

		String jvmReportPath = getProjectPath() + "\\target";

		File file = new File(jvmReportPath);

		Configuration configuration = new Configuration(file, "Facebook Automation Project");




		configuration.addClassifications("Project Name", "Facebook");

		configuration.addClassifications("Browser Name", "Chrome");

		configuration.addClassifications("Browser Version", "154");

		configuration.addClassifications("OS", "Windows 11");

		configuration.addClassifications("Environment", "QA");

		configuration.addClassifications("Testing Type", "Regression");

		configuration.addClassifications("Sprint", "34");

		configuration.addClassifications("Build Number", "Build-34.1");

		configuration.addClassifications("Tester Name", "Velmurugan");

		configuration.addClassifications("Execution Type", "Automation");




		List<String> jsonFiles = new ArrayList<String>();

		jsonFiles.add(jsonFile);




		ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);

		reportBuilder.generateReports();

	}

}
