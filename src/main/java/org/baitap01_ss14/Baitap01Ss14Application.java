package org.baitap01_ss14;

public class MainApp {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();

        service.processPayment(1L, 1L, 500.0);
    }
}