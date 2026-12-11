# Informe – Taller práctico: Layouts en Android Studio

**Estudiante:** Lady Robalino



---

## 1. ¿De qué se trató el taller?

En este taller tuve que practicar los cinco tipos de layouts más usados en Android Studio: **LinearLayout, RelativeLayout, ConstraintLayout, FrameLayout y GridLayout**. La idea era entender cómo cada uno acomoda los elementos en la pantalla y para qué sirve cada uno.

Trabajé sobre el mismo proyecto que veníamos haciendo en clase (appLady). En la pantalla principal agregué una sección llamada **"Taller de Layouts"** con cinco botones, y cada botón abre la ventana de un ejercicio. Para volver al menú solo hay que tocar el botón de atrás del celular.

---

## 2. Lo que hice en cada ejercicio

### Ejercicio 1 – LinearLayout: Tarjeta de perfil

Hice una tarjeta de perfil con una foto, mi nombre, la carrera y una fila de botones.

- Primero comprobé que los botones "Seguir" y "Mensaje" ocupaban el mismo ancho. Eso pasa porque los dos tienen el mismo "peso" (`layout_weight="1"`).
- Después le cambié el peso de "Mensaje" a 2. Ese botón se hizo más ancho, porque ahora recibe dos partes del espacio y los otros solo una. O sea, el espacio se reparte según el peso que tenga cada uno.
- Agregué un tercer botón, "Compartir", con el mismo peso que "Seguir", así que los dos quedaron del mismo tamaño.
- Al final puse una pequeña biografía y la limité a 3 líneas con `maxLines`. Si el texto es más largo, se corta y aparecen tres puntitos.

### Ejercicio 2 – RelativeLayout: Tarjeta de noticia

Armé una tarjeta de noticia con la imagen a la izquierda y el título y la fecha a la derecha.

- Agregué el nombre del autor debajo de la fecha.
- Moví el botón "Leer más" para que quede a la misma altura que la parte de abajo de la imagen, usando `layout_alignBottom`.
- **Reflexión:** en este layout cada elemento se ubica "al lado de" o "debajo de" otro, y para eso usa el id. Si le quito el id a la imagen, los demás elementos ya no tienen a quién tomar como referencia, el proyecto da error y todo se desordena.

### Ejercicio 3 – ConstraintLayout: Pantalla de login

Hice una pantalla para iniciar sesión con título, correo, contraseña, botón y un enlace para registrarse.

- Al girar el celular a horizontal, los elementos no cabían bien porque los márgenes eran muy grandes. Para arreglarlo hice una versión especial para horizontal (en la carpeta `layout-land`) con márgenes más pequeños, y Android la usa sola al rotar.
- Agregué la casilla "Recordarme" entre la contraseña y el botón, y cambié el botón para que ahora vaya debajo de la casilla.
- Usé una guía vertical en la mitad de la pantalla (al 50 %) para poner "Ingresar" y "Cancelar" uno al lado del otro, del mismo tamaño. El botón "Cancelar" cierra la pantalla.
- **Prueba:** cuando quité la restricción horizontal de un elemento, se fue pegado al borde izquierdo y Android Studio me mostró un error. Con eso entendí que en este layout cada elemento necesita sus restricciones para saber dónde ubicarse.

### Ejercicio 4 – FrameLayout: Ícono con notificación

Este layout pone los elementos uno encima de otro.

- Puse un ícono con un círculo rojo con el número 3 encima, como las notificaciones de las apps, y lo moví a la esquina de abajo a la derecha.
- Cuando cambié el orden de los elementos, me di cuenta de que el que va **al último en el código queda adelante**. Si pongo el número primero, la imagen lo tapa.
- También hice un banner: una imagen de fondo con el texto "Bienvenidos UTPL" en el centro.

### Ejercicio 5 – GridLayout: Calculadora

Hice el teclado de una calculadora en una cuadrícula de 4 columnas.

- Completé todos los números del 0 al 9 y las teclas C, =, +, -, × y ÷. También agregué el punto decimal.
- El "0" y el "=" ocupan dos columnas cada uno.
- Arriba puse la pantalla donde se ven los números, alineada a la derecha y con letra grande (40sp).
- Además, la calculadora funciona: suma, resta, multiplica y divide. Si se divide para cero, muestra "Error".

---

## 3. Preguntas de verificación

**1. ¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**
Con ConstraintLayout puedo armar una pantalla completa sin meter layouts dentro de otros layouts. Todo queda en un solo nivel, la app se carga más rápido y la pantalla se adapta mejor a distintos tamaños de celular.

**2. ¿Para qué sirve usar 0dp junto con layout_weight?**
Para repartir el espacio de forma proporcional. Con 0dp el elemento no tiene un tamaño fijo, y el peso decide cuánto le toca. Así logré que los botones del Ejercicio 1 midieran lo mismo, o que uno fuera el doble del otro.

**3. ¿Cuál es la diferencia entre gravity y layout_gravity?**
`gravity` acomoda lo que está dentro de un elemento, por ejemplo el texto dentro de un botón. `layout_gravity` acomoda el elemento dentro del espacio que lo contiene, como cuando moví el número rojo a la esquina del ícono.

**4. ¿Por qué se recomienda usar dp para medidas y sp para texto?**
Porque los celulares tienen pantallas con distinta resolución. Con `dp` los elementos se ven del mismo tamaño en cualquier celular. Con `sp` pasa lo mismo con el texto, pero además respeta el tamaño de letra que la persona eligió en su teléfono, lo que ayuda a quienes necesitan letras más grandes.

**5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
Si se ponen muchos layouts uno dentro de otro, el celular tarda más en dibujar la pantalla, la app se vuelve lenta y el código se hace difícil de entender. Se puede evitar usando ConstraintLayout, o pensando bien el diseño para no meter layouts que no hacen falta.

---

## 4. Capturas de pantalla


- Pantalla principal con la sección "Taller de Layouts"
<img width="274" height="600" alt="image" src="https://github.com/user-attachments/assets/f75e5abc-b29c-40ce-8022-ef3218d5a49e" />

  
- Ejercicio 1 – Tarjeta de perfil
<img width="267" height="593" alt="image" src="https://github.com/user-attachments/assets/b2b30dad-531e-4de0-a9c8-723f440a4fb5" />

  
- Ejercicio 2 – Tarjeta de noticia
<img width="263" height="590" alt="image" src="https://github.com/user-attachments/assets/95bcc9f0-c36f-4084-a8c5-fb76ce5a9437" />


- Ejercicio 3 – Login (vertical y horizontal)
<img width="265" height="578" alt="image" src="https://github.com/user-attachments/assets/efad37d4-42e7-44f9-ab1f-bac791da3b69" />


- Ejercicio 4 – Ícono con notificación y banner
<img width="267" height="596" alt="image" src="https://github.com/user-attachments/assets/1124a28b-b972-49c6-8c47-8d0814cde558" />


- Ejercicio 5 – Calculadora
<img width="262" height="589" alt="image" src="https://github.com/user-attachments/assets/546ccf57-6acf-4c6b-95c1-87b752bf5df1" />


---

## 5. Conclusiones

- Cada layout sirve para algo distinto. No hay uno "mejor" para todo; depende de lo que se quiera construir.
- LinearLayout es el más fácil de usar cuando solo hay que poner cosas en fila o en columna, y con el peso se reparte muy bien el espacio.
- RelativeLayout depende mucho de los ids. Si uno se borra o se escribe mal, la pantalla se desordena.
- ConstraintLayout me pareció el más completo. Al principio cuesta un poco entender las restricciones, pero permite hacer pantallas que se adaptan bien, incluso al girar el celular.
- FrameLayout es muy útil para poner cosas encima de otras, como las notificaciones o los banners.
- GridLayout es ideal para cuadrículas como la calculadora, y con `columnSpan` es fácil hacer que un botón ocupe más espacio.

## 6. Recomendaciones

- Probar siempre la app en el emulador en vertical y en horizontal, porque algo que se ve bien en una posición puede verse mal en la otra.
- Ponerle nombres claros a los ids (por ejemplo `btnIngresar` o `tvTitulo`) para no confundirse después.
- No meter demasiados layouts uno dentro de otro; si la pantalla es compleja, mejor usar ConstraintLayout.
- Usar siempre `dp` para tamaños y `sp` para textos.
- Ir guardando el avance en GitHub con commits pequeños, así se puede volver atrás si algo se daña.
