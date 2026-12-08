package PaiportaEats_S_L_;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table
public class Ingrediente {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "Nombre", unique = true, nullable = false)
    private String nombre;
    @Column(name = "EsVegetariano",nullable = false)
    private Boolean esVegetariano;

    public Ingrediente(){

    }
    public Ingrediente(String nombre, Boolean esVegetariano){
        this.nombre=nombre;
        this.esVegetariano=esVegetariano;
    }
    public String getNombre(){
        return nombre;
    }
    public Boolean getesVegetariano(){
        return esVegetariano;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setesVegetariano(Boolean esVegetariano){
        this.esVegetariano=esVegetariano;
    }
}
