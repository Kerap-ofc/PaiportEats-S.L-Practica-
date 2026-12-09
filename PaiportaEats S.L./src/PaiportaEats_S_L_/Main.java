package PaiportaEats_S_L_;

import java.util.*;
import java.math.*;

import jakarta.persistence.*;
import net.bytebuddy.implementation.bytecode.Throw;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("PAIPORTEATS_PU")) {

            System.out.println("Entidades reconocidas: " + emf.getMetamodel().getEntities().size());

            System.out.println("************************************************");
            System.out.println("************ Welcome to PaiportEats ************");
            System.out.println("************************************************");
            System.out.println("************************************************");
            System.out.println(" TU APLICACIÓN DE GESTIÓN DE COMIDA A DOMICILIO");
            System.out.println("************************************************");
            int opcion;
            do {
                try {
                    opcion = mainMenu();
                    switch (opcion) {
                        case 1:
                            menuPlatos(emf);
                            break;
                        case 2:
                            menuClientes(emf);
                            break;
                        case 3:
                            menuPedidos(emf);
                            break;
                        case 4:
                            menuEstadisticas(emf);
                            break;
                        case 0:
                            System.out.println("¡HASTA PRONTO!");
                            break;
                        default:
                            System.out.println("Lo siento, no te he entendido, introduce una opción válida");
                            break;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Lo siento, no te he entendido, introduce una opción válida");
                    sc.nextLine();
                    opcion = -1;
                }
            } while (opcion != 0);
        }
    }

    public static int mainMenu() {
        System.out.println("    ************************");
        System.out.println("    **** MENU PRINCIPAL ****");
        System.out.println("    ************************");
        System.out.println("    1. Gestión de platos");
        System.out.println("    2. Gestión de clientes");
        System.out.println("    3. Gestión de pedidos");
        System.out.println("    4. Consultas y estadísticas");
        System.out.println("    0. Salir");
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    public static void menuPlatos(EntityManagerFactory emf) {
        char accion;
        do {
            System.out.println("\t************************");
            System.out.println("\t**** MENU DE PLATOS ****");
            System.out.println("\t************************");
            System.out.println("\ta. Mostrar ingredientes");
            System.out.println("\tb. Añadir nuevo ingrediente");
            System.out.println("\tc. Mostrar platos");
            System.out.println("\td. Registrar nuevo plato");
            System.out.println("\te. Modificar precio de plato");
            System.out.println("\tf. Cambiar disponibilidad de un plato");
            System.out.println("\tg. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch (accion) {
                case 'a':
                    try (EntityManager em = emf.createEntityManager()) {
                        List<Ingrediente> ingredientes = em
                                .createQuery("SELECT i FROM Ingrediente i", Ingrediente.class).getResultList();

                        System.out.println("Ingredientes encrotados: " + ingredientes.size());

                        if (ingredientes.isEmpty()) {
                            System.out.println("Todavia no hemos registrado ningun ingrediente");
                        }

                        for (Ingrediente ingrediente : ingredientes) {
                            String texto = ingrediente.getID() + " " + ingrediente.getNombre();

                            if (ingrediente.getesVegetariano()) {
                                texto += " (V)";

                            }
                            System.out.println(texto);

                        }
                        System.out.println("");
                    }
                    break;
                case 'b':
                    try (EntityManager em = emf.createEntityManager()) {
                        System.out.println("Dime el nombre del ingrediente");
                        String nom = sc.nextLine().trim();

                        boolean termina = true;
                        boolean respu = false;

                        while (termina) {
                            System.out.println("Dime el ingrediente es vegetariano: (S/N)");
                            String vege = sc.nextLine().trim().toUpperCase();

                            if (vege.equals("S")) {
                                respu = true;
                                termina = false;
                            } else if (vege.equals("N")) {
                                respu = false;
                                termina = false;
                            } else {
                                System.out.println("Has introducido algo erroneo");
                            }

                        }
                        Ingrediente meteingre = new Ingrediente(nom, respu);
                        EntityTransaction et = em.getTransaction();

                        try {
                            et.begin();
                            em.persist(meteingre);
                            et.commit();
                            System.out.println("Se ha añadido el ingrediente de forma correcta");
                        } catch (Exception e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println(
                                    "A ocurrido un error al añadir el ingrediente" + e.getCause() + e.getMessage());
                        }
                    }
                    break;
                case 'c':
                    try (EntityManager em = emf.createEntityManager()) {
                        List<Plato> platos = em.createQuery("SELECT p FROM Plato p", Plato.class).getResultList();

                        System.out.println("Platos encontados: " + platos.size());

                        for (Plato plat : platos) {
                            String platico = plat.getId() + " - " + plat.getNombre() + " - " + plat.getPrecio();

                            if (!plat.getDisponible()) {
                                platico += " - NO DISPONIBLE -";
                            }
                            System.out.println(platico);
                        }
                        System.out.println(" ");
                    }
                    break;
                case 'd':
                    try (EntityManager em = emf.createEntityManager()) {
                        System.out.println("Dime el nombre del plato: ");
                        String nom = sc.nextLine();

                        String desc = "";
                        Boolean sip = true;

                        while (sip) {
                            System.out.println("Quieres añadir una descripcion");
                            String sino = sc.nextLine().trim().toUpperCase();
                            if (sino.equals("S")) {
                                System.out.println("Dime la descripcion del plato");
                                desc = sc.nextLine();
                                sip = false;

                            } else if (sino.equals("N")) {
                                System.out.println("Vale no quieres poner una descripcion");
                                desc = null;
                                sip = false;
                            } else {
                                System.out.println("Has puesto algo fuera de lugar");
                            }
                        }

                        System.out.println("Dime el precio ");
                        BigDecimal precio = sc.nextBigDecimal();
                        sc.nextLine();

                        boolean termina = true;
                        boolean respu = false;

                        while (termina) {
                            System.out.println("Dime el plato esta disponible: (S/N)");
                            String dispo = sc.nextLine().trim().toUpperCase();

                            if (dispo.equals("S")) {
                                respu = true;
                                termina = false;
                            } else if (dispo.equals("N")) {
                                respu = false;
                                termina = false;
                            } else {
                                System.out.println("Has introducido algo erroneo");
                            }
                        }

                        Plato pla = new Plato(nom, desc, precio, respu);

                        List<Ingrediente> inger = em
                                .createQuery("SELECT i FROM Ingrediente i ORDER BY i.id", Ingrediente.class)
                                .getResultList();

                        if (inger.isEmpty()) {
                            System.out.println("Deberias primero registrar un igrediente no?");
                            break;
                        }

                        for (Ingrediente ingres : inger) {
                            System.out.println(ingres.getID() + " - " + ingres.getNombre());
                        }

                        System.out.println("Escribe el Id de los ingredientes ");
                        String[] idtexto = sc.nextLine().split(",", -1);

                        EntityTransaction et = em.getTransaction();

                        try {
                            et.begin();

                            for (String texto : idtexto) {
                                int id = Integer.parseInt(texto.trim());

                                Ingrediente ingred = em.find(Ingrediente.class, id);

                                if (ingred == null) {
                                    throw new IllegalArgumentException("No existe el ingrediento con el id: " + id);
                                }
                                pla.agregarIngrediente(ingred);
                            }

                            em.persist(pla);
                            et.commit();
                            System.out.println("Se ha añadido el Plato de forma correcta");
                        } catch (Exception e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println(
                                    "A ocurrido un error al añadir el plato" + e.getCause() + e.getMessage());
                        }
                    }
                    break;
                case 'e':

                    System.out.println("Dame el Id del plato que quieras cambiar: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Dame el nuevo precio que le quieres poner al plato: (8,90)");
                    BigDecimal prec = sc.nextBigDecimal();
                    sc.nextLine();

                    try (EntityManager em = emf.createEntityManager()) {
                        EntityTransaction et = em.getTransaction();

                        try {
                            et.begin();
                            Plato plat = em.find(Plato.class, id);
                            if (plat == null) {
                                throw new IllegalArgumentException("No se ha encontrado el id: " + id);
                            }

                            plat.setPrecio(prec);
                            et.commit();

                            System.out.println("Precio actualizado para el plato: " + id + " ahora vale " + prec);
                        } catch (RuntimeException e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println("Error al cambiar el plato: " + e.getMessage());
                        }

                    } catch (Exception e) {
                        System.out.println(e.getMessage() + e.getCause());
                    }

                    break;
                case 'f':
                    System.out.println("Dame el Id del plato que quieras cambiar: ");
                    int id_plat = sc.nextInt();
                    sc.nextLine();

                    try (EntityManager em = emf.createEntityManager()) {
                        EntityTransaction et = em.getTransaction();

                        try {
                            et.begin();
                            Plato plat = em.find(Plato.class, id_plat);

                            if (plat == null) {
                                throw new IllegalArgumentException("No se ha encontrado el id: " + id_plat);
                            }

                            boolean dipo = plat.getDisponible();

                            if (dipo) {
                                Boolean sip = true;
                                while (sip) {
                                    System.out.println("¿Quieres desactivar el plato? (S/N)");
                                    String mama = sc.nextLine().trim().toUpperCase();

                                    if (mama.equals("S")) {
                                        plat.setDisponible(false);
                                        sip = false;
                                    } else if (mama.equals("N")) {
                                        System.out.println("Vale no camiamos nada");
                                        sip = false;
                                    } else {
                                        System.out.println("Has dado una respuesta incorrecta");
                                    }

                                }
                            } else {
                                Boolean sip = true;
                                while (sip) {
                                    System.out.println("¿Quieres activar el plato? (S/N)");
                                    String mama = sc.nextLine().trim().toUpperCase();

                                    if (mama.equals("S")) {
                                        plat.setDisponible(true);
                                        sip = false;
                                    } else if (mama.equals("N")) {
                                        System.out.println("Vale no camiamos nada");
                                        sip = false;
                                    } else {
                                        System.out.println("Has dado una respuesta incorrecta");
                                    }

                                }
                            }
                            et.commit();
                            if (plat.getDisponible() != dipo) {
                                System.out.println("Se ha cambiado la disponibilidad del plato.");
                            }
                        } catch (Exception e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println("Error al cambiar el plato: " + e.getMessage());
                        }
                    } catch (Exception e) {
                        System.out.println(e.getCause() + e.getMessage());
                    }
                    break;
                case 'g':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        } while (accion != 'g');
    }

    public static void menuClientes(EntityManagerFactory emf) {
        char accion;
        do {
            System.out.println("\t**************************");
            System.out.println("\t**** MENU DE CLIENTES ****");
            System.out.println("\t**************************");
            System.out.println("\ta. Registrar un cliente");
            System.out.println("\tb. Listar todos los clientes");
            System.out.println("\tc. Eliminar cliente");
            System.out.println("\td. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);

            switch (accion) {
                case 'a':
                    try (EntityManager em = emf.createEntityManager()) {
                        boolean todos = true;
                        String nom = "";
                        String email = "";
                        String telefono = "";
                        String direccion = "";

                        while (todos) {

                            System.out.println("Dime tu nombre: ");
                            nom = sc.nextLine().trim();

                            System.out.print("Email: ");
                            email = sc.nextLine().trim();

                            System.out.print("Teléfono: ");
                            telefono = sc.nextLine().trim();

                            System.out.print("Dirección: ");
                            direccion = sc.nextLine().trim();

                            if (nom.isEmpty() || email.isEmpty() || telefono.isEmpty() || direccion.isEmpty()) {
                                System.out.println("Debes rellenar los cuatro campos");
                            } else {
                                todos = false;
                            }
                        }

                        Cliente cliente = new Cliente(nom, email, telefono, direccion);
                        EntityTransaction et = em.getTransaction();
                        try {

                            et.begin();
                            em.persist(cliente);
                            et.commit();
                            System.out.println("El cliente se ha añadido con exito");
                        } catch (Exception e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println("Erro al añadir un usuario" + e.getCause());
                        }

                    } catch (Exception e) {
                        System.out.println(e.getMessage() + e.getCause());
                    }

                    break;
                case 'b':
                    try (EntityManager em = emf.createEntityManager()) {
                        List<Cliente> clie = em
                                .createQuery("SELECT c FROM Cliente c ORDER BY c.id", Cliente.class).getResultList();

                        if (clie.isEmpty()) {
                            System.out.println("No se ha encontrado ningun cliente añadelo");
                        }

                        for (Cliente clien : clie) {
                            System.out.println(clien.getId() + " - " + clien.getNombre() + " - " + clien.getTelefono());
                        }
                        System.out.println(" ");
                    } catch (Exception e) {
                        System.out.println(e.getMessage() + e.getCause());
                    }

                    break;
                case 'c':
                    System.out.println("Dime el id del cliente que quieres borrar");
                    try (EntityManager em = emf.createEntityManager()) {
                        int id_cliente = Integer.parseInt(sc.nextLine().trim());
                        EntityTransaction et = em.getTransaction();

                        try {

                            et.begin();

                            Cliente clien = em.find(Cliente.class, id_cliente);
                            if (clien == null) {
                                throw new IllegalArgumentException("No existe el cliente con el id: " + id_cliente);
                            }

                            em.remove(clien);
                            et.commit();
                            System.out.println("Cliente eliminado con exito");
                        } catch (Exception e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println("Error al borrar el usuario con el id: " + id_cliente);
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage() + e.getCause());
                    }
                    break;
                case 'd':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        } while (accion != 'd');
    }

    public static void menuPedidos(EntityManagerFactory emf) {
        char accion;
        do {
            System.out.println("\t*************************");
            System.out.println("\t**** MENU DE PEDIDOS ****");
            System.out.println("\t*************************");
            System.out.println("\ta. Crear un pedido para un cliente");
            System.out.println("\tb. Listar pedidos");
            System.out.println("\tc. Marcar pedido como entregado");
            System.out.println("\td. Ver el contenido de un pedido");
            System.out.println("\te. Cancelar un pedido");
            System.out.println("\tf. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch (accion) {
                case 'a':
                    System.out.println("Dame el email del usuario que ha pedido");
                    String email = sc.nextLine().trim();

                    try (EntityManager em = emf.createEntityManager()) {
                        Cliente cliente = em
                                .createQuery("SELECT c FROM Cliente c where c.email = :email", Cliente.class)
                                .setParameter("email", email).getSingleResultOrNull();

                        if (cliente == null) {
                            System.out.println("No exite el usuario con este email");
                            break;
                        }

                        System.out.println("Pedido para " + cliente.getNombre());

                        List<Plato> platos_dispo = em
                                .createQuery("SELECT p FROM Plato p WHERE p.disponible = true ORDER BY p.id",
                                        Plato.class)
                                .getResultList();

                        if (platos_dispo.isEmpty()) {
                            System.out.println("No hay ningun plato disponible");
                            break;
                        }

                        for (Plato plat : platos_dispo) {
                            String text = plat.getId() + " - " + plat.getNombre() + " - " + plat.getPrecio() + " - ";

                            if (plat.esVegetariano()) {
                                text += "(V)";
                            }
                            System.out.println(text);
                        }

                        System.out.println("Introduce los platos en formato id-cantidad,: (7-1,3-2)");
                        String[] pedi_plat = sc.nextLine().split(",", -1);

                        System.out.println("Dame la direccion de entrega (Enter para usar la del cliente) ");
                        String direccionentre = sc.nextLine().trim();
                        if (direccionentre.isEmpty()) {
                            direccionentre = cliente.getDireccion();
                        }

                        Pedido pedido = new Pedido("Pendiente", direccionentre);
                        EntityTransaction et = em.getTransaction();
                        try {
                            et.begin();

                            cliente.agregarPedido(pedido);

                            for (String seleccion : pedi_plat) {
                                String[] partes = seleccion.trim().split("-", -1);

                                if (partes.length != 2) {
                                    throw new IllegalArgumentException("Usa el formato id-cantidad en cada plato");
                                }

                                int id_plato = Integer.parseInt(partes[0].trim());
                                int canti = Integer.parseInt(partes[1].trim());

                                if (id_plato <= 0 || canti <= 0) {
                                    throw new IllegalArgumentException("El id y la cantidad tienen que ser mayor de 0");
                                }
                                System.out.println("Plato: " + id_plato + ", unidades: " + canti);

                                Plato plato = em.find(Plato.class, id_plato);
                                if (plato == null || !plato.getDisponible()) {
                                    throw new IllegalArgumentException("Este plato o no existe o no esta disponible");
                                }
                                LineaPedido linea = new LineaPedido(canti, plato.getPrecio());
                                pedido.agregarLinea(linea);
                                plato.agregarLinea(linea);
                            }
                            em.persist(pedido);
                            et.commit();
                            System.out.println(
                                    "Se ha creado el pedido " + pedido.getId() + " se ha realizado correctamente");
                        } catch (Exception e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println("Ha habido un error realizando el pedido");
                        }

                    } catch (Exception e) {
                        System.out.println(e.getMessage() + e.getCause());
                    }

                    break;
                case 'b':
                    try (EntityManager em = emf.createEntityManager()) {
                        List<Object[]> pedidos = em
                                .createQuery("SELECT p.id, p.estado, p.cliente.nombre FROM Pedido p ORDER BY p.id",
                                        Object[].class)
                                .getResultList();

                        if (pedidos.isEmpty()) {
                            System.out.println("Ahora mismo no hay ningun pedido");
                        }

                        for (Object[] pedi : pedidos) {
                            System.out.println(pedi[0] + " - " + pedi[1] + " - " + pedi[2]);
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage() + e.getCause());
                    }
                    break;
                case 'c':

                    try (EntityManager em = emf.createEntityManager()) {

                        EntityTransaction et = em.getTransaction();
                        List<Pedido> no_entre = em.createQuery(
                                "SELECT p FROM Pedido p WHERE p.estado <> :estado ORDER BY p.id",
                                Pedido.class).setParameter("estado", "Entregado").getResultList();

                        if (no_entre.isEmpty()) {
                            System.out.println("Ahora mismo todos los pedidos estan entregados");
                            break;
                        }
                        for (Pedido ped : no_entre) {
                            System.out.println(ped.getId() + " - " + ped.getEstado());
                        }
                        try {
                            System.out.println("Dime que pedido quieres entregar: ");
                            int id_pedi = Integer.parseInt(sc.nextLine().trim());
                            et.begin();
                            Pedido pedido = em.find(Pedido.class, id_pedi);
                            if (pedido == null) {
                                throw new IllegalArgumentException("No se ha encontrado el id: " + id_pedi);
                            }
                            if ("Entregado".equals(pedido.getEstado())) {
                                throw new IllegalArgumentException("Este pedido ya esta entregado");
                            }
                            pedido.setEstado("Entregado");
                            et.commit();
                        } catch (Exception e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println("Error cambiando el estado del pedido");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage() + " " + e.getCause());
                    }
                    break;
                case 'd':
                    try (EntityManager em = emf.createEntityManager()) {
                        List<Object[]> pedidos = em.createQuery(
                                "SELECT p.id, p.cliente.nombre, p.fecha FROM Pedido p ORDER BY p.id",
                                Object[].class).getResultList();

                        if (pedidos.isEmpty()) {
                            System.out.println("No hay ningun pedido");
                            break;
                        }
                        for (Object[] pde : pedidos) {
                            System.out.println(pde[0] + " - " + pde[1] + " - " + pde[2]);
                        }
                        System.out.println("Dime el id del pedido que quieras ver los platos: ");
                        int id_ped = Integer.parseInt(sc.nextLine().trim());

                        Pedido pedi = em.find(Pedido.class, id_ped);
                        if (pedi == null) {
                            System.out.println("No existe el pedido con id: " + id_ped);
                            break;
                        }

                        List<Object[]> lineas = em.createQuery(
                                "SELECT l.plato.nombre, l.cantidad, l.precioUnitario "
                                        + "FROM LineaPedido l WHERE l.pedido.id = :pedido_id ORDER BY l.id",
                                Object[].class)
                                .setParameter("pedido_id", id_ped)
                                .getResultList();

                        for (Object[] lin : lineas) {
                            System.out.println(lin[0] + " - " + lin[1] + " - " + lin[2] + "€/ud");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage() + e.getCause());
                    }
                    break;
                case 'e':

                    try (EntityManager em = emf.createEntityManager()) {

                        EntityTransaction et = em.getTransaction();
                        List<Pedido> no_entre = em.createQuery(
                                "SELECT p FROM Pedido p WHERE p.estado <> :estado ORDER BY p.id",
                                Pedido.class).setParameter("estado", "Entregado").getResultList();

                        if (no_entre.isEmpty()) {
                            System.out.println("No hay pedidos pendientes de entrega");
                            break;
                        }
                        for (Pedido ped : no_entre) {
                            System.out.println(ped.getId() + " - " + ped.getEstado());
                        }
                        try {
                            System.out.println("Dime que pedido quieres eliminar: ");
                            int id_pedi = Integer.parseInt(sc.nextLine().trim());
                            et.begin();
                            Pedido pedido = em.find(Pedido.class, id_pedi);
                            if (pedido == null) {
                                throw new IllegalArgumentException("No se ha encontrado el id: " + id_pedi);
                            }
                            if ("Entregado".equals(pedido.getEstado())) {
                                throw new IllegalArgumentException(
                                        "Ese pedido ya está entregado y no se puede cancelar.");
                            }
                            em.remove(pedido);
                            et.commit();
                            System.out.println("Pedido " + id_pedi + " cancelado.");
                        } catch (Exception e) {
                            if (et.isActive()) {
                                et.rollback();
                            }
                            System.out.println("System.out.println(\"Error al cancelar el pedido: " + e.getMessage());
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage() + " " + e.getCause());
                    }
                    break;
                case 'f':

                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        } while (accion != 'f');
    }

    public static void menuEstadisticas(EntityManagerFactory emf) {
        char accion;
        do {
            System.out.println("\t******************************");
            System.out.println("\t**** MENU DE ESTADISTICAS ****");
            System.out.println("\t******************************");
            System.out.println("\ta. Consultar pedidos realizados por un cliente");
            System.out.println("\tb. Mostrar el plato más vendido");
            System.out.println("\tc. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch (accion) {
                case 'a':
                    try (EntityManager em = emf.createEntityManager()) {
                        List<Object[]> listica = em
                                .createQuery("SELECT c.id, c.nombre FROM Cliente c ORDER BY c.id", Object[].class)
                                .getResultList();

                        if (listica.isEmpty()) {
                            System.out.println("No hay clientes registrados");
                            break;
                        }
                        for (Object[] fila : listica) {
                            System.out.println(fila[0] + " - " + fila[1]);
                        }
                        System.out.println("Dime el id del cliente que quieres consultar: ");
                        int iscliente = Integer.parseInt(sc.nextLine().trim());

                        Cliente cli = em.find(Cliente.class, iscliente);
                        if (cli == null) {
                            System.out.println("No existe un cliente con el ID " + iscliente);
                            break;
                        }

                        List<Object[]> pedidos = em.createQuery(
                                "SELECT p.id, p.fecha FROM Pedido p " +
                                        "WHERE p.cliente.id = :idCliente ORDER BY p.id",
                                Object[].class).setParameter("idCliente", iscliente)
                                .getResultList();

                        if (pedidos.isEmpty()) {
                            System.out.println(cli.getNombre() + " Todavia no ha hecho pedidos");
                            break;
                        }

                        System.out.println("Pedidos de " + cli.getNombre() + " : ");
                        for (Object[] fila : pedidos) {
                            System.out.println(fila[0] + " - " + fila[1]);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Introduce un ID numérico.");
                    } catch (PersistenceException e) {
                        System.out.println("Error al consultar los pedidos: " + e.getMessage());
                    }
                    break;
                case 'b':
                    try (EntityManager em = emf.createEntityManager()) {
                        List<Object[]> ventas = em.createQuery("SELECT p, sum(l.cantidad)" +
                                " FROM LineaPedido l JOIN l.plato p " +
                                "GROUP BY p " +
                                "ORDER BY SUM(l.cantidad) DESC, p.id ASC",
                                Object[].class).getResultList();

                        if (ventas.isEmpty()) {
                            System.out.println("Todavia no se ha vendida ningun plato. ");
                            break;
                        }
                        long maximo = (long) ventas.get(0)[1];

                        for (Object[] fila : ventas) {
                            Plato plato = (Plato) fila[0];
                            long unidades = (long) fila[1];

                            if (unidades < maximo) {
                                break;
                            }
                            String nombre = plato.getNombre();
                            if (plato.esVegetariano()) {
                                nombre += " (V)";
                            }
                            System.out.println(nombre + " - "+ unidades+ " unidades vendidas");
                        }
                    } catch (Exception e) {
                        System.out.println(e.getMessage() + e.getCause());
                    }
                    break;
                case 'c':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        } while (accion != 'c');
    }
}
