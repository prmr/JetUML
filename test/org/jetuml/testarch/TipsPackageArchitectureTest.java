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
