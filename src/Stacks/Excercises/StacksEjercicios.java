package Stacks.Excercises;

import java.util.Arrays;
import java.util.Stack;

public class StacksEjercicios
{
    public StacksEjercicios()
    {
        // Ejercicio 1
        StackEjercicio1 ejercicio1 = new StackEjercicio1();
        ejercicio1.run();

        // Ejercicio 2
        StackEjercicio2 ejercicio2 = new StackEjercicio2();
        System.out.println("Java -> " + ejercicio2.reverse("Java"));

        // Ejercicio 3
        StackEjercicio3 ejercicio3 = new StackEjercicio3();
        Stack<Integer> pila = new Stack<>();
        pila.push(1);
        pila.push(2);
        pila.push(3);
        int[] resultado = ejercicio3.extraerUltimos(pila, 2);
        System.out.println("Retorno: " + Arrays.toString(resultado) + " | Estado final: " + pila);

        // Ejercicio 4
        StackEjercicio4 ejercicio4 = new StackEjercicio4();
        ejercicio4.run();

        // Ejercicio 5
        StackEjercicio5 ejercicio5 = new StackEjercicio5();
        System.out.println("13 -> " + ejercicio5.convertirBinario(13));

        // Ejercicio 6
        StackEjercicio6 ejercicio6 = new StackEjercicio6();
        ejercicio6.run();

        // Ejercicio 7
        StackEjercicio7 ejercicio7 = new StackEjercicio7();
        ejercicio7.run();
    }
}
