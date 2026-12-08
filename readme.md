# Tarea Online 2 - Aplicaciones con Android

Autor: Sergio Jiménez Salmerón

Esta es la Tarea Online 2 de PMDM. La app arranca con una pantalla que tiene tres botones y cada uno abre un ejercicio. Está hecha en Kotlin y funciona en API 28 o superior.

![Menu principal](capturas/menu.png)

## Cómo ejecutarla

Abre el proyecto en Android Studio y ejecútalo en un emulador o en un móvil con API 28 o superior. No hay que configurar nada más.

## Ejercicio 1: conversor de euros y dólares

Es un conversor entre euros y dólares. Primero escribes el cambio (por ejemplo, 1.08) y después pones la cantidad en euros o en dólares; la otra casilla se rellena sola. No hay botón de convertir, porque el enunciado pedía como mejora que se actualizara automáticamente.

Cosas básicas que uso:

- **Activity y layout XML**: el diseño de la pantalla está en el XML y la lógica en la clase Kotlin.
- **View Binding**: para llegar a los campos sin estar poniendo `findViewById`.
- **ConstraintLayout**: para colocar el título y los tres cuadros de texto.
- **EditText y validación**: si un campo está vacío o tiene letras, no se hace la conversión y la app no se cierra.

La conversión se hace al escribir, escuchando los cambios de cada campo. Para que no se pongan a convertir el uno al otro sin parar, uso un pequeño flag que evita el bucle. Los números se leen con `toDoubleOrNull()`, así un texto vacío o raro se queda en `null` en vez de provocar un error.

![Ejercicio 1](capturas/ejercicio1.png)

## Ejercicio 2: lista de sitios web

Muestra una lista de webs sobre programación Android y Kotlin. Cada web sale en una tarjeta con su icono, su nombre y su enlace. Si pulsas una, aparece un aviso con la descripción y el email del administrador. Si deslizas una tarjeta hacia la derecha, se borra. El botón con el símbolo + sirve para añadir una web nueva.

Cosas básicas que uso:

- **RecyclerView**: la lista. Solo crea las filas que se ven y las va reciclando al hacer scroll.
- **Adapter y ViewHolder**: el adapter dice cuántos elementos hay y cómo se rellena cada fila; el ViewHolder guarda las vistas de una fila para no buscarlas una y otra vez.
- **CardView**: la tarjeta con esquinas redondeadas y sombra donde va cada web.
- **AlertDialog**: el aviso que sale al pulsar una web.
- **ItemTouchHelper**: el que detecta el gesto de deslizar para borrar.

Cuando pulso una web, el adapter no abre nada por su cuenta: solo avisa con una lambda y la Activity decide qué hacer. Al borrar o añadir, cambio la lista y aviso al adapter con `notifyItemRemoved` o `notifyItemInserted` para que la pantalla se actualice.

![Ejercicio 2](capturas/ejercicio2.png)

## Ejercicio 3: dos fragments

La pantalla tiene dos fragments. El de arriba muestra los nombres de las webs y el de abajo los datos completos de la que pulses: nombre, enlace, descripción, email y foto.

Cosas básicas que uso:

- **Fragment**: una parte de la pantalla con su propio layout, que vive dentro de una Activity.
- **FragmentContainerView**: el hueco del layout de la Activity donde se coloca cada fragment.
- **Comunicación con la Activity**: el fragment de la lista no conoce al de detalle. Cuando pulsas una web, avisa a la Activity mediante una interfaz, y la Activity se encarga de pasarle esa web al fragment de detalle.

Así los dos fragments quedan sincronizados sin depender el uno del otro.

![Ejercicio 3](capturas/ejercicio3.png)
