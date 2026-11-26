# Patrón State – Notas de la solución

## Lo que se implementó

- Interfaz `EstadoPedido` con `procesar`, `cancelar`, `enviar` y `entregar`.
- Estados concretos: `EstadoPendiente`, `EstadoProcesado`, `EstadoEnviado`, `EstadoEntregado` y `EstadoCancelado`.
- `Pedido` ya no tiene banderas booleanas: guarda un `EstadoPedido estadoActual` y delega cada operación en él.

## Transiciones válidas

```
Pendiente --procesar--> Procesado --enviar--> Enviado --entregar--> Entregado
    |
    +--cancelar--> Cancelado
```

Cualquier otra operación imprime un mensaje de error y no cambia el estado.

## Compilar y ejecutar

```bash
javac -d out *.java
java -cp out State.Main
```

Salida obtenida:

```
=== Flujo normal ===
Estado actual: EstadoPendiente
Procesando pedido...
Estado actual: EstadoProcesado
Enviando pedido...
Estado actual: EstadoEnviado
Entregando pedido...
Estado actual: EstadoEntregado
ERROR: No se puede cancelar un pedido ya entregado

=== Pedido cancelado ===
Cancelando pedido...
Estado actual: EstadoCancelado
ERROR: No se puede procesar un pedido cancelado
ERROR: No se puede enviar un pedido cancelado
```

## Ventajas frente al código original

- Se eliminan los condicionales con varias banderas, que podían quedar en combinaciones inconsistentes.
- Cada estado concentra sus propias reglas (Responsabilidad Única).
- Agregar un estado nuevo (por ejemplo, `EstadoDevuelto`) solo requiere crear una clase, sin tocar los condicionales de `Pedido` (Abierto/Cerrado).
