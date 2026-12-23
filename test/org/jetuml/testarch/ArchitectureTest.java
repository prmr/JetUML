package org.jetuml.testarch;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import org.jetuml.diagram.Node;
import org.junit.jupiter.api.Tag;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@Tag("Architecture")
@AnalyzeClasses(packages = "org.jetuml")
public class ArchitectureTest {

	@ArchTest
    public static final ArchRule nodeImplementers = classes().that().implement(Node.class)
    	.should().haveSimpleNameEndingWith(Node.class.getSimpleName());
}
