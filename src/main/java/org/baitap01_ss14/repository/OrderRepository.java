package org.baitap01_ss14.repository;

import com.mysql.cj.Session;
import org.baitap01_ss14.entity.Order;

public class OrderRepository {
    public Order findById(Session session, Long id) {
        return session.get(Order.class, id);
    }

    public void update(Session session, Order order) {
        session.update(order);
    }
}