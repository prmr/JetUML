package org.jetuml.testarch;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeJars;
import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTag;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "org.jetuml", importOptions = { DoNotIncludeTests.class, DoNotIncludeJars.class })
@ArchTag("Architecture")
public class ApplicationPackageArchitectureTest {
	
	private static final String[] allowedPackages = {
		"java..",
		"org.jetuml",
		"org.jetuml.application",
		"org.jetuml.annotations",
		"org.jetuml.diagram..",
		"org.jetuml.geom"
	};

	@ArchTest
	public static final ArchRule allowedDependencies = classes().that().resideInAPackage("org.jetuml.application")
		.should().onlyDependOnClassesThat().resideInAnyPackage(allowedPackages);
}
