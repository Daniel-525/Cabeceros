/*
 * Autor: Cristian Arias
 * Fecha y versión: 06/11/2025  |  Versión: 1.0
 * Descripción: Clase que representa el modelo de datos "Producto".
 * Contiene los atributos, constructores y métodos necesarios para manejar
 * la información de los productos dentro del sistema, tales como su ID, nombre, tipo y precio.
 */

// Define el paquete donde se encuentra la clase Producto.
// "models" agrupa las clases que representan entidades o estructuras de datos del sistema.
package models;

// Declara la clase pública Producto, que servirá como plantilla para crear objetos tipo producto.
public class Producto {

    // Atributo privado que almacena el identificador único del producto.
    // Se usa tipo Long para admitir valores grandes y evitar limitaciones de tipo int.
    private Long id;

    // Atributo privado que guarda el nombre del producto.
    // Este campo permite identificar o describir el producto (por ejemplo: "Helado de chocolate").
    private String nombre;

    // Atributo privado que define el tipo o categoría del producto.
    // Ejemplo: "Bebida", "Comida", "Postre", etc.
    private String tipo;

    // Atributo privado que almacena el precio del producto.
    // Se utiliza el tipo double para permitir valores decimales (por ejemplo: 2.50).
    private double precio;

    // Constructor vacío: permite crear un objeto Producto sin inicializar sus atributos.
    // Es útil cuando los valores se asignan posteriormente (por ejemplo, desde la base de datos).
    public Producto() {
    }

    // Constructor con parámetros: inicializa todos los atributos del producto al momento de crearlo.
    // Recibe los valores de ID, nombre, tipo y precio para establecerlos en el nuevo objeto.
    public Producto(Long id, String nombre, String tipo, double precio) {
        // Asigna el valor recibido al atributo 'id' de la clase.
        this.id = id;
        // Asigna el nombre recibido al atributo 'nombre'.
        this.nombre = nombre;
        // Asigna el tipo recibido al atributo 'tipo'.
        this.tipo = tipo;
        // Asigna el precio recibido al atributo 'precio'.
        this.precio = precio;
    }

    // Metodo getter del atributo 'id'
    // Permite obtener el valor actual del identificador del producto.
    public Long getId() {
        return id;
    }

    // Metodo setter del atributo 'id'.
    // Permite modificar o establecer el valor del identificador del producto.
    public void setId(Long id) {
        this.id = id;
    }

    // Metodo getter del atributo 'nombre'.
    // Devuelve el nombre actual del producto.
    public String getNombre() {
        return nombre;
    }

    // Metodo setter del atributo 'nombre'.
    // Permite cambiar o asignar un nuevo nombre al producto.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Metodo getter del atributo 'tipo'.
    // Devuelve el tipo o categoría del producto.
    public String getTipo() {
        return tipo;
    }

    // Metodo setter del atributo 'tipo'.
    // Permite modificar o establecer la categoría del producto.
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Metodo getter del atributo 'precio'.
    // Devuelve el valor actual del precio del producto.
    public double getPrecio() {
        return precio;
    }

    // Metodo setter del atributo 'precio'.
    // Permite actualizar o cambiar el valor del precio del producto.
    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
