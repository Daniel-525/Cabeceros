/*
 * Autor: Cristian Arias
 * Fecha y versión: 06/11/2025 | Versión: 1.0
 * Descripción: Servlet encargado de mostrar la lista de productos en
 * diferentes formatos (HTML, Excel o JSON).
 * Dependiendo de la extensión solicitada en la URL (.xls, .html o .json),
 * este servlet genera la respuesta adecuada al cliente, mostrando los datos
 * de los productos provenientes del servicio ProductosServicesImplement.
 */

// Declara el paquete en el que se aloja esta clase servlet.
package servlet;

// Importa la excepción ServletException requerida por los métodos del servlet.
import jakarta.servlet.ServletException;

// Importa la anotación WebServlet para mapear rutas a esta clase servlet.
import jakarta.servlet.annotation.WebServlet;

// Importa la clase base HttpServlet que permite definir controladores HTTP.
import jakarta.servlet.http.HttpServlet;

// Importa la interfaz HttpServletRequest que representa la petición del cliente.
import jakarta.servlet.http.HttpServletRequest;

// Importa la interfaz HttpServletResponse que representa la respuesta al cliente.
import jakarta.servlet.http.HttpServletResponse;

// Importa la clase Producto que representa el modelo de datos de un producto.
import models.Producto;

// Importa la interfaz ProductoServices que define las operaciones sobre productos.
import services.ProductoServices;

// Importa la implementación concreta ProductosServicesImplement que devuelve productos.
import services.ProductosServicesImplement;

// Importa la excepción IOException que puede lanzarse al trabajar E/S de la respuesta.
import java.io.IOException;

// Importa PrintWriter para escribir texto en el cuerpo de la respuesta HTTP.
import java.io.PrintWriter;

// Importa la interfaz List para manejar colecciones ordenadas de productos.
import java.util.List;

// Anotación que mapea múltiples rutas a este servlet: .xls, .html y .json.
// Cuando el cliente solicita cualquiera de estas rutas, este servlet procesará la petición.
@WebServlet({"/productos.xls", "/productos.html", "/productos.json"})

// Declara la clase pública ProductoXlsServlet que extiende HttpServlet.
// Al heredar de HttpServlet, puede sobrescribir doGet, doPost, etc.
public class ProductoXlsServlet extends HttpServlet {

    // Anotación @Override: indica que estamos sobrescribiendo el metodo doGet de la superclase.
    @Override
    // Definición del metodo doGet que procesa solicitudes HTTP GET.
    // Recibe el objeto req con la petición y resp para construir la respuesta.
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Crea una instancia del servicio de productos usando la implementación concreta.
        // Este servicio provee los datos (en este caso, una lista estática).
        ProductoServices service = new ProductosServicesImplement();

        // Llama al metodo listar() del servicio para obtener la lista de productos.
        // El resultado es una List<Producto> con los elementos a mostrar.
        List<Producto> productos = service.listar();

        // Establece el tipo de contenido por defecto de la respuesta a HTML con codificación UTF-8.
        // Esto asegura que el navegador renderice correctamente caracteres especiales.
        resp.setContentType("text/html;charset=UTF-8");

        // Obtiene la ruta del servlet invocada en la petición (por ejemplo "/productos.json").
        // Se usa para determinar el formato de salida solicitado por el cliente.
        String servletPath = req.getServletPath();

        // Evalúa si la ruta solicitada termina en ".xls", lo que indica que el usuario quiere un archivo Excel.
        boolean esXls = servletPath.endsWith(".xls");

        // Evalúa si la ruta solicitada termina en ".json", lo que indica que se quiere la respuesta en JSON.
        boolean esJson = servletPath.endsWith(".json");

        // Si la petición solicita JSON, entra en este bloque para construir una respuesta JSON manualmente.
        if (esJson) {

            // Cambia el tipo de contenido de la respuesta a JSON con codificación UTF-8.
            resp.setContentType("application/json;charset=UTF-8");

            // Abre un try-with-resources para obtener un PrintWriter y garantizar su cierre automático.
            try (PrintWriter out = resp.getWriter()) {

                // Imprime el corchete de apertura del arreglo JSON que contendrá todos los productos.
                out.print("[");

                // Recorre la lista de productos por índice para poder controlar la coma entre elementos.
                for (int i = 0; i < productos.size(); i++) {

                    // Obtiene el producto actual de la lista según el índice i.
                    Producto p = productos.get(i);

                    // Imprime la llave de apertura del objeto JSON para el producto actual.
                    out.print("{");

                    // Imprime el par "id": valor (numérico). No se usan comillas para números.
                    out.print("\"id\": " + p.getId() + ",");

                    // Imprime el par "nombre": "valor" con comillas porque es una cadena.
                    out.print("\"nombre\": \"" + p.getNombre() + "\",");

                    // Imprime el par "tipo": "valor" con comillas porque es una cadena.
                    out.print("\"tipo\": \"" + p.getTipo() + "\",");

                    // Imprime el par "precio": valor numérico (sin comillas).
                    out.print("\"precio\": " + p.getPrecio());

                    // Imprime la llave de cierre del objeto JSON del producto actual.
                    out.print("}");

                    // Si no es el último producto de la lista, imprime una coma para separar el siguiente objeto.
                    if (i < productos.size() - 1) out.print(",");
                }

                // Imprime el corchete de cierre del arreglo JSON.
                out.print("]");
            }

            // Retorna para detener la ejecución; no se debe continuar con la generación HTML/Excel.
            return;
        }

        // Si la petición solicita un archivo Excel (.xls), entra en este bloque para configurar la respuesta.
        if (esXls) {

            // Cambia el tipo de contenido a uno que los navegadores reconocen como Excel.
            resp.setContentType("application/vnd.ms-excel");

            // Añade un header "Content-Disposition" con "attachment" para forzar la descarga y su nombre.
            resp.setHeader("Content-Disposition", "attachment; filename=productos.xls");
        }

        // Abre un try-with-resources para escribir la salida (HTML o tabular para Excel).
        try (PrintWriter out = resp.getWriter()) {

            // Si NO es formato Excel, genera la cabecera y la estructura completa HTML.
            if (!esXls) {
                // Imprime la declaración DOCTYPE del documento HTML.
                out.print("<!DOCTYPE html>");

                // Abre la etiqueta html.
                out.println("<html>");

                // Abre la sección head del HTML.
                out.println("<head>");

                // Indica la codificación de caracteres del documento HTML.
                out.println("<meta charset=\"utf-8\">");

                // Define el título que aparecerá en la pestaña del navegador.
                out.println("<title>Listado de Productos</title>");

                // Cierra la sección head.
                out.println("</head>");

                // Abre la sección body del HTML donde se mostrará el contenido.
                out.println("<body>");

                // Imprime un encabezado H1 con el título de la página.
                out.println("<h1>Listado de productos</h1>");

                // Agrega un enlace para exportar la vista actual a un archivo Excel.
                out.println("<p><a href=\"" + req.getContextPath() + "/productos.xls" + "\">Exportar a Excel</a></p>");

                // Agrega un enlace para mostrar la misma información en formato JSON.
                out.println("<p><a href=\"" + req.getContextPath() + "/productos.json" + "\">Mostrar JSON</a></p>");
            }

            // Imprime la etiqueta de apertura de la tabla (este HTML también puede ser interpretado por Excel).
            out.println("<table>");

            // Imprime la fila de encabezados de la tabla.
            out.println("<tr>");

            // Imprime la cabecera de columna "ID".
            out.println("<th>ID</th>");

            // Imprime la cabecera de columna "Nombre".
            out.println("<th>Nombre</th>");

            // Imprime la cabecera de columna "Tipo".
            out.println("<th>Tipo</th>");

            // Imprime la cabecera de columna "Precio".
            out.println("<th>Precio</th>");

            // Cierra la fila de encabezados.
            out.println("</tr>");

            // Recorre cada producto de la lista y genera una fila (<tr>) por producto.
            productos.forEach(p -> {
                // Abre la fila de la tabla para el producto actual.
                out.println("<tr>");

                // Imprime la celda con el ID del producto.
                out.println("<td>" + p.getId() + "</td>");

                // Imprime la celda con el nombre del producto.
                out.println("<td>" + p.getNombre() + "</td>");

                // Imprime la celda con el tipo o categoría del producto.
                out.println("<td>" + p.getTipo() + "</td>");

                // Imprime la celda con el precio del producto.
                out.println("<td>" + p.getPrecio() + "</td>");

                // Cierra la fila de la tabla para el producto actual.
                out.println("</tr>");
            });

            // Cierra la tabla después de listar todos los productos.
            out.println("</table>");

            // Si NO es formato Excel, se deben cerrar las etiquetas del documento HTML.
            if (!esXls) {
                // Cierra la sección body del HTML.
                out.println("</body>");

                // Cierra la etiqueta html.
                out.println("</html>");
            }
        }
    }
}
