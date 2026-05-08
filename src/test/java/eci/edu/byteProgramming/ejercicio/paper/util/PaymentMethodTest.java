package eci.edu.byteProgramming.ejercicio.paper.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentMethodTest {

    @Test
    void testGetCustomerIdReturnsCorrectValue() {
        CreditCardFactory cc = new CreditCardFactory(
                100.0, "TEST123", "Test",
                "4532015112830366", "John Doe", "12/26", "123", "123 Main St");
        assertEquals("TEST123", cc.getCustomerId());
    }

    @Test
    void testIsPaymentCompletedFalseWhenPending() {
        PaypalFactory pp = new PaypalFactory(100.0, "C001", "Test", "test@example.com", "valid-token-123");
        assertFalse(pp.isPaymentCompleted());
    }

    @Test
    void testGetCurrencyReturnsUSD() {
        PaypalFactory pp = new PaypalFactory(100.0, "C001", "Test", "test@example.com", "valid-token-123");
        assertEquals("USD", pp.getCurrency());
    }

    @Test
    void testTransactionIdIsGenerated() {
        PaypalFactory pp = new PaypalFactory(100.0, "C001", "Test", "test@example.com", "valid-token-123");
        assertNotNull(pp.getTransactionId());
        assertFalse(pp.getTransactionId().isEmpty());
    }

    @Test
    void testCreditCardValidationFailsWithShortNumber() {
        CreditCardFactory cc = new CreditCardFactory(
                100.0, "C001", "Test",
                "12345", "John Doe", "12/26", "123", "123 Main St");
        assertFalse(cc.validatePaymentMethod());
    }

    @Test
    void testPaypalValidationFailsWithInvalidEmail() {
        PaypalFactory pp = new PaypalFactory(100.0, "C001", "Test", "invalidemail", "valid-token-123");
        assertFalse(pp.validatePaymentMethod());
    }

    @Test
    void testCryptoValidationFailsWithShortWalletAddress() {
        CryptoFactory cf = new CryptoFactory(100.0, "C001", "Test", "shortaddr", "BTC", 1.0);
        assertFalse(cf.validatePaymentMethod());
    }
}
