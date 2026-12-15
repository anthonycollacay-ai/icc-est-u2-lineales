package Stacks.Demos;

import java.util.Stack;

public class StackDemo3 
{
    public void run()
    {
        System.out.println("==== DEMO 3 - EXPRESIONES POSFIJAS ====");

        String expresion = "5 3 + 2 *";

        Stack<Integer> pila = new Stack<>();

        String[] elementos = expresion.split(" ");

        for (int i = 0; i < elementos.length; i++)
        {
            String elemento = elementos[i];

            if (elemento.equals("+") || elemento.equals("-")
                || elemento.equals("*") || elemento.equals("/"))
            {
                int num2 = pila.pop();
                int num1 = pila.pop();

                int resultado = 0;

                if (elemento.equals("+"))
                {
                    resultado = num1 + num2;
                }
                else if (elemento.equals("-"))
                {
                    resultado = num1 - num2;
                }
                else if (elemento.equals("*"))
                {
                    resultado = num1 * num2;
                }
                else if (elemento.equals("/"))
                {
                    resultado = num1 / num2;
                }

                pila.push(resultado);
            }
            else
            {
                pila.push(Integer.valueOf(elemento));
            }
        }

        if (!pila.isEmpty())
        {
            System.out.println("Expresion: " + expresion);
            System.out.println("Resultado: " + pila.pop());
        }
    }
}
