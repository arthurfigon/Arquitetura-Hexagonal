package com.exemplo.hexagonal.architecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

/**
 * Congela as regras da arquitetura hexagonal em testes: se alguém
 * introduzir uma dependência indevida (ex.: domínio importando Spring,
 * ou infraestrutura sendo referenciada pelo domínio), o build quebra.
 */
@AnalyzeClasses(packages = "com.exemplo.hexagonal", importOptions = ImportOption.DoNotIncludeTests.class)
class HexagonalArchitectureTest {

    @ArchTest
    static final ArchRule dominio_nao_pode_depender_de_infraestrutura =
            noClasses().that().resideInAPackage("..domain..")
                    .should().dependOnClassesThat().resideInAPackage("..infrastructure..");

    @ArchTest
    static final ArchRule dominio_nao_pode_depender_de_frameworks =
            noClasses().that().resideInAPackage("..domain..")
                    .should().dependOnClassesThat()
                    .resideInAnyPackage("org.springframework..", "jakarta.persistence..");

    @ArchTest
    static final ArchRule aplicacao_nao_pode_depender_de_infraestrutura =
            noClasses().that().resideInAPackage("..application..")
                    .should().dependOnClassesThat().resideInAPackage("..infrastructure..");

    @ArchTest
    static final ArchRule adaptadores_devem_implementar_portas =
            classes().that().haveSimpleNameEndingWith("Adapter")
                    .or().haveSimpleNameEndingWith("Controller")
                    .should().dependOnClassesThat().resideInAPackage("..domain.port..")
                    .allowEmptyShould(true);
}
