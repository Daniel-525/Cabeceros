/*
 * Autor: Cristian Arias
 * Fecha y versión: 06/11/2025  |  Versión: 1.0
 * Descripción: Clase que implementa la interfaz ProductoServices.
 * Se encarga de proporcionar la lógica concreta para obtener una lista de productos.
 * En este caso, devuelve una lista estática (predefinida) de objetos Producto,
 * simulando el comportamiento de una consulta a una base de datos.
 */

// Define el paquete donde se encuentra esta clase.
// El paquete "services" agrupa las clases encargadas de manejar la lógica de negocio o servicios del sistema.
package services;

// Importa la clase Producto desde el paquete models.
// Esto permite crear y manipular objetos de tipo Producto dentro de esta clase.
import models.Producto;

// Importa la clase Arrays del paquete java.util.
// La clase Arrays proporciona métodos útiles para trabajar con arreglos,
// incluyendo el metodo asList(), que convierte un arreglo en una lista.
import java.util.Arrays;

// Importa la clase List del paquete java.util.
// List es una interfaz que define una colección ordenada de elementos,
// en este caso, una lista de objetos Producto.
import java.util.List;

// Declara la clase pública ProductosServicesImplement.
// Esta clase implementa la interfaz ProductoServices, por lo que debe definir todos los métodos declarados en ella.
public class ProductosServicesImplement implements ProductoServices {

    // Sobrescribe (override) el metodo listar() definido en la interfaz ProductoServices.
    // Este metodo devuelve una lista de productos, simulando datos que podrían provenir de una base de datos.
    @Override
    public List<Producto> listar() {

        // Retorna una lista inmutable de objetos Producto utilizando Arrays.asList().
        // Cada objeto Producto es creado con valores específicos para su id, nombre, tipo y precio.
        // Esto simula el contenido de una tabla de productos cargada desde una fuente de datos.
        return Arrays.asList(

                // Crea un producto con ID 1, nombre "laptop", tipo "computacion" y precio 523.21
                new Producto(1L, "laptop", "computacion", 523.21),

                // Crea un producto con ID 2, nombre "Mouse", tipo "computacion" y precio 15.25
                new Producto(2L, "Mouse", "computacion", 15.25),

                // Crea un producto con ID 3, nombre "Cocina", tipo "cocina" y precio 256.25
                new Producto(3L, "Cocina", "cocina", 256.25)
        );
    }
}
