package com.ptit.generalpractice.entity;

import java.util.UUID;

public class Order {
    private String address;
    private String voucherCode;

    public Order() {
    }

    public Order(String address, String voucherCode) {
        this.address = address;
        this.voucherCode = voucherCode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getVoucherCode() {
        return voucherCode;
    }

    public void setVoucherCode(String voucherCode) {
        this.voucherCode = voucherCode;
    }

    @Override
    public String toString() {
        return "Order{" +
                "address='" + address + '\'' +
                ", voucherCode='" + voucherCode + '\'' +
                '}';
    }
}
