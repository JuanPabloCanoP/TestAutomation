# Reporte de Bugs - SwagLabs (https://www.saucedemo.com/v1/)

**Proyecto:** Automatización Historia de Usuario SwagLabs  
**Tester:** QA Automation  
**Fecha:** Marzo 2026  
**Herramientas:** Serenity BDD + Screenplay + Selenium + Cucumber

---

## Resumen

| ID       | Severidad | Estado    | Descripción breve                                         |
|----------|-----------|-----------|-----------------------------------------------------------|
| BUG-001  | Alta      | Activo    | `problem_user` — imágenes de productos incorrectas        |
| BUG-002  | Alta      | Activo    | `problem_user` — botones "Add to Cart" no funcionan       |
| BUG-003  | Media     | Activo    | Carrito no se reinicia tras completar la compra           |
| BUG-004  | Media     | Activo    | Sin validación en tiempo real en formulario de Checkout   |
| BUG-005  | Baja      | Activo    | `locked_out_user` bloquea sin mensaje descriptivo al usuario |
| BUG-006  | Baja      | Activo    | `performance_glitch_user` — latencia excesiva en login    |

---

## Detalle de Bugs

---

### BUG-001 — Imágenes de productos incorrectas para `problem_user`

| Campo        | Detalle                                                    |
|--------------|------------------------------------------------------------|
| **ID**       | BUG-001                                                    |
| **Severidad**| Alta                                                       |
| **Prioridad**| Alta                                                       |
| **Módulo**   | Inventario / Catálogo de productos                         |

**Pasos para reproducir:**
1. Navegar a `https://www.saucedemo.com/v1/`
2. Iniciar sesión con usuario `problem_user` y contraseña `secret_sauce`
3. Observar las imágenes de los productos en el catálogo

**Resultado actual:**  
Todos los productos muestran la misma imagen (fotografía de un Labrador Retriever), sin importar qué producto sea.

**Resultado esperado:**  
Cada producto debe mostrar su imagen única y representativa.

**Impacto:**  
El usuario no puede distinguir visualmente los productos, lo que impide una experiencia de compra normal.

---

### BUG-002 — Botones "Add to Cart" no funcionan para `problem_user`

| Campo        | Detalle                                          |
|--------------|--------------------------------------------------|
| **ID**       | BUG-002                                          |
| **Severidad**| Alta                                             |
| **Prioridad**| Alta                                             |
| **Módulo**   | Inventario / Carrito de compras                  |

**Pasos para reproducir:**
1. Iniciar sesión con `problem_user` / `secret_sauce`
2. Intentar hacer clic en "ADD TO CART" en algunos productos

**Resultado actual:**  
El clic no produce ningún efecto en algunos artículos; el contador del carrito no se actualiza.

**Resultado esperado:**  
Al hacer clic en "ADD TO CART", el producto debe añadirse al carrito y el contador debe incrementarse.

**Impacto:**  
El usuario `problem_user` no puede completar una compra con todos los productos, bloqueando el flujo de negocio.

---

### BUG-003 — El carrito no se limpia después de completar una compra

| Campo        | Detalle                                              |
|--------------|------------------------------------------------------|
| **ID**       | BUG-003                                              |
| **Severidad**| Media                                                |
| **Prioridad**| Media                                                |
| **Módulo**   | Checkout / Post-compra                               |

**Pasos para reproducir:**
1. Iniciar sesión con `standard_user`
2. Agregar uno o más artículos al carrito
3. Completar el proceso de checkout hasta la página de confirmación
4. Hacer clic en "BACK HOME"
5. Observar el badge del carrito en la página de inventario

**Resultado actual:**  
El badge del carrito puede seguir mostrando ítems previamente agregados, sugiriendo que el estado del carrito no se reinicia correctamente tras la compra.

**Resultado esperado:**  
Después de completar una compra, el carrito debe estar vacío (badge en `0` o ausente).

**Impacto:**  
Confusión para el usuario al creer que tiene productos pendientes de comprar.

---

### BUG-004 — Sin validación en tiempo real en el formulario de Checkout

| Campo        | Detalle                                                    |
|--------------|------------------------------------------------------------|
| **ID**       | BUG-004                                                    |
| **Severidad**| Media                                                      |
| **Prioridad**| Baja                                                       |
| **Módulo**   | Checkout / Paso 1 — Información del comprador              |

**Pasos para reproducir:**
1. Iniciar sesión y agregar un artículo al carrito
2. Ir al checkout
3. Dejar los campos vacíos e intentar hacer clic en "CONTINUE"

**Resultado actual:**  
La validación solo se dispara al presionar "CONTINUE". No existe indicación visual (ej. borde rojo, mensaje inline) mientras el usuario escribe o cuando el campo pierde foco.

**Resultado esperado:**  
Validación en tiempo real con retroalimentación visual al usuario antes de enviar el formulario.

**Impacto:**  
Experiencia de usuario degradada (UX). El error no se detecta hasta intentar continuar.

---

### BUG-005 — Mensaje de error genérico para `locked_out_user`

| Campo        | Detalle                                                   |
|--------------|-----------------------------------------------------------|
| **ID**       | BUG-005                                                   |
| **Severidad**| Baja                                                      |
| **Prioridad**| Baja                                                      |
| **Módulo**   | Login / Autenticación                                     |

**Pasos para reproducir:**
1. Intentar iniciar sesión con `locked_out_user` / `secret_sauce`

**Resultado actual:**  
Se muestra: `"Epic saddle bag! This user has been locked out."` — mensaje informal que no explica al usuario cómo proceder.

**Resultado esperado:**  
Un mensaje claro del tipo: `"Su cuenta está bloqueada. Contacte al administrador."` con información de soporte.

**Impacto:**  
Confusión en usuarios reales que no entenden por qué no pueden acceder ni qué acción tomar.

---

### BUG-006 — Latencia excesiva en el login de `performance_glitch_user`

| Campo        | Detalle                                              |
|--------------|------------------------------------------------------|
| **ID**       | BUG-006                                              |
| **Severidad**| Baja                                                 |
| **Prioridad**| Baja                                                 |
| **Módulo**   | Login / Rendimiento                                  |

**Pasos para reproducir:**
1. Iniciar sesión con `performance_glitch_user` / `secret_sauce`
2. Observar el tiempo de respuesta del login

**Resultado actual:**  
El login tarda varios segundos (aprox. 5 s o más) antes de redirigir al inventario.

**Resultado esperado:**  
El login debe completarse en menos de 2 segundos bajo condiciones normales de red.

**Impacto:**  
En pruebas automatizadas puede generar falsos negativos si los timeouts son insuficientes. En producción, degrada la experiencia del usuario.

---

## Observaciones Generales de la Automatización

- Los 3 escenarios automatizados (`CA1`, `CA2`, `CA3`) pasan de forma **estable** con el usuario `standard_user`.
- Se recomienda agregar tests negativos usando `locked_out_user` y `problem_user` para documentar y cubrir los bugs listados.
- La automatización con `performance_glitch_user` requiere ajustar el timeout de WebDriver a **≥ 10 segundos** para evitar falsos fallos.
