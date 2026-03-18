@regresion
Feature: Compra en Tienda Online
Como automatizador de pruebas
Quiero validar la funcionalidad de compra
Para asegurar que la tienda funciona correctamente

@exitoso
Scenario: Compra exitosa con credenciales válidas
Given estoy en la página de la tienda
And me logueo con mi usuario "test@email.com" y clave "Test12345"
When navego a la categoria "Clothes" y subcategoria "Men"
And agrego 2 unidades del primer producto al carrito
Then valido en el popup la confirmación del producto agregado
And valido en el popup que el monto total sea calculado correctamente
When finalizo la compra
Then valido el titulo de la pagina del carrito
And vuelvo a validar el calculo de precios en el carrito

@invalido-login
Scenario: Intento de login con credenciales inválidas
Given estoy en la página de la tienda
When me logueo con mi usuario "invalido@email.com" y clave "WrongPass"
Then valido que se muestre un mensaje de error de autenticación

@categoria-invalida
Scenario: Navegación a categoría inexistente
Given estoy en la página de la tienda
And me logueo con mi usuario "test@email.com" y clave "Test12345"
When navego a la categoria "Autos" y subcategoria "Deportivos"
Then valido que se muestre un mensaje de categoría no encontrada