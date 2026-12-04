# Dulce Descanso 1.0

Proyecto del curso **Introducción a la Algoritmia** (Cibertec 2026): una tienda de colchones hecha en Java Swing.

Todas las ventanas ya están armadas. Cada grupo programa **solo el código de sus botones** (y usa `JOptionPane` para los mensajes).

> **Regla: no se toca la GUI, solo el código de los botones.**

## Cómo abrirlo en Eclipse

**Opción A · con Git**
1. `git clone <url-del-repositorio>` dentro de tu carpeta de trabajo.
2. En Eclipse: **File › Import › General › Existing Projects into Workspace**.
3. En *Select root directory* elige la carpeta `DulceDescanso` y pulsa **Finish**.

**Opción B · carpeta copiada**
- Igual que el paso 2 y 3 de arriba.

Para ejecutar: abre `src/dulcedescanso/DulceDescanso.java` y pulsa **Run**.

## Datos de la tienda (en `DulceDescanso.java`)

| N.º | `marcaColchonN` | `precioColchonN` | `garantiaColchonN` (años) | `stockColchonN` |
|----|----|----|----|----|
| 0 | Suavestar | 499.0 | 7 | 8 |
| 1 | Springwall | 679.0 | 10 | 12 |
| 2 | Paraiso | 479.0 | 5 | 2 |
| 3 | Drimer | 749.0 | 4 | 4 |
| 4 | Cisne | 389.0 | 2 | 15 |

Se usan así desde cualquier ventana: `DulceDescanso.precioColchon0`.

## Grupos

| Grupo | Ventana (clase) | Menú | Botones (tareas 1–4) |
|----|----|----|----|
| 1 | `DlgVender` | Ventas › Vender | Vender · Pagar · Tabla · Resumen |
| 2 | `DlgCredito` | Ventas › Venta a crédito | Registrar · Cronograma · Pagar cuota · Resumen |
| 3 | `DlgCotizar` | Ventas › Cotizar | Cotizar · Separar · Tabla · Resumen |
| 4 | `DlgApartado` | Ventas › Apartado | Apartar · Abonar · Plan · Resumen |
| 5 | `DlgDelivery` | Servicios › Delivery | Pedir · Programar · Tabla · Resumen |
| 6 | `DlgDevolucion` | Servicios › Devoluciones | Devolver · Reembolsar · Tabla · Resumen |
| 7 | `DlgGarantia` | Servicios › Garantía | Evaluar · Cobrar · Tabla · Resumen |
| 8 | `DlgModificar` | Mantenimiento › Modificar y reajustar | Mostrar · Grabar · Reajustar · Listado |
| 9 | `DlgReponer` | Mantenimiento › Reponer stock | Revisar · Pedir · Recibir · Resumen |
| 10 | `DlgComisiones` | Personal › Comisiones | Calcular · Pagar · Tabla · Resumen |

El botón **Borrar** ya viene programado en todas las ventanas.

## Dónde escribe cada grupo

Busca en tu ventana el comentario `// Tarea N: ... — lo programa el grupo` y escribe tu código ahí (y tus propios métodos y variables, debajo).
No muevas ni renombres cajas, combos, botones ni el `textArea`.

## Cómo trabajamos con Git

1. **Únete:** en el Issue fijado «Inscríbete aquí», comenta solo `/unirme` y acepta la invitación que te llega.
2. **Crea tu rama desde `develop`:** `grupo-01`, `grupo-02`, … `grupo-10`.
3. **Trabaja y sube solo a tu rama** (Commit and Push en Eclipse).
4. **Pull Request:** el encargado del grupo pide unir su rama → `develop`.
5. **Aprobación:** solo los revisores elegidos por el docente (archivo `.github/CODEOWNERS`) pueden aprobarlo.

Reglas del repositorio:
- `main`: solo el docente sube cambios (de `develop` a `main`).
- `develop`: nadie sube directo; todo entra por Pull Request aprobado.
