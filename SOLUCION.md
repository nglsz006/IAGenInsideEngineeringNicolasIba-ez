# Patrones
## Abstract Factory
esto permite agregar los pagos de PSE, PagoEfectivo, etc. Encapsula tanto la creación como la validacion

## observer
Permite agregar AuditModule, LoyaltyModule, etc. sin modificar ECIPayment.

# ¿Que falta?
hace falta la interfaz de paymentFactory que constituye una parte central del uso del patron previaente mencionado
# Validar Diagrama
CreditCardFactory implements PaymentMethod → cambiar a: también implements PaymentFactory ó hacerla una clase separada
Lo más correcto según el patrón: crear clases factory separadas (CreditCardPaymentFactory, PaypalPaymentFactory, CryptoPaymentFactory) que implementen PaymentFactory y dentro creen los PaymentMethod correspondientes.

# Errores 
Error 1 — PaymentFactory inexistente (ERROR DE COMPILACIÓN)
Archivo: ECIPayment.java — línea 21 <br>
Error 2 — Import incorrecto en PaymentEventObserver (ERROR DE COMPILACIÓN)
Archivo: PaymentEventObserver.java — línea 3 <br>
Error 3 — Parámetro mal nombrado en constructor de PaymentMethod (BUG LÓGICO)
Archivo: PaymentMethod.java — líneas 14-16 <br>
Error 4 — Auto-asignación de token en CryptoFactory (BUG LÓGICO)
Archivo: CryptoFactory.java — línea 15 <br>


# prompts
ejercicio2 (perdi el prompt del ejercicio1)

1: En el proyecto existente, dentro del paquete
eci.edu.byteProgramming.ejercicio.paper.util
crea el archivo PaymentFactory.java con:

public interface PaymentFactory {
PaymentMethod createPaymentMethod(double amount, String customerId, String description);
}

Luego crea tres clases concretas que implementen esta interfaz en el mismo paquete:

1. CreditCardPaymentFactory implements PaymentFactory:
    - Atributos privados: number, name, expirationDate, cvv, address (todos String)
    - Constructor que recibe esos 5 atributos
    - createPaymentMethod(...) retorna new CreditCardFactory(amount, customerId, description,
      number, name, expirationDate, cvv, address)

2. PaypalPaymentFactory implements PaymentFactory:
    - Atributos privados: email, authToken (String)
    - Constructor que recibe email, authToken
    - createPaymentMethod(...) retorna new PaypalFactory(amount, customerId, description, email, authToken)

3. CryptoPaymentFactory implements PaymentFactory:
    - Atributos privados: walletAddress, cryptoType (String), walletBalance (double)
    - Constructor que recibe walletAddress, cryptoType, walletBalance
    - createPaymentMethod(...) retorna new CryptoFactory(amount, customerId, description,
      walletAddress, cryptoType, walletBalance)

Después ejecuta: mvn compile -q
El error de "cannot find symbol PaymentFactory" debe desaparecer. <br>

2: Corrige los siguientes bugs en el código existente:

--- Bug 1: PaymentMethod.java ---
En el constructor de PaymentMethod el segundo parámetro se llama "transactionID"
pero debería llamarse "customerID" para que this.customerID = customerID funcione.
Cambia la firma a:
public PaymentMethod(double amount, String customerID, String description)

También añade los siguientes métodos que faltan según el diseño:
public boolean isPaymentCompleted() { return status == PaymentStatus.COMPLETED; }
public String getCurrency() { return currency; }

--- Bug 2: CryptoFactory.java ---
El constructor no recibe "token" como parámetro, por eso this.token = token
se asigna a sí mismo (null). Elimina el campo token y la línea "this.token = token"
del constructor. Si quieres conservar token, agrégalo como parámetro del constructor:
public CryptoFactory(double amount, String customerId, String description,
String walletAddress, String cryptoType, double walletBalance)
y quita la línea problemática.

Después ejecuta: mvn compile -q <br>
3: En el archivo PaymentEventObserver.java hay un import incorrecto:
import javax.management.Notification;   ← ELIMINAR esta línea

La clase Notification que se necesita es la del mismo paquete del proyecto
(eci.edu.byteProgramming.ejercicio.paper.util.Notification), no la del JDK.
Al estar en el mismo paquete, no necesita import explícito.

Elimina esa línea de import y verifica que los métodos usados
(sendConfirmationEmail, sendFailureNotification) coincidan con
los definidos en la clase Notification del proyecto.

Después ejecuta: mvn compile -q
El proyecto debe compilar completamente sin errores. <br>
4: Crea los siguientes archivos de test en
src/test/java/eci/edu/byteProgramming/ejercicio/paper/util/

--- Archivo 1: PaymentFactoryTest.java ---
Tests para el patrón Abstract Factory:

1. testCreditCardFactoryCreatesCorrectPaymentMethod()
    - CreditCardPaymentFactory crea un CreditCardFactory
    - getPaymentMethod() retorna "CREDIT_CARD"

2. testPaypalFactoryCreatesCorrectPaymentMethod()
    - PaypalPaymentFactory crea un PaypalFactory
    - getPaymentMethod() retorna "PAYPAL"

3. testCryptoFactoryCreatesCorrectPaymentMethod()
    - CryptoPaymentFactory crea un CryptoFactory
    - getPaymentMethod() retorna "CRYPTOCURRENCY"

4. testFactoryCreatesPaymentWithCorrectAmount()
    - Cualquier factory: createPaymentMethod(500.0, "C001", "Test") → getAmount() == 500.0

5. testFactoryCreatesPaymentWithCorrectCustomerId()
    - createPaymentMethod(100.0, "CUST-99", "desc") → getCustomerId() == "CUST-99"

6. testPaymentInitialStatusIsPending()
    - Método creado por cualquier factory → getStatus() == PaymentStatus.PENDING

--- Archivo 2: PaymentObserverTest.java ---
Tests para el patrón Observer:

Usa Mockito si está disponible, o crea una implementación stub de PaymentObserver.

1. testObserverIsNotifiedOnSuccess()
    - Crear ECIPayment, agregar un PaymentObserver stub que registre llamadas
    - Usar PaypalPaymentFactory con credenciales válidas
    - Verificar que onPaymentSuccess fue invocado

2. testObserverIsNotifiedOnFailure()
    - PaypalPaymentFactory con email inválido (sin @) → processPayment falla
    - Verificar que onPaymentFailed fue invocado

3. testMultipleObserversAreNotified()
    - Registrar 2 observers, procesar pago exitoso
    - Ambos observers reciben onPaymentSuccess

4. testRemoveObserverStopsNotification()
    - Agregar observer, luego removeObserver
    - Procesar pago → observer NO es notificado

--- Archivo 3: PaymentMethodTest.java ---

1. testGetCustomerIdReturnsCorrectValue()
    - Crear CreditCardFactory con customerId="TEST123"
    - getCustomerId() == "TEST123"  (verifica que el bug del constructor esté corregido)

2. testIsPaymentCompletedFalseWhenPending()
    - Nuevo PaymentMethod → isPaymentCompleted() == false

3. testGetCurrencyReturnsUSD()
    - getCurrency() == "USD"

4. testTransactionIdIsGenerated()
    - getTransactionId() != null && !getTransactionId().isEmpty()

5. testCreditCardValidationFailsWithShortNumber()
    - Crear CreditCardFactory con número de 5 dígitos
    - validatePaymentMethod() == false

6. testPaypalValidationFailsWithInvalidEmail()
    - PaypalFactory con email sin "@" → validatePaymentMethod() == false

7. testCryptoValidationFailsWithShortWalletAddress()
    - CryptoFactory con walletAddress de 10 chars → validatePaymentMethod() == false

--- Archivo 4: ECIPaymentIntegrationTest.java ---

1. testFullPaypalPaymentFlowSuccess()
    - Crear ECIPayment con PaymentEventObserver
    - PaypalPaymentFactory con credenciales válidas
    - processPayment retorna true

2. testFullCreditCardPaymentFlowFailure()
    - CreditCardPaymentFactory con número de tarjeta inválido
    - processPayment retorna false

3. testInventoryIsDiscountedAfterSuccessfulPayment()
    - Crear Inventory, verificar stock antes/después de un pago exitoso

Ejecuta: mvn test
Todos los tests deben pasar. <br>
5: Ejecuta la suite completa:
mvn clean test

Si hay errores de Jacoco (cobertura < 85%):
mvn jacoco:report
Abre target/site/jacoco/index.html para ver qué clases no están cubiertas
Agrega tests para las clases con baja cobertura

Al finalizar confirma:
BUILD SUCCESS
Tests run: N, Failures: 0, Errors: 0, Skipped: 0

Luego ejecuta la aplicación:
mvn spring-boot:run
El sistema debe mostrar el flujo completo de un pago con los 3 observers activos. <br>

