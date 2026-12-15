package Stacks.Excercises;

import java.util.Stack;

public class StackEjercicio5
{
    public String convertirBinario(int numero)
    {
        System.out.println("==== EJERCICIO 5 - CONVERSION DECIMAL A BINARIO ====");

        Stack<Integer> pila = new Stack<>();

        if (numero == 0)
        {
            return "0";
        }

        while (numero > 0)
        {
            int residuo = numero % 2;

            pila.push(residuo);

            numero = numero / 2;
        }

        String resultado = "";

        while (!pila.isEmpty())
        {
            resultado = resultado + pila.pop();
        }

        return resultado;
    }
}
