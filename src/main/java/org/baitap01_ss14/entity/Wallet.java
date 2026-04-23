package org.baitap01_ss14.entity;

import org.hibernate.annotations.Table;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
@Table(name = "wallet")
public class Wallet {
    @Id
    private Long id;

    private double balance;

    public double getBalance() {
        return 0;
    }

    // getter setter
}