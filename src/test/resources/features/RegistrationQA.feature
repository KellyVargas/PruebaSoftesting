Feature: Registro en el Formulario QA

  Scenario: Registro exitoso del automatizador
    Given el automatizador tiene el navegador abierto en el formulario de registro
    When el automatizador ingresa todos los datos obligatorios
    And hace clic en el botón de registro
    Then el sistema debe mostrar un mensaje de confirmación