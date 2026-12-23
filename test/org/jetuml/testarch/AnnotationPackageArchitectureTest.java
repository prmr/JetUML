package org.jetuml.testarch;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import org.jetuml.annotations.Singleton;

import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeJars;
import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTag;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "org.jetuml", importOptions = { DoNotIncludeTests.class, DoNotIncludeJars.class })
@ArchTag("Architecture")
public class AnnotationPackageArchitectureTest {

	@ArchTest
	public static final ArchRule allAnnotations = classes().that().resideInAPackage("org.jetuml.annotations")
		.should().beInterfaces();
	
	@ArchTest
	public static final ArchRule haveTarget = classes().that().resideInAPackage("org.jetuml.annotations")
		.should().beAnnotatedWith(Target.class);
	
	@ArchTest
	public static final ArchRule haveRetention = classes().that().resideInAPackage("org.jetuml.annotations")
		.should().beAnnotatedWith(Retention.class);
	
	@ArchTest
	public static final ArchRule singleton = classes().that().areAnnotatedWith(Singleton.class)
		.should().haveOnlyPrivateConstructors();
}
