package org.jetuml.testarch;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import org.jetuml.diagram.Edge;
import org.jetuml.diagram.Node;

import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeJars;
import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTag;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "org.jetuml", importOptions = {DoNotIncludeTests.class, DoNotIncludeJars.class})
@ArchTag("Architecture")
public class DiagramPackageArchitectureTest {

	@ArchTest
    public static final ArchRule nodeImplementers = classes().that().implement(Node.class)
    	.should().haveSimpleNameEndingWith(Node.class.getSimpleName());
	
	@ArchTest
    public static final ArchRule edgeImplementers = classes().that().implement(Edge.class)
    	.should().haveSimpleNameEndingWith(Edge.class.getSimpleName());
}
