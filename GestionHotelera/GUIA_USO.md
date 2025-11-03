# 📘 GUÍA DE USO - Sistema de Gestión Hotelera

## 🎯 EJERCICIO REALIZADO

Has completado el ejercicio que pedía:
> "Adaptar el código de análisis del mes de reserva más ocurrente en 5000 registros 
> para mostrar los tipos de habitaciones más contratadas, ordenadas de forma 
> descendente por cantidad de reservas existentes"

---

## 📁 ARCHIVOS CREADOS

### 1. `AnalisisReservasPorTipoHabitacion.java`
- **Ubicación**: `src/com/file_read/`
- **Función**: Analiza los 5000 registros y muestra los tipos de habitación más contratados
- **Características**:
  - Reutiliza el generador de archivos
  - Lee el archivo de reservas
  - Cuenta reservas por tipo de habitación
  - Ordena descendentemente
  - Muestra resultados con porcentajes

### 2. `MainMejorado.java`
- **Ubicación**: `src/com/main/`
- **Función**: Menú principal con todas las funcionalidades
- **Permite**: Comentar/descomentar para elegir qué ejecutar

---

## 🚀 CÓMO EJECUTAR

### Opción A: Ejecutar solo el análisis de habitaciones (RECOMENDADO)

1. Abre `AnalisisReservasPorTipoHabitacion.java`
2. Ejecuta el método `main()`
3. ¡Listo! Verás:
   - Generación de 5000 reservas
   - Análisis de tipos de habitación
   - Resultados ordenados descendentemente

### Opción B: Usar el MainMejorado

1. Abre `MainMejorado.java`
2. En el método `main()` verás 4 opciones:

```java
// OPCIÓN 1: Sistema hotelero básico (original)
// ejecutarSistemaHotelero();

// OPCIÓN 2: Análisis de reservas por MES (ejercicio anterior)
// ejecutarAnalisisPorMes();

// OPCIÓN 3: Análisis de tipos de HABITACIÓN (ejercicio actual)
ejecutarAnalisisPorTipoHabitacion();  // ← Esta está activa

// OPCIÓN 4: Ejecutar TODO
// ejecutarTodo();
```

3. Simplemente **quita los `//`** de la opción que quieras ejecutar
4. **Agrega `//`** a las opciones que NO quieras ejecutar

---

## 🔧 PERSONALIZACIÓN FÁCIL

### Para NO regenerar el archivo de reservas cada vez:

Abre `AnalisisReservasPorTipoHabitacion.java` y busca estas líneas:

```java
// COMENTAR las siguientes 2 líneas si ya tienes el archivo
System.out.println("=== Generando archivo de 5000 reservas ===");
GenerarArchivoReservas.main(args);  // ← Comenta estas líneas
```

Cámbialas a:

```java
// COMENTAR las siguientes 2 líneas si ya tienes el archivo
// System.out.println("=== Generando archivo de 5000 reservas ===");
// GenerarArchivoReservas.main(args);  // ← Ahora están comentadas
```

Y descomenta esta línea más abajo:

```java
// DESCOMENTAR esta línea si quieres analizar un archivo ya existente
analizarTiposHabitacion();  // ← Descomenta esta
```

---

## 📊 EJEMPLO DE SALIDA

Cuando ejecutes el análisis verás algo como:

```
=== Generando archivo de 5000 reservas ===
Archivo generado correctamente: reservas.txt

=== ANÁLISIS DE TIPOS DE HABITACIÓN ===
Total de reservas procesadas: 5000

=== TIPOS DE HABITACIÓN MÁS CONTRATADOS ===
(Ordenados de mayor a menor cantidad de reservas)

1. DOBLE          : 1689 reservas (33.78%)
2. SIMPLE         : 1672 reservas (33.44%)
3. SUITE          : 1639 reservas (32.78%)

==================================================

🏆 Tipo de habitación MÁS POPULAR: DOBLE con 1689 reservas
```

---

## 💡 TIPS IMPORTANTES

### 1. ¿Qué hace cada clase?

- **GenerarArchivoReservas**: Crea el archivo `reservas.txt` con 5000 registros
- **AnalisisReservasPorMes**: Analiza qué mes tiene más reservas (ejercicio anterior)
- **AnalisisReservasPorTipoHabitacion**: Analiza qué tipo de habitación es más popular (ejercicio actual)

### 2. ¿Dónde está el archivo generado?

El archivo `reservas.txt` se crea en la **raíz del proyecto** (mismo nivel que `src/`)

### 3. ¿Cómo sé si funcionó?

Si ves la salida con:
- Total de reservas procesadas: 5000 ✅
- Tipos ordenados de mayor a menor ✅
- Porcentajes calculados ✅

**¡Todo funcionó perfectamente!**

---

## 🎓 EXPLICACIÓN DEL CÓDIGO

### ¿Cómo ordena descendentemente?

Usamos un `Comparator` personalizado:

```java
Collections.sort(listaOrdenada, new Comparator<Map.Entry<String, Integer>>() {
    @Override
    public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
        return e2.getValue().compareTo(e1.getValue()); // Mayor primero
    }
});
```

### ¿Cómo cuenta por tipo?

Usamos un `HashMap`:

```java
Map<String, Integer> reservasPorTipo = new HashMap<>();
reservasPorTipo.put(tipoHabitacion, 
    reservasPorTipo.getOrDefault(tipoHabitacion, 0) + 1);
```

### ¿Cómo reutiliza el generador?

Simplemente llama al método main del generador:

```java
GenerarArchivoReservas.main(args);
```

---

## ❓ PREGUNTAS FRECUENTES

**P: ¿Puedo cambiar la cantidad de registros?**
R: Sí, edita el `for` en `GenerarArchivoReservas.java` (línea 18)

**P: ¿Puedo agregar más tipos de habitaciones?**
R: Sí, edita el array `tiposHabitacion` en `GenerarArchivoReservas.java` (línea 11)

**P: ¿El archivo se sobreescribe cada vez?**
R: Sí, se regenera. Para evitarlo, comenta la generación como se explicó arriba.

---

## ✅ CHECKLIST DE ENTREGA

- [x] Código reutiliza el generador de reservas ✅
- [x] Analiza los 5000 registros ✅
- [x] Muestra tipos de habitación más contratadas ✅
- [x] Ordenado descendentemente ✅
- [x] Código comentable para otras funcionalidades ✅

---

## 🎉 ¡LISTO!

Tu proyecto ahora tiene:
1. Sistema hotelero básico
2. Análisis por mes
3. Análisis por tipo de habitación (NUEVO)
4. Todo fácilmente comentable/descomentable

**¡Mucha suerte con tu entrega! 🚀**
