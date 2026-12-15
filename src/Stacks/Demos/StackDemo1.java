package Stacks.Demos;

import java.util.Stack;

public class StackDemo1
{
    //Validación de delimitadores
    public void run()
    {
        System.out.println("==== DEMO 1 - VALIDADOR ====");

        String expresion = "{(A + B) * [C - D]}";

        Stack<Character> pila = new Stack<>();

        for (char simbolo : expresion.toCharArray())
        {
            if (simbolo == '(' || simbolo == '{' || simbolo == '[')
            {
                pila.push(simbolo);
            }
            else if (simbolo == ')' || simbolo == '}' || simbolo == ']')
            {
                if (pila.isEmpty())
                {
                    System.out.println("Expresion invalida");
                    return;
                }

                char apertura = pila.pop();

                if ((simbolo == ')' && apertura != '(')
                    || (simbolo == '}' && apertura != '{')
                    || (simbolo == ']' && apertura != '['))
                {
                    System.out.println("Expresion invalida");
                    return;
                }
            }
        }

        if (pila.isEmpty())
        {
            System.out.println("Expresion valida");
        }
        else
        {
            System.out.println("Expresion invalida");
        }
    }
}
