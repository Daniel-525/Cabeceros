/*
 * Autor: Cristian Arias
 * Fecha y versión: 06/11/2025  |  Versión: 1.0
 * Descripción: Servlet que demuestra cómo obtener y mostrar información
 * relacionada con la solicitud HTTP recibida por el servidor.
 * Muestra datos como el metodo de petición, URI, URL, contexto, IP del cliente,
 * puerto del servidor y los encabezados (headers) enviados por el navegador.
 */

// Define el paquete donde se encuentra la clase del servlet.
// El paquete "servlet" agrupa los controladores que manejan las peticiones HTTP.
package servlet;

// Importa las clases necesarias para crear y manejar servlets.
// Estas clases permiten procesar solicitudes y generar respuestas HTTP.
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Importa las clases auxiliares necesarias para manejar excepciones,
// flujos de salida y enumeraciones de cabeceras.
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

// Anotación que indica la URL con la que se accede a este servlet.
// En este caso, el servlet responderá a la ruta "/cabeceros-request".
@WebServlet("/cabeceros-request")

// Declaración de la clase pública CabecerasHttpRequestServlet.
// Hereda de HttpServlet, lo que le permite responder a peticiones HTTP (GET, POST, etc.).
public class CabecerasHttpRequestServlet extends HttpServlet {

    // Sobrescribe el metodo doGet(), que se ejecuta automáticamente
    // cuando el cliente realiza una solicitud GET al servlet.
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Define el tipo de contenido de la respuesta como HTML y especifica la codificación UTF-8.
        // Esto garantiza que los caracteres especiales se muestren correctamente en el navegador.
        resp.setContentType("text/html;charset=UTF-8");

        // Obtiene el metodo HTTP utilizado en la solicitud (por ejemplo: GET, POST, PUT...).
        String metodoHttp = req.getMethod();

        // Obtiene la URI del recurso solicitado.
        // La URI representa la ruta específica dentro del contexto del servidor.
        String requestURI = req.getRequestURI().toString();

        // Obtiene la URL completa de la solicitud, incluyendo el protocolo, host y puerto.
        String requestURL = req.getRequestURL().toString();

        // Obtiene el contexto de la aplicación.
        // Este valor representa la raíz del proyecto dentro del servidor (por ejemplo: /cabeceros).
        String contextPath = req.getContextPath();

        // Obtiene la ruta específica del servlet dentro del contexto.
        String servletPath = req.getServletPath();

        // Obtiene la dirección IP del cliente que realizó la solicitud.
        String ip = req.getRemoteAddr();

        // Obtiene el número de puerto en el que se ejecuta el servidor.
        int port = req.getServerPort();

        // Abre un flujo de escritura (PrintWriter) dentro de un bloque try-with-resources.
        // Este flujo permite enviar contenido HTML como respuesta al cliente (navegador).
        try (PrintWriter out = resp.getWriter()) {

            // Genera la estructura de una página HTML para mostrar la información obtenida.
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Manejo de cabeceros 2025-2026</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Manejo de cabeceros</h1>");
            out.println("<ul>");

            // Muestra el metodo HTTP utilizado.
            out.println("<li>Obteniendo el método de petición: " + metodoHttp + "</li>");

            // Muestra la URI del recurso solicitado.
            out.println("<li>Obtniendo la URI: " + requestURI + "</li>");

            // Muestra la URL completa de la solicitud.
            out.println("<li>Obteniendo la URL: " + requestURL + "</li>");

            // Muestra el contexto actual de la aplicación.
            out.println("<li>Obteniendo el contexto: " + contextPath + "</li>");

            // Muestra el servlet que fue invocado dentro del contexto.
            out.println("<li>Obteniendo el servlet: " + servletPath + "</li>");

            // Muestra la dirección IP del cliente que realizó la petición.
            out.println("<li>Obteniendo la ip: " + ip + "</li>");

            // Muestra el número de puerto donde el servidor está atendiendo las solicitudes.
            out.println("<li>Obteniendo el port: " + port + "</li>");

            // Obtiene todos los nombres de los encabezados (headers) enviados por el cliente.
            Enumeration<String> headerNames = req.getHeaderNames();

            // Recorre todos los encabezados y muestra su nombre y valor.
            // Cada iteración representa un header HTTP (como User-Agent, Host, Accept, etc.).
            while (headerNames.hasMoreElements()) {
                String cabecera = headerNames.nextElement();
                out.println("<li>" + cabecera + " : " + req.getHeader(cabecera) + "</li>");
            }

            // Cierra la lista HTML y finaliza la estructura del documento.
            out.println("</ul>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
