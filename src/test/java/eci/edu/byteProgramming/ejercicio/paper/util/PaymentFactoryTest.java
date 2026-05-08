package eci.edu.byteProgramming.ejercicio.paper.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentFactoryTest {

    @Test
    void testCreditCardFactoryCreatesCorrectPaymentMethod() {
        CreditCardPaymentFactory factory = new CreditCardPaymentFactory(
                "4532015112830366", "John Doe", "12/26", "123", "123 Main St");
        PaymentMethod pm = factory.createPaymentMethod(100.0, "C001", "Test");
        assertInstanceOf(CreditCardFactory.class, pm);
        assertEquals("CREDIT_CARD", pm.getPaymentMethod());
    }

    @Test
    void testPaypalFactoryCreatesCorrectPaymentMethod() {
        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        PaymentMethod pm = factory.createPaymentMethod(100.0, "C001", "Test");
        assertInstanceOf(PaypalFactory.class, pm);
        assertEquals("PAYPAL", pm.getPaymentMethod());
    }

    @Test
    void testCryptoFactoryCreatesCorrectPaymentMethod() {
        CryptoPaymentFactory factory = new CryptoPaymentFactory(
                "1A1zP1eP5QGefi2DMPTfTL5SLmv7Divf", "BTC", 1.0);
        PaymentMethod pm = factory.createPaymentMethod(0.001, "C001", "Test");
        assertInstanceOf(CryptoFactory.class, pm);
        assertEquals("CRYPTOCURRENCY", pm.getPaymentMethod());
    }

    @Test
    void testFactoryCreatesPaymentWithCorrectAmount() {
        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        PaymentMethod pm = factory.createPaymentMethod(500.0, "C001", "Test");
        assertEquals(500.0, pm.getAmount());
    }

    @Test
    void testFactoryCreatesPaymentWithCorrectCustomerId() {
        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        PaymentMethod pm = factory.createPaymentMethod(100.0, "CUST-99", "desc");
        assertEquals("CUST-99", pm.getCustomerId());
    }

    @Test
    void testPaymentInitialStatusIsPending() {
        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        PaymentMethod pm = factory.createPaymentMethod(100.0, "C001", "Test");
        assertEquals(PaymentStatus.PENDING, pm.getStatus());
    }
}
