package PaiportaEats_S_L_;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private LocalDate fecha = LocalDate.now();

    @Column(nullable = false)
    private String estado;

    @Column(nullable = false)
    private String direccionEntrega;

    @ManyToOne 
    @JoinColumn(name = "cliente_id", nullable = false )
    private Cliente cliente;

     @OneToMany(mappedBy = "pedido", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<LineaPedido> lineas = new ArrayList<>();

    public Pedido() {
    }

    public Pedido(String estado, String direccionEntrega) {
        this.estado = estado;
        this.direccionEntrega = direccionEntrega;
    }
    public void agregarLinea(LineaPedido linea){
        lineas.add(linea);
        linea.setPedido(this);
    }


    public int getId() {
        return id;
    }

    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }
}