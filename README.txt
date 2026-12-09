PROYECTO: SISTEMA DE RESERVAS DE VUELO - AVION PRIVADO
Entorno: Visual Studio Code
Lenguaje: Java
Interfaz: Swing
Requisito: JDK 17 o superior (recomendado JDK 21)

CONTENIDO
- Pasajero: clase abstracta.
- PasajeroVIP y PasajeroGeneral: herencia.
- Asiento: número, categoría y disponibilidad.
- Reserva: información de cada reserva.
- Avion: administra los 10 asientos y las reservas.
- Vuelo: origen, destino, horarios y estado.
- VentanaPrincipal: interfaz gráfica Swing.
- Principal: punto de entrada del programa.

REGLAS IMPLEMENTADAS
1. Asientos 1, 2 y 3 son VIP.
2. Asientos 4 al 10 son GENERAL.
3. El asiento 1 queda reservado para Antonio Hernández, nacionalidad Argentina.
4. La reserva fija del asiento 1 no se puede cancelar.
5. No se permite reservar un asiento ocupado.
6. No se permite reservar si el vuelo no está PROGRAMADO.
7. Se controla el máximo de 10 asientos.
8. Se puede actualizar origen, destino, hora de salida y hora de llegada mientras el vuelo esté PROGRAMADO.
9. Estados: PROGRAMADO, EN_VUELO, ATERRIZADO y CANCELADO.
10. Despegar solo desde PROGRAMADO; aterrizar solo desde EN_VUELO;
    cancelar solo desde PROGRAMADO.

CÓMO ABRIR EN VISUAL STUDIO CODE
1. Descomprima la carpeta ReservaAvion_VSCode.
2. Abra Visual Studio Code.
3. Seleccione File > Open Folder y abra la carpeta ReservaAvion_VSCode.
4. Instale la extensión "Extension Pack for Java" si VS Code la solicita.
5. Compruebe que tiene instalado un JDK (recomendado JDK 21).

EJECUTAR DESDE LA TERMINAL
Abra la terminal de VS Code en la carpeta raíz del proyecto y ejecute:

Windows:
    javac -encoding UTF-8 -d out src/reservaavion/*.java
    java -cp out reservaavion.Principal

macOS / Linux:
    javac -encoding UTF-8 -d out src/reservaavion/*.java
    java -cp out reservaavion.Principal

NOTAS PARA LA SUSTENTACIÓN
- La interfaz y las reservas se mantienen en memoria; al cerrar el programa
  los datos se reinician. No se implementó base de datos porque no aparece
  como requisito en la consigna.
- Los horarios se guardan como texto (por ejemplo, 08:00). La aplicación
  no valida todavía el orden cronológico entre salida y llegada.
- La descripción de las comodidades VIP y GENERAL se explica en la categoría
  del asiento; se puede ampliar con atributos si el docente exige mostrar
  cada característica en pantalla.
