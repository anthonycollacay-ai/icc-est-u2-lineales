package Stacks.Excercises;

import java.util.Stack;

public class StackEjercicio3 
{
    public int[] extraerUltimos(Stack<Integer> pila, int k)
    {
        System.out.println("==== EJERCICIO 3 - EXTRACCION DE LOS ULTIMOS K ELEMENTOS ====");
        if (k < 0)
        {
            throw new IllegalArgumentException("K no puede ser negativo");
        }

        int cantidad = Math.min(k, pila.size());

        int[] resultado = new int[cantidad];

        for (int i = 0; i < cantidad; i++)
        {
            resultado[i] = pila.pop();
        }

        return resultado;
    }
}
