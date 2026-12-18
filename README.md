# Curso de Java — TodoCode

Repositorio de práctica y bitácora de estudio del curso de Java impartido por **TodoCode**. Aquí documento los conceptos clave que voy aprendiendo y resuelvo los ejercicios prácticos correspondientes a cada módulo.

## Entorno de desarrollo
- **Lenguaje:** Java
- **IDE:** IntelliJ IDEA Community Edition
- **Sistema Operativo:** Linux (Lubuntu)

## Estructura del repositorio
- `README.md`: Apuntes conceptuales, definiciones clave y seguimiento de progreso.
- `src`: Código fuente de los ejercicios organizados por tema o módulo.

<details open>
<summary><b>Índice Curso TodoCode de Java</b></summary>

- [1. Introducción a la Programación Orientada a Objetos (POO)](#1-introducción-a-la-programación-orientada-a-objetos-poo)
- [2. Clases y Objetos](#2-clases-y-objetos)
- [3. Métodos en Java](#3-métodos-en-java)
- [4. Objetos, Constructores y `this`](#4-objetos-constructores-y-this)
---
</details>


## 1. Introducción a la Programación Orientada a Objetos (POO)

### ¿Qué es un paradigma?
Un paradigma es el modelo, patrón o ejemplo que se sigue en determinada situación para resolver problemas.

### Paradigma Orientado a Objetos
- Se apoya en la idea de un mundo compuesto por objetos y resuelve problemas mediante el modelado y la abstracción de objetos de la vida real.
- Los objetos se comunican entre sí intercambiando mensajes.
- Agrupa código y datos dentro de una misma unidad llamada **clase**.

### Características principales y modelado
- **Abstracción:** Representar las propiedades y comportamientos esenciales de un objeto descartando detalles irrelevantes.
- **Encapsulamiento:** Ocultar y proteger los datos internos de una clase controlando cómo se accede o modifica su estado.
- **Polimorfismo:** Capacidad de que distintas clases o métodos respondan de forma adaptada a un mismo mensaje o interfaz.
- **Herencia:** Mecanismo para reutilizar y extender atributos y comportamientos de una clase base hacia clases derivadas.
- **UML (Lenguaje Unificado de Modelado):** Notación estándar para diseñar y representar visualmente clases, relaciones y comportamientos antes o durante la implementación.

---

## 2. Clases y Objetos

### ¿Qué es una clase?
Una clase es una plantilla o molde que permite construir objetos (por ejemplo, una clase `Auto` funciona como el plano para crear uno o varios autos).
- Representan "entidades" del mundo real.
- Poseen atributos y métodos.
- No se utilizan directamente como tal, sino mediante instancias u objetos.
- Ejemplos comunes: `Auto`, `Persona`, `Departamento`, `Alumno`.

### Ejemplo de código: clase `Alumno`
```java
public class Alumno {
    int id;
    String nombre;
    String apellido;
}
```

---

## 3. Métodos en Java

Los métodos (u operaciones) representan las acciones que un objeto puede realizar y definen su comportamiento dentro del sistema.

1. **Definición:** Son bloques de código o acciones contenidas dentro de una clase que definen el comportamiento de sus objetos.
2. **Identificación:** Dentro del análisis de un sistema, suelen identificarse como verbos (por ejemplo: calcular, guardar, mostrar, acelerar).
3. **Terminología:** Desde la perspectiva del diseño y la programación orientada a objetos (POO), estas operaciones se denominan formalmente métodos.
4. **Entradas y salidas:** De forma opcional, pueden recibir datos de entrada llamados parámetros (o argumentos al invocarlos) y devolver un resultado llamado valor de retorno.
5. **Clasificación según su retorno:**
    - **Procedimientos (métodos `void`):** Ejecutan una serie de instrucciones, pero no retornan ningún valor.
    - **Funciones (métodos con tipo de dato):** Ejecutan una lógica y retornan un valor específico (por ejemplo, `int`, `String`, `boolean`, etc.)[cite: 4].

### Código (`Alumno`)
```java
public class Alumno {
    int id;
    String nombre;
    String apellido;

    public void mostrarNombre() {
        System.out.println("Hola, soy un alumno y se decir mi nombre");
    }

    public void saberAprobado(double calificacion) {
        if (calificacion >= 6) {
            System.out.println("Aprobé la materia");
        } else {
            System.out.println("Uyy, no aprobaste");
        }
    }
}
```

---

## 4. Objetos, Constructores y `this`

### Objetos
Un objeto es una instancia de una clase y la representación de un objeto que generalmente existe en la vida real.
- Posee un estado de acuerdo a sus atributos.
- Posee un comportamiento (realiza operaciones de acuerdo a sus métodos).

### Constructores
Son funciones especiales que contienen las clases para permitir la creación de objetos.
- Pueden recibir datos o parámetros, o no recibirlos (constructor vacío).
- Se llaman siempre igual que la clase.
- No retornan ningún valor (ni siquiera `void`).
- Generalmente se usan dos tipos de constructores: constructor vacío y constructor con todos los parámetros.

### Palabra reservada `this`
Es una referencia al objeto actual (a sí mismo) dentro de la clase.
- Sirve principalmente para diferenciar los atributos de la clase de los parámetros que llegan en un constructor o método cuando ambos tienen el mismo nombre (por ejemplo: `this.nombre = nombre;`).
- También permite invocar otros constructores o métodos dentro de la misma clase[cite: 5].

### Código de Ejemplo: (`POO` y constructores de `Alumno`)
```java
public class POO {
    static void main() {
        Alumno alumno1 = new Alumno();
        Alumno alumno2 = new Alumno(5, "Cristopher", "Breceda");
        
    }
}

    public Alumno(){
    }
    public Alumno(int id, String nombre, String apellido){
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

```

## 5. Getters y Setters (Encapsulamiento)

Los **getters** son métodos de acceso que permiten consultar el valor de un atributo sin modificarlo, mientras que los **setters** son métodos modificadores que permiten asignar o actualizar su valor.

- **Get:** obtener o consultar el valor de un atributo.
- **Set:** asignar o modificar el valor de un atributo.
- Por convención, cada atributo (`int`, `String`, `double`, etc.) suele tener su propio getter y su propio setter.
- **Encapsulamiento:** Permite proteger el estado interno del objeto y controlar su lectura o modificación mediante métodos públicos, facilitando agregar validaciones en los setters más adelante.

### Sintaxis mínima de referencia

```java
public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}
```

### Palabra reservada `this`

`this` es una referencia al objeto actual (la instancia concreta sobre la que se está ejecutando un constructor o método).

- **Resolver ambigüedad de nombres:** Permite distinguir un atributo de instancia de un parámetro o variable local que comparten el mismo nombre (`this.id = id;`).
- **Acceso a miembros de la instancia:** Hace explícito que se está leyendo o modificando un atributo o invocando un método del objeto actual.

```java
public void setId(int id) {
    this.id = id;
}
```

