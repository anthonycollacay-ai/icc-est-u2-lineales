package Stacks.Excercises;

import java.util.Stack;

public class StackEjercicio7 
{
    public void run()
    {
        System.out.println("==== EJERCICIO 7 - ELIMINACION DE UN VALOR ====");

        // Caso 1: [2, 4, 2, 7], objetivo 2
        Stack<Integer> pila1 = new Stack<>();
        pila1.push(2);
        pila1.push(4);
        pila1.push(2);
        pila1.push(7);
        int objetivo1 = 2;
        int eliminados1 = 0;

        Stack<Integer> aux1 = new Stack<>();
        while (!pila1.isEmpty())
        {
            int valor = pila1.pop();
            if (valor == objetivo1)
            {
                eliminados1++;
            }
            else
            {
                aux1.push(valor);
            }
        }
        while (!aux1.isEmpty())
        {
            pila1.push(aux1.pop());
        }
        System.out.println("Estado final: " + pila1 + " | Eliminados: " + eliminados1);

        // Caso 2: [1, 3], objetivo 8
        Stack<Integer> pila2 = new Stack<>();
        pila2.push(1);
        pila2.push(3);
        int objetivo2 = 8;
        int eliminados2 = 0;

        Stack<Integer> aux2 = new Stack<>();
        while (!pila2.isEmpty())
        {
            int valor = pila2.pop();
            if (valor == objetivo2)
            {
                eliminados2++;
            }
            else
            {
                aux2.push(valor);
            }
        }
        while (!aux2.isEmpty())
        {
            pila2.push(aux2.pop());
        }
        System.out.println("Estado final: " + pila2 + " | Eliminados: " + eliminados2);

        // Caso 3: [5, 5], objetivo 5
        Stack<Integer> pila3 = new Stack<>();
        pila3.push(5);
        pila3.push(5);
        int objetivo3 = 5;
        int eliminados3 = 0;

        Stack<Integer> aux3 = new Stack<>();
        while (!pila3.isEmpty())
        {
            int valor = pila3.pop();
            if (valor == objetivo3)
            {
                eliminados3++;
            }
            else
            {
                aux3.push(valor);
            }
        }
        while (!aux3.isEmpty())
        {
            pila3.push(aux3.pop());
        }
        System.out.println("Estado final: " + pila3 + " | Eliminados: " + eliminados3);
    }
}
