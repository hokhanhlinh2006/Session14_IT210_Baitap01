package org.baitap01_ss14.service;

import com.mysql.cj.Session;
import org.baitap01_ss14.config.HibernateUtils;
import org.baitap01_ss14.entity.Order;
import org.baitap01_ss14.entity.Wallet;

import javax.transaction.Transaction;

public class PaymentService {

    public void processPayment(Long orderId, Long walletId, double totalAmount) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Order order = session.get(Order.class, orderId);
            Wallet wallet = session.get(Wallet.class, walletId);

            if (wallet.getBalance() < totalAmount) {
                throw new RuntimeException("Không đủ tiền!");
            }

            wallet.setBalance(wallet.getBalance() - totalAmount);
            session.update(wallet);

            order.setStatus("PAID");
            session.update(order);

            tx.commit();

            System.out.println("Thanh toán thành công!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}