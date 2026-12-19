package com.omrBrach.runner;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.omrBrach.report.Reporting;
import com.omrBrach.utility.BaseClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;




@RunWith(Cucumber.class)




@CucumberOptions(tags = "@Login", dryRun = false, snippets = SnippetType.CAMELCASE, stepNotifications = false, monochrome = true, publish = true,




plugin = { "pretty", "html:target\\output.html", "junit:target\\output.xml", "json:target\\output.json" },




name = { "" },




glue = { "com.omrbranch.stepdefinition", "com.omrbranch.hooks" },




features = "src\\test\\resources")







public class TestRunner extends BaseClass{

	@AfterClass

	public static void afterClass() {




	Reporting.generateJvmReport(getProjectPath() + "\\target\\output.json");

	}	
}
