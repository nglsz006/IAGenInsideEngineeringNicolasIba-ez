package eci.edu.byteProgramming.ejercicio.paper.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PaymentObserverTest {

    static class TestObserver implements PaymentObserver {
        int successCount = 0;
        int failureCount = 0;

        @Override
        public void onPaymentSuccess(PaymentMethod payment, String customerName,
                                     String customerEmail, String productId) {
            successCount++;
        }

        @Override
        public void onPaymentFailed(PaymentMethod payment, String customerEmail) {
            failureCount++;
        }
    }

    @Test
    void testObserverIsNotifiedOnSuccess() {
        ECIPayment eciPayment = new ECIPayment();
        TestObserver observer = new TestObserver();
        eciPayment.addObserver(observer);

        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        eciPayment.processPayment(factory, 100.0, "C001", "Test", "John", "john@example.com", "PRODUCT1");

        assertEquals(1, observer.successCount);
        assertEquals(0, observer.failureCount);
    }

    @Test
    void testObserverIsNotifiedOnFailure() {
        ECIPayment eciPayment = new ECIPayment();
        TestObserver observer = new TestObserver();
        eciPayment.addObserver(observer);

        PaypalPaymentFactory factory = new PaypalPaymentFactory("invalidemail", "valid-token-123");
        eciPayment.processPayment(factory, 100.0, "C001", "Test", "John", "john@example.com", "PRODUCT1");

        assertEquals(0, observer.successCount);
        assertEquals(1, observer.failureCount);
    }

    @Test
    void testMultipleObserversAreNotified() {
        ECIPayment eciPayment = new ECIPayment();
        TestObserver observer1 = new TestObserver();
        TestObserver observer2 = new TestObserver();
        eciPayment.addObserver(observer1);
        eciPayment.addObserver(observer2);

        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        eciPayment.processPayment(factory, 100.0, "C001", "Test", "John", "john@example.com", "PRODUCT1");

        assertEquals(1, observer1.successCount);
        assertEquals(1, observer2.successCount);
    }

    @Test
    void testRemoveObserverStopsNotification() {
        ECIPayment eciPayment = new ECIPayment();
        TestObserver observer = new TestObserver();
        eciPayment.addObserver(observer);
        eciPayment.removeObserver(observer);

        PaypalPaymentFactory factory = new PaypalPaymentFactory("test@example.com", "valid-token-123");
        eciPayment.processPayment(factory, 100.0, "C001", "Test", "John", "john@example.com", "PRODUCT1");

        assertEquals(0, observer.successCount);
        assertEquals(0, observer.failureCount);
    }
}
