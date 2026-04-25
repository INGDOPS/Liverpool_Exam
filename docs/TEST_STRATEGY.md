# Estrategia de Pruebas - Examen Técnico QA Automation Liverpool

## Objetivo
Automatizar el flujo solicitado para la página de Liverpool: navegar/buscar productos, agregarlos a la bolsa e iniciar el proceso de compra.

## Alcance funcional
Productos solicitados:
- Zapatos de hombre: botas y mocasines
- Perfumes
- Electrónicos: computadora Lenovo, pantalla Sony y Xbox

## Decisión técnica como QA Lead
Se eligió Selenium WebDriver con Java, TestNG y Maven porque permite:
- Automatización UI multiplataforma.
- Ejecución parametrizable por navegador.
- Integración sencilla con CI/CD.
- Separación limpia de responsabilidades mediante Page Object Model.

## Arquitectura
- `BaseTest`: controla ciclo de vida del navegador.
- `DriverFactory`: crea WebDriver según navegador/headless.
- `BasePage`: centraliza waits, clicks, escritura, scroll y JS fallback.
- `HomePage`: entrada al sitio y búsqueda.
- `SearchResultsPage`: validación de resultados y selección de producto.
- `ProductDetailPage`: selección de talla si aplica y agregado a bolsa.
- `BagPage`: validación de bolsa e inicio de compra.
- `CheckoutPage`: validación de transición a checkout/login/pago.

## Casos funcionales
1. Buscar botas hombre y agregar a bolsa.
2. Buscar mocasines hombre y agregar a bolsa.
3. Buscar perfumes y agregar a bolsa.
4. Buscar computadora Lenovo y agregar a bolsa.
5. Buscar pantalla Sony y agregar a bolsa.
6. Buscar Xbox y agregar a bolsa.
7. Agregar producto e iniciar flujo “Comprar ahora”.

## Casos negativos
1. Búsqueda de producto inexistente.
2. Bolsa vacía sin productos.
3. Producto sin disponibilidad o sin talla seleccionada.

## Edge cases
1. Búsqueda con caracteres especiales.
2. Producto con talla obligatoria.
3. Cookies, popups o overlays bloqueando acciones.
4. Cambio de DOM o carga lenta en catálogo.
5. Producto sin stock o promoción dinámica.

## Riesgos
- Sitio productivo con datos dinámicos: productos, inventario y precios pueden cambiar.
- Captchas, login obligatorio o antifraude pueden bloquear automatización.
- Selectores CSS pueden cambiar por despliegues frontend.
- El checkout real no debe finalizar compra; solo se valida inicio del flujo.
- En ambientes productivos se recomienda usar cuentas y datos de prueba controlados.

## Mejoras recomendadas
- Ejecutar en un ambiente QA/staging con datos controlados.
- Agregar Allure o Extent Reports.
- Agregar ejecución paralela por suite.
- Agregar capa de test data externa en JSON/Excel.
- Ejecutar smoke suite en pipeline CI/CD.
