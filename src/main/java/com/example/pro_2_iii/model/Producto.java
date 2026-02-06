package com.example.pro_2_iii.model;
import jakarta.persistence.*; // Importante: JPA usa jakarta.persistence

@Entity // <--- ESTO ES NUEVO: Convierte la clase en Tabla
@Table(name = "productos") // Opcional: Nombre de la tabla en BD

public class Producto {
    @Id // <--- Indica que este es el ID único (Llave primaria)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <--- Auto-incrementable (1, 2, 3...)
    private Long id;

    private String nombre;
    private Double precio;

    @ManyToOne
    @JoinColumn(name = "categoria_id") // Clave foránea en la tabla productos
    private Categoria categoria;

    // Constructores, Getters y Setters (Igual que antes)
    public Producto() {}

    public Producto(String nombre, Double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}
