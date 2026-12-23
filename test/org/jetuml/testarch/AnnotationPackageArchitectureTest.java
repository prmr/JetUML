/*******************************************************************************
 * JetUML - A desktop application for fast UML diagramming.
 *
 * Copyright (C) 2026 by McGill University.
 *     
 * See: https://github.com/prmr/JetUML
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see http://www.gnu.org/licenses.
 *******************************************************************************/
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
