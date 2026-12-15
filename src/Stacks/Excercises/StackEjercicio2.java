package Stacks.Excercises;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class StackEjercicio2 
{
    public String reverse(String text)
    {
        System.out.println("==== EJERCICIO 2 - INVERSION DE CARACTERES ====");
        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < text.length(); i++)
        {
            pila.push(text.charAt(i));
        }

        String resultado = "";

        while (!pila.isEmpty())
        {
            resultado = resultado + pila.pop();
        }

        return resultado;
    }
}
