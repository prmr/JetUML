package org.jetuml.testarch;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import org.jetuml.diagram.Edge;
import org.jetuml.diagram.Node;
import org.junit.jupiter.api.Tag;

import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeJars;
import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@Tag("Architecture")
@AnalyzeClasses(packages = "org.jetuml", importOptions = {DoNotIncludeTests.class, DoNotIncludeJars.class})
public class ArchitectureTest {

	@ArchTest
    public static final ArchRule nodeImplementers = classes().that().implement(Node.class)
    	.should().haveSimpleNameEndingWith(Node.class.getSimpleName());
	
	@ArchTest
    public static final ArchRule edgeImplementers = classes().that().implement(Edge.class)
    	.should().haveSimpleNameEndingWith(Edge.class.getSimpleName());
	
	@ArchTest
	public static final ArchRule tipsClasses = classes().that().resideInAPackage("org.jetuml.gui.tips")
		.should().notBePublic()
		.orShould().haveSimpleName("TipDialog")
		.orShould().haveSimpleName("UserGuideGenerator");
	
	@ArchTest
	public static final ArchRule tipsUsers = classes().that().resideInAPackage("org.jetuml.gui.tips")
		.should().onlyHaveDependentClassesThat().resideInAnyPackage("org.jetuml", "org.jetuml.gui..");
}
