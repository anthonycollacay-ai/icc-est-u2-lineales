package Stacks.Excercises;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class StackEjercicio1 
{
    public void run()
    {
        System.out.println("==== EJERCICIO 1 - REGISTRO DE NUMEROS ====");

        Stack<Integer> pila = new Stack<>();

        // Insertar numeros
        pila.push(4);
        pila.push(7);

        // Consultar ultimo valor
        if (!pila.isEmpty())
        {
            System.out.println(pila.peek());
        }
        else
        {
            System.out.println("Pila vacia");
        }

        // Retirar ultimo valor
        if (!pila.isEmpty())
        {
            System.out.println(pila.pop());
        }
        else
        {
            System.out.println("Pila vacia");
        }

        // Mostrar tamaño
        System.out.println(pila.size());

        // Probar pop con pila vacia
        if (!pila.isEmpty())
        {
            System.out.println(pila.pop());
        }
        else
        {
            System.out.println("Pila vacia");
        }

        // Probar peek con pila vacia
        if (!pila.isEmpty())
        {
            System.out.println(pila.peek());
        }
        else
        {
            System.out.println("Pila vacia");
        }
    }
}
