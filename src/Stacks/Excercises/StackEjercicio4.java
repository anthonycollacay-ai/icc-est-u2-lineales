package Stacks.Excercises;

public class StackEjercicio4
{
    public void run()
    {
        System.out.println("==== EJERCICIO 4 - PILA DE CAPACIDAD FIJA ====");

        int[] pila = new int[2];
        int tope = -1;

        // Insertar 4
        tope++;
        pila[tope] = 4;

        // Insertar 5
        tope++;
        pila[tope] = 5;

        // Intentar insertar 6
        try
        {
            if (tope == pila.length - 1)
            {
                throw new IllegalStateException("Pila llena");
            }

            tope++;
            pila[tope] = 6;
        }
        catch (IllegalStateException e)
        {
            System.out.println(e.getMessage());
        }

        // Mostrar tamaño
        System.out.println("Tamaño: " + (tope + 1));

        // Consultar ultimo elemento
        System.out.println("Ultimo: " + pila[tope]);

        // Retirar elemento
        int retirado = pila[tope];
        tope--;

        System.out.println("Retirado: " + retirado);
    }
}
