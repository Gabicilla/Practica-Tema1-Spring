package es.studium;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PersistenciaLista {

    public static void guardarLista(ListaDeLaCompra lista) throws IOException {

        String nombreArchivo = lista.getNombreLista() + ".txt";
        Path ruta = Path.of(nombreArchivo);

        try (BufferedWriter escritor = Files.newBufferedWriter(
                ruta, StandardCharsets.UTF_8)) {

            escritor.write(lista.getNombreLista());
            escritor.newLine();

            for (ArticuloAComprar articulo : lista.getArticulos()) {
                escritor.write(articulo.getDescripcion());
                escritor.newLine();

                escritor.write(String.valueOf(articulo.getCantidad()));
                escritor.newLine();

                escritor.write(articulo.getUnidad());
                escritor.newLine();
            }
        }
    }

    public static ListaDeLaCompra cargarLista(String nombreLista) throws IOException {

        String nombreArchivo = nombreLista + ".txt";
        Path ruta = Path.of(nombreArchivo);

        List<String> lineas = Files.readAllLines(ruta, StandardCharsets.UTF_8);

        if (lineas.isEmpty()) {
            return new ListaDeLaCompra(nombreLista);
        }

        ListaDeLaCompra lista = new ListaDeLaCompra(lineas.get(0));

        for (int i = 1; i + 2 < lineas.size(); i += 3) {
            String descripcion = lineas.get(i);
            double cantidad = Double.parseDouble(lineas.get(i + 1));
            String unidad = lineas.get(i + 2);

            ArticuloAComprar articulo =
                    new ArticuloAComprar(descripcion, cantidad, unidad);

            lista.agregarProductoAComprar(articulo);
        }

        return lista;
    }
}
