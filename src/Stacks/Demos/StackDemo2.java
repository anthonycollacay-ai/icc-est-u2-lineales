package Stacks.Demos;

import java.util.Stack;

public class StackDemo2 
{
    public void run()
    {
        //Inversión de palabras
        System.out.println("==== DEMO 2 - INVERTIR PALABRAS ====");

        String texto = "Hola mundo desde Java";

        Stack<String> pila = new Stack<>();

        String[] palabras = texto.split(" ");

        for (int i = 0; i < palabras.length; i++)
        {
            pila.push(palabras[i]);
        }

        System.out.println("Texto original: " + texto);
        System.out.print("Texto invertido: ");

        while (!pila.isEmpty())
        {
            System.out.print(pila.pop() + " ");
        }

        System.out.println();
    }
}
