package com.neusoft.assignmentpro;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.util.Collections;

/**
 * MyBatis-Plus Code Generator
 * Example of the new fluent API style
 */
public class CodeGenerator {

    public static void main(String[] args) {
        // Database connection configuration
        String url = "jdbc:mysql://localhost:3306/test_db?useSSL=false&serverTimezone=Asia/Shanghai";
        String username = "root";
        String password = "hakro123";

        // Project root path
        String projectPath = System.getProperty("user.dir");

        FastAutoGenerator.create(url, username, password)
                // 1. Global configuration
                .globalConfig(builder -> {
                    builder.author("Sabir") // Set author
                            .outputDir(projectPath + "/src/main/java") // Specify output directory (Java code)
                            .commentDate("yyyy-MM-dd") // Comment date format
                            .disableOpenDir(); // Disable automatically opening the output directory
                })
                // 2. Package configuration
                .packageConfig(builder -> {
                    builder.parent("com.neusoft.assignmentpro") // Set parent package name
                            .entity("entity") // Entity package name
                            .service("service") // Service interface package name
                            .serviceImpl("service.impl") // Service implementation package name
                            .mapper("mapper") // Mapper interface package name
                            .controller("controller") // Controller package name
                            .pathInfo(Collections.singletonMap(OutputFile.xml, projectPath + "/src/main/resources/mapper")); // Set mapper.xml file path
                })
                // 3. Strategy configuration
                .strategyConfig(builder -> {
                    builder.addInclude("userinfoa", "classinfo") // Specify tables to generate, multiple allowed
                            //.addTablePrefix("t_", "sys_") // Set table prefixes to filter out when generating entities
                            // 3.1 Entity strategy configuration
                            .entityBuilder()
                            .naming(NamingStrategy.underline_to_camel) // Map table columns to entity fields with underscore-to-camelCase
                            .columnNaming(NamingStrategy.underline_to_camel)
                            // .enableLombok() // Enable Lombok model
                            .logicDeleteColumnName("deleted") // Logical delete field name (set based on your DB schema)
                            .enableTableFieldAnnotation() // Enable field annotations
                            // 3.2 Controller strategy configuration
                            .controllerBuilder()
                            .enableRestStyle() // Generate controllers with @RestController annotation
                            // 3.3 Service strategy configuration
                            .serviceBuilder()
                            .formatServiceFileName("%sService") // Customize service interface naming, remove default "I" prefix
                            // 3.4 Mapper strategy configuration
                            .mapperBuilder()
                            .enableBaseResultMap() // Generate a basic resultMap
                            .enableBaseColumnList(); // Generate a basic SQL column list fragment
                })
                // 4. Template engine configuration (default is Velocity, here we use Freemarker)
                .templateEngine(new FreemarkerTemplateEngine())
                // Execute code generation
                .execute();
    }
}
