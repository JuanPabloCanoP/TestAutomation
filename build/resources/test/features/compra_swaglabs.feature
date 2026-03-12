#language: es

Característica: Compra en SwagLabs
  Como cliente de SwagLabs
  Necesito explorar la página y los artículos
  Para poder realizar una compra

  Antecedentes:
    Dado que el usuario "standard_user" inicia sesión en SwagLabs

  @CA1
  Escenario: CA1 - Seleccionar un artículo y completar una compra
    Cuando el usuario agrega "Sauce Labs Backpack" al carrito
    Y el usuario navega al carrito de compras
    Y el usuario completa el checkout con nombre "John" apellido "Doe" y código postal "12345"
    Entonces la compra debe completarse exitosamente

  @CA2
  Escenario: CA2 - Validar precio y descripción de un artículo
    Cuando el precio de "Sauce Labs Backpack" debe ser "$29.99"
    Entonces la descripción de "Sauce Labs Backpack" debe contener "carry.allTheThings()"

  @CA3
  Escenario: CA3 - Seleccionar múltiples artículos y completar una compra
    Cuando el usuario agrega los siguientes artículos al carrito:
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    Y el usuario navega al carrito de compras
    Y el usuario completa el checkout con nombre "Jane" apellido "Smith" y código postal "54321"
    Entonces la compra debe completarse exitosamente
