package com.ejercicio.practico1.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final CategoriaConverter categoriaConverter;

    public WebConfig(CategoriaConverter categoriaConverter) {
        this.categoriaConverter = categoriaConverter;
    }

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(categoriaConverter);
    }
}
