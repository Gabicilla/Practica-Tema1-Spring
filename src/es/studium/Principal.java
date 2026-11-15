package es.studium;

public class Principal {

    public static void main(String[] args) {

        ListaDeLaCompra mercadona = new ListaDeLaCompra("Mercadona");

        mercadona.agregarProductoAComprar(
                new ArticuloAComprar("Paquete de arroz", 2, "Kg"));
        mercadona.agregarProductoAComprar(
                new ArticuloAComprar("Leche", 3, "L"));
        mercadona.agregarProductoAComprar(
                new ArticuloAComprar("Pan", 2, "U"));

        ListaDeLaCompra carrefour = new ListaDeLaCompra("Carrefour");

        carrefour.agregarProductoAComprar(
                new ArticuloAComprar("Macarrones", 1, "Kg"));
        carrefour.agregarProductoAComprar(
                new ArticuloAComprar("Manzanas", 6, "U"));

        try {
            PersistenciaLista.guardarLista(mercadona);
            PersistenciaLista.guardarLista(carrefour);

            mercadona = PersistenciaLista.cargarLista("Mercadona");
            carrefour = PersistenciaLista.cargarLista("Carrefour");

            System.out.println("===== LISTA DE MERCADONA =====");
            mostrarLista(mercadona);

            mercadona.eliminarArticulo("Leche");

            System.out.println("\n===== MERCADONA DESPUÉS DE ELIMINAR =====");
            mostrarLista(mercadona);

            PersistenciaLista.guardarLista(mercadona);

            System.out.println("\n===== LISTA DE CARREFOUR =====");
            mostrarLista(carrefour);

        } catch (Exception e) {
            System.out.println("Error al trabajar con los archivos: " + e.getMessage());
        }
    }

    public static void mostrarLista(ListaDeLaCompra lista) {
        System.out.println("Tienda: " + lista.getNombreLista());

        for (ArticuloAComprar articulo : lista.getArticulos()) {
            System.out.println("- " + articulo);
        }
    }
}
