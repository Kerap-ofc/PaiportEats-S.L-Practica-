package PaiportaEats_S_L_;

import java.math.BigDecimal;
import jakarta.persistence.*;

@Entity
@Table
public class LineaPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private BigDecimal precioUnitario;

    @ManyToOne 
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    @ManyToOne 
    @JoinColumn(name = "plato_id", nullable = false)
    private Plato plato;

    public LineaPedido() {
    }

    public LineaPedido(int cantidad, BigDecimal precioUnitario) {
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public void setPedido(Pedido pedido){
    this.pedido = pedido;
    }

    public void setPlato(Plato plato){
        this.plato = plato;
    }

    public int getId() {
        return id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}