package org.jetuml.testarch;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeJars;
import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTag;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "org.jetuml", importOptions = {DoNotIncludeTests.class, DoNotIncludeJars.class})
@ArchTag("Architecture")
public class TipsPackageArchitectureTest {

	@ArchTest
	public static final ArchRule tipsClasses = classes().that().resideInAPackage("org.jetuml.gui.tips")
		.should().notBePublic()
		.orShould().haveSimpleName("TipDialog")
		.orShould().haveSimpleName("UserGuideGenerator");
	
	@ArchTest
	public static final ArchRule tipsUsers = classes().that().resideInAPackage("org.jetuml.gui.tips")
		.should().onlyHaveDependentClassesThat().resideInAnyPackage("org.jetuml", "org.jetuml.gui..");
}
