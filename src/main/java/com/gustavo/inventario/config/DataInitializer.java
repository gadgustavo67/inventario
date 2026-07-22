package com.gustavo.inventario.config;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.gustavo.inventario.model.Categoria;
import com.gustavo.inventario.model.Producto;
import com.gustavo.inventario.model.Rol;
import com.gustavo.inventario.model.Usuario;
import com.gustavo.inventario.repository.CategoriaRepository;
import com.gustavo.inventario.repository.ProductoRepository;
import com.gustavo.inventario.repository.UsuarioRepository;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner seed(UsuarioRepository usuarioRepository,
                                  CategoriaRepository categoriaRepository,
                                  ProductoRepository productoRepository,
                                  PasswordEncoder passwordEncoder) {
        return args -> {
            if (!usuarioRepository.existsByUsername("gustavo")) {
                Usuario admin = new Usuario(
                        "gustavo",
                        passwordEncoder.encode("mangosson"),
                        "Gustavo (Super Usuario)",
                        Rol.ADMIN
                );
                usuarioRepository.save(admin);
            }

            if (categoriaRepository.count() == 0) {
                Categoria electronica = categoriaRepository.save(
                        new Categoria("Electronica", "Dispositivos y accesorios electronicos"));
                Categoria hogar = categoriaRepository.save(
                        new Categoria("Hogar", "Articulos para el hogar"));

                if (productoRepository.count() == 0) {
                    Producto p1 = new Producto();
                    p1.setNombre("Teclado mecanico");
                    p1.setDescripcion("Teclado mecanico retroiluminado");
                    p1.setPrecio(new BigDecimal("45.90"));
                    p1.setStock(30);
                    p1.setCategoria(electronica);
                    productoRepository.save(p1);

                    Producto p2 = new Producto();
                    p2.setNombre("Lampara LED");
                    p2.setDescripcion("Lampara de escritorio regulable");
                    p2.setPrecio(new BigDecimal("19.99"));
                    p2.setStock(50);
                    p2.setCategoria(hogar);
                    productoRepository.save(p2);
                }
            }
        };
    }
}
