package com.gustavo.inventario.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.gustavo.inventario.model.Categoria;
import com.gustavo.inventario.repository.CategoriaRepository;

@Component
public class CategoriaConverter implements Converter<String, Categoria> {

    private final CategoriaRepository categoriaRepository;

    public CategoriaConverter(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public Categoria convert(String source) {
        if (!StringUtils.hasText(source)) {
            return null;
        }
        return categoriaRepository.findById(Long.valueOf(source)).orElse(null);
    }
}
