# Preguntes teòriques

1. Per què s'atura l'execució al cap d'un temps?

**resposta:** Cuando se ocupan las 5 plazas, cualquier asistente que intenta reservar se queda esperando en `wait()`, tanto los que no tienen plaza como los que ya tienen una e intentan reservar otra. Como cada asistente elige al azar en cada vuelta, tarde o temprano los 10 acaban intentando reservar con 0 plazas. Y entonces no queda ninguno despierto que pueda cancelar y hacer `notifyAll()`, así que los 10 se quedan en `WAITING` para siempre: la salida se para, pero el programa no termina.

2. Què passaria si en lloc de una probabilitat de 50%-50% fora de 70%(ferReserva)-30% (cancel·lar)? I si foren al revés les probabilitats? → Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos

**Cas A: 70 % fer reserva, 30 % cancel·lar**

```java
if (rnd.nextDouble() < 0.7) {
```

```text
Assistent-1 ha fet una reserva. Places disponibles: 4
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-5 ha fet una reserva. Places disponibles: 3
Assistent-0 ha fet una reserva. Places disponibles: 2
Assistent-6 ha fet una reserva. Places disponibles: 1
Assistent-4 ha fet una reserva. Places disponibles: 0
Assistent-0 ha cancel·lat una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0
Assistent-4 ha cancel·lat una reserva. Places disponibles: 1
Assistent-8 ha fet una reserva. Places disponibles: 0
Assistent-1 ha cancel·lat una reserva. Places disponibles: 1
Assistent-2 ha fet una reserva. Places disponibles: 0
Assistent-6 ha cancel·lat una reserva. Places disponibles: 1
Assistent-9 ha fet una reserva. Places disponibles: 0
Assistent-8 ha cancel·lat una reserva. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

Se para después de **18 líneas**. Porque se reservan más plazas de las que se cancelan: las plazas llegan enseguida a 0, y a partir de ahí 7 de cada 10 intentos acaban en `wait()`

**Cas B: 30 % fer reserva, 70 % cancel·lar**

```java
if (rnd.nextDouble() < 0.3) {
```

```text
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-3 ha fet una reserva. Places disponibles: 4
Assistent-7 ha fet una reserva. Places disponibles: 3
Assistent-1 ha fet una reserva. Places disponibles: 2
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-7 ha cancel·lat una reserva. Places disponibles: 3
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 3
Assistent-0 ha fet una reserva. Places disponibles: 2
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 2
Assistent-5 ha fet una reserva. Places disponibles: 1
Assistent-3 ha cancel·lat una reserva. Places disponibles: 2
Assistent-1 ha cancel·lat una reserva. Places disponibles: 3
Assistent-0 ha cancel·lat una reserva. Places disponibles: 4
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-6 ha fet una reserva. Places disponibles: 3
Assistent-9 ha fet una reserva. Places disponibles: 2
Assistent-9 ha cancel·lat una reserva. Places disponibles: 3
Assistent-4 ha fet una reserva. Places disponibles: 2
Assistent-3 ha fet una reserva. Places disponibles: 1
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-6 ha cancel·lat una reserva. Places disponibles: 2
Assistent-5 ha fet una reserva. Places disponibles: 1
Assistent-0 ha fet una reserva. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-4 ha cancel·lat una reserva. Places disponibles: 1
Assistent-1 ha fet una reserva. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 ha cancel·lat una reserva. Places disponibles: 1
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-5 ha fet una reserva. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 ha cancel·lat una reserva. Places disponibles: 1
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-7 ha fet una reserva. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 ha cancel·lat una reserva. Places disponibles: 1
Assistent-1 ha fet una reserva. Places disponibles: 0
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-7 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-6 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

Se para después de **83 líneas**. Dura más tiempo porque cancelan mucho, así que las plazas se liberan a menudo y hay `notifyAll()` frecuentes. Aun asi, acaba parándose porque mientras la probabilidad de reservar no sea 0, sigue pudiendo pasar que todos caigan en `wait()`. Solo tarda más.

**Comparació:** cuanta más probabilidad de reservar, antes llega el bloqueo. Pero en ninguno de los dos se evita, solo cambia cuánto tarda.

3. Perquè creus que fa falta la llista i no valdria només amb una variable sencera de reserves?

Con un entero, el programa sabe cuántas reservas hay, pero no quién las tiene. Por eso no podría comprobar si el asistente que cancela tenía reserva de verdad. La consecuencia es que un asistente sin reserva podría cancelar, y las plazas disponibles subirían por encima del máximo. Con la lista guarda a qué asistente pertenece cada reserva, y `remove(a)` permite comprobarlo y quitarla en un solo paso. Yo cometí ese error y lo vi en mis pruebas: las plazas disponibles llegaron a 6 en un evento de 5