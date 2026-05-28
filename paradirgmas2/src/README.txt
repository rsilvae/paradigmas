SISTEMA DE RUTINAS DE ENTRENAMIENTO - JAVA SWING

Estructura:
- backend/modelo: clases del dominio
- backend/persistencia: lectura de archivo
- backend/eventos: observador/publicador
- backend/controlador: lógica de negocio
- frontend: ventanas Swing
- datos/ejercicios.txt: archivo de carga

Formato de archivo:
codigo;nombre;tipo;intensidad;tiempo;descripcion;ultimaSemana;clienteUltimoUso

Ejemplo:
701;Press de Banca;Fuerza;Intermedio;15;Bajar barra al pecho y subir con fuerza;1;Juan Perez

Ejecución:
1. Abrir Main.java
2. Ejecutar la aplicación
3. Cargar el archivo desde "Cargar ejercicios"
4. Registrar clientes
5. Generar rutina
6. Revisar o ver resumen
