package com.gabriel.almacen_api;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity // Le dice a JPA que esta clase será una tabla
@Table(name = "materiales") // Nombra la tabla en plural
public class Material {

    @Id // Llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Autoincrementable
    private Long id;

    // @NotBlank asegura que el texto no sea nulo ni esté lleno de puros espacios en blanco
    @NotBlank(message = "El nombre del material es obligatorio")
    private String nombre;

    private String descripcion;

    // @NotNull asegura que envíen el dato, y @Positive que sea mayor a cero
    @NotNull(message = "Debes ingresar un precio")
    @Positive(message = "El precio debe ser un número positivo")
    private Double precio; // Usamos Double porque los precios tienen decimales

    // @Min(0) asegura que el stock no sea un número negativo (pero permite que sea 0 si se agotó)
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser menor a cero")
    private Integer stock;

    // 1. CONSTRUCTOR VACÍO (Obligatorio para Spring Boot y JPA)
    public Material() {
    }

    // 2. CONSTRUCTOR CON PARÁMETROS (Sin el ID, porque se genera solo)
    public Material(String nombre, String descripcion, Double precio, Integer stock) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }

    // 3. GETTERS
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public Double getPrecio() { return precio; }
    public Integer getStock() { return stock; }

    // 4. SETTERS
    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public void setStock(Integer stock) { this.stock = stock; }
}