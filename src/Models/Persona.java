package Models;

//Una clase Record es una clase inmutable que se utiliza para almacenar datos.
//Records ya implementan los getters, equals, hashCode y toString automáticamente,
//por lo que no es necesario escribirlos manualmente.
public record Persona(int id, String nombre, int age) 
{

} 