package PaiportaEats_S_L_;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table
public  class Plato {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "Descripción", nullable = true)
    private String descripcion;
    @Column(name = "precio", nullable = false)
    private BigDecimal precio;
    @Column(name = "Disponible", nullable = false)
    private Boolean disponible;

    @OneToMany(mappedBy = "plato")
    private List<LineaPedido> lineas = new ArrayList<>();

    @ManyToMany 
    @JoinTable (
        name = "plato_ingrediente",
        joinColumns = @JoinColumn(name = "plato_id"),
        inverseJoinColumns = @JoinColumn (name = "ingrediente_id")
    )
    private List<Ingrediente> ingredientes = new ArrayList<>();

    public void agregarLinea(LineaPedido linea){
        lineas.add(linea);
        linea.setPlato(this);
    }
    public void agregarIngrediente(Ingrediente ingrediente) {
    if (ingredientes.contains(ingrediente)) {
        return;
    }

    ingredientes.add(ingrediente);
    ingrediente.getPlatos().add(this);
}



    public Plato(){

    }
    public Plato(String nombre, String descripcion, BigDecimal precio, Boolean disponible){
        this.nombre = nombre;
        this.descripcion=descripcion;
        this.precio=precio;
        this.disponible=disponible;
    }
    public int getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public BigDecimal getPrecio(){
        return precio;
    }
    public Boolean getDisponible(){
        return disponible;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setDescripcion(String descripcion){
        this.descripcion=descripcion;
    }
    public void setPrecio(BigDecimal precio){
        this.precio=precio;
    }
    public void setDisponible(boolean disponible){
        this.disponible=disponible;
    }
    public boolean esVegetariano(){
        if(ingredientes.isEmpty()){
            return false;
        }
        for(Ingrediente ingre: ingredientes){
            if (!ingre.getesVegetariano()) {
                return false;
            }
        }
    return true;
}
}