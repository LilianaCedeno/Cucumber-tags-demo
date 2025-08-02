@Login @Regression
Feature: Login de usuario

  @Positive
  Scenario: Ingreso exitoso con credenciales válidas
    Given el usuario ingresa su nombre de usuario "admin"
    And su contrasena "admin123"
    Then el sistema lo deja acceder al sistema

  @Negative
  Scenario: Ingreso fallido con credenciales inválidas
    Given el usuario ingresa su nombre de usuario "admin"
    And su contrasena "incorrecto"
    Then el sistema muestra un mensaje de error


  @Login @SmokeTest @WIP
  Scenario: Ingreso con campos vacíos
    Given el usuario ingresa su nombre de usuario ""
    And su contrasena ""
    Then el sistema muestra un mensaje de campos obligatorios

