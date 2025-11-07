/*
 * Autor: Cristian Arias
 * Fecha y versión: 06/11/2025  |  Versión: 1.0
 * Descripción: Interfaz que define el contrato para las operaciones relacionadas
 * con la gestión de productos. Contiene el metodo necesario para listar los
 * productos almacenados en el sistema, permitiendo así obtener una colección
 * de objetos de tipo Producto desde una fuente de datos (como una base de datos o lista en memoria).
 */

// Define el paquete donde se encuentra esta interfaz.
// El paquete "services" contiene las clases e interfaces encargadas
// de manejar la lógica de negocio o servicios del sistema.
package services;

// Importa la clase Producto desde el paquete models.
// Esto permite que la interfaz use la clase Producto como tipo de dato
// en los métodos que se van a definir.
import models.Producto;

// Importa la clase List del paquete java.util.
// List es una estructura de datos que permite almacenar y manejar colecciones
// de elementos (en este caso, objetos de tipo Producto).
import java.util.List;

// Declara la interfaz pública llamada ProductoServices.
// Una interfaz define un conjunto de métodos abstractos que las clases que la implementen
// deberán obligatoriamente definir. Sirve como contrato para garantizar
// que todas las implementaciones tengan las mismas operaciones.
public interface ProductoServices {

    // Metodo abstracto que devuelve una lista de productos.
    // Su propósito es obtener y retornar todos los productos disponibles
    // desde la fuente de datos. Al ser una interfaz, este metodo no tiene cuerpo
    // y debe ser implementado en una clase concreta.
    List<Producto> listar();
}
