package org.baitap01_ss14.repository;

import com.mysql.cj.Session;
import org.baitap01_ss14.entity.Wallet;

public class WalletRepository {
    public Wallet findById(Session session, Long id) {
        return session.get(Wallet.class, id);
    }

    public void update(Session session, Wallet wallet) {
        session.update(wallet);
    }
}