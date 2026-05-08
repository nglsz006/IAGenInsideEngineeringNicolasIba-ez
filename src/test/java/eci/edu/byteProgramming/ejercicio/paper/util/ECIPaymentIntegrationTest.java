package eci.edu.byteProgramming.ejercicio.paper.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ECIPaymentIntegrationTest {

    @Test
    void testFullPaypalPaymentFlowSuccess() {
        ECIPayment eciPayment = new ECIPayment();
        Inventory inventory = new Inventory();
        Facturation facturation = new Facturation();
        Notification notification = new Notification();
        eciPayment.addObserver(new PaymentEventObserver(inventory, facturation, notification));

        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        boolean result = eciPayment.processPayment(
                factory, 100.0, "C001", "Test Purchase", "John Doe", "john@example.com", "LAPTOP001");

        assertTrue(result);
    }

    @Test
    void testFullCreditCardPaymentFlowFailure() {
        ECIPayment eciPayment = new ECIPayment();

        CreditCardPaymentFactory factory = new CreditCardPaymentFactory(
                "12345", "John Doe", "12/26", "123", "123 Main St");
        boolean result = eciPayment.processPayment(
                factory, 100.0, "C001", "Test Purchase", "John Doe", "john@example.com", "LAPTOP001");

        assertFalse(result);
    }

    @Test
    void testInventoryIsDiscountedAfterSuccessfulPayment() {
        Inventory inventory = new Inventory();
        int initialStock = inventory.getStock("LAPTOP001");

        ECIPayment eciPayment = new ECIPayment();
        Facturation facturation = new Facturation();
        Notification notification = new Notification();
        eciPayment.addObserver(new PaymentEventObserver(inventory, facturation, notification));

        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        eciPayment.processPayment(
                factory, 100.0, "C001", "Test Purchase", "John Doe", "john@example.com", "LAPTOP001");

        assertEquals(initialStock - 1, inventory.getStock("LAPTOP001"));
    }
}
