# Práctica: Stacks (Pilas) en Java

## Datos del proyecto

- **Integrante:** Anthony Cordero
- **Proyecto:** icc-est-u2-lineales
- **Materia:** Estructura de Datos
- **Repositorio:** https://github.com/anthonycollacay-ai/icc-est-u2-lineales

## Descripción

Proyecto en Java que aplica la estructura de datos **Stack (pila)**, con comportamiento LIFO (*Last In, First Out*). Incluye ejemplos, tres demostraciones guiadas y siete ejercicios prácticos del material teórico.

Material teórico: [3.1.1 Stacks - Java](https://pablot18.github.io/icc-mat-estructura_datos/03-data-structures/3.1.1-stacks/java/index.html)

## Estructura del proyecto

```text
icc-est-u2-lineales
├── .vscode
├── bin
├── lib
├── src
│   ├── App.java
│   ├── Models
│   │   └── Persona.java
│   └── Stacks
│       ├── StacksEjemplos.java
│       ├── Demos
│       │   ├── StackDemo1.java
│       │   ├── StackDemo2.java
│       │   ├── StackDemo3.java
│       │   └── StacksDemos.java
│       └── Excercises
│           ├── StackEjercicio1.java
│           ├── StackEjercicio2.java
│           ├── StackEjercicio3.java
│           ├── StackEjercicio4.java
│           ├── StackEjercicio5.java
│           ├── StackEjercicio6.java
│           ├── StackEjercicio7.java
│           └── StacksEjercicios.java
├── .gitignore
└── README.md
```

## Punto de entrada

La ejecución completa se realiza desde `App.java`:

```java
import Stacks.StacksEjemplos;
import Stacks.Demos.StacksDemos;
import Stacks.Excercises.StacksEjercicios;

public class App {

    public static void main(String[] args) throws Exception {

        new StacksEjemplos();
        new StacksDemos();
        new StacksEjercicios();

    }
}
```

En la consola se identifica cada ejemplo, demostración y ejercicio con su número o nombre.

## Ejemplos

| Archivo | Descripción |
|---|---|
| `StacksEjemplos.java` | Ejemplos básicos del uso de Stack |

## Demostraciones

| Archivo | Descripción |
|---|---|
| `StackDemo1.java` | Demostración guiada 1 |
| `StackDemo2.java` | Demostración guiada 2 |
| `StackDemo3.java` | Demostración guiada 3 |
| `StacksDemos.java` | Clase coordinadora que ejecuta las tres demostraciones |

## Ejercicios prácticos

Se resolvieron los ejercicios **3.01 al 3.07**. Cada uno está en un archivo independiente, con un método público `run()`. La clase `StacksEjercicios` ejecuta los siete desde su constructor.

| Ejercicio | Archivo | Descripción |
|---|---|---|
| 3.01 | `StackEjercicio1.java` | Registro de números: push, peek, pop y tamaño, con aviso de pila vacía |
| 3.02 | `StackEjercicio2.java` | Inversión de caracteres con una pila de `Character` |
| 3.03 | `StackEjercicio3.java` | Extracción de los últimos k elementos de una pila |
| 3.04 | `StackEjercicio4.java` | Pila de capacidad fija con arreglo y excepciones |
| 3.05 | `StackEjercicio5.java` | Conversión de decimal a binario con pila de residuos |
| 3.06 | `StackEjercicio6.java` | Copia independiente de una pila con pila auxiliar |
| 3.07 | `StackEjercicio7.java` | Eliminación de todas las apariciones de un valor |
| - | `StacksEjercicios.java` | Clase coordinadora que ejecuta los siete ejercicios |

## Requisitos de implementación cumplidos

- Un archivo Java independiente por ejercicio, numerado según el material teórico.
- Método público `run()` en cada clase para ejecutar y verificar la solución.
- Casos de prueba del material más al menos un caso adicional por ejercicio.
- Sin métodos `main()` adicionales: solo existe el de `App.java`.
- `App.java` solo instancia `StacksEjercicios`, no las clases individuales.

## Cómo ejecutar

1. Abrir el proyecto en VS Code.
2. Abrir `src/App.java`.
3. Ejecutar con **Run Java** (o `Run > Start Debugging`).

## Control de versiones

| Commit | Actividad |
|---|---|
| 1 | Refactorización de paquetes y clases |
| 2 | Configuración del archivo `.gitignore` |
| 3 | Implementación de las tres demostraciones guiadas |
| 4 | Resolución de los siete ejercicios prácticos y actualización del README |