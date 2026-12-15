package Stacks.Excercises;

import java.util.Stack;

public class StackEjercicio6
{
    public void run()
    {
        System.out.println("==== EJERCICIO 6 - COPIA INDEPENDIENTE DE UNA PILA ====");

        // Caso 1: [1, 2, 3]
        Stack<Integer> pila1 = new Stack<>();
        pila1.push(1);
        pila1.push(2);
        pila1.push(3);

        Stack<Integer> aux1 = new Stack<>();
        Stack<Integer> copia1 = new Stack<>();
        while (!pila1.isEmpty())
        {
            aux1.push(pila1.pop());
        }
        while (!aux1.isEmpty())
        {
            int valor = aux1.pop();
            pila1.push(valor);
            copia1.push(valor);
        }
        System.out.println("Original: " + pila1 + " | Copia: " + copia1);

        // Caso 2: []
        Stack<Integer> pila2 = new Stack<>();

        Stack<Integer> aux2 = new Stack<>();
        Stack<Integer> copia2 = new Stack<>();
        while (!pila2.isEmpty())
        {
            aux2.push(pila2.pop());
        }
        while (!aux2.isEmpty())
        {
            int valor = aux2.pop();
            pila2.push(valor);
            copia2.push(valor);
        }
        System.out.println("Original: " + pila2 + " | Copia: " + copia2);

        // Caso 3: [5, 5]
        Stack<Integer> pila3 = new Stack<>();
        pila3.push(5);
        pila3.push(5);

        Stack<Integer> aux3 = new Stack<>();
        Stack<Integer> copia3 = new Stack<>();
        while (!pila3.isEmpty())
        {
            aux3.push(pila3.pop());
        }
        while (!aux3.isEmpty())
        {
            int valor = aux3.pop();
            pila3.push(valor);
            copia3.push(valor);
        }
        System.out.println("Original: " + pila3 + " | Copia: " + copia3);

        // Comprobar independencia
        copia1.push(99);
        System.out.println("Tras modificar la copia -> Original: " + pila1 + " | Copia: " + copia1);
    }
}
