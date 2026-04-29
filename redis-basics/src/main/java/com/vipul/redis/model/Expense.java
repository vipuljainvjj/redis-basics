package com.vipul.redis.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class Expense implements Serializable {

    BigDecimal electricityBill;
    BigDecimal broadbandBill;
    BigDecimal grocery;
    BigDecimal dineout;

    public Expense (BigDecimal electricityBill, BigDecimal broadbandBill, BigDecimal grocery, BigDecimal dineout) {
        this.electricityBill = electricityBill;
        this.broadbandBill = broadbandBill;
        this.grocery = grocery;
        this.dineout = dineout;
    }

    public BigDecimal getElectricityBill() {
        return electricityBill;
    }

    public void setElectricityBill(BigDecimal electricityBill) {
        this.electricityBill = electricityBill;
    }

    public BigDecimal getBroadbandBill() {
        return broadbandBill;
    }

    public void setBroadbandBill(BigDecimal broadbandBill) {
        this.broadbandBill = broadbandBill;
    }

    public BigDecimal getGrocery() {
        return grocery;
    }

    public void setGrocery(BigDecimal grocery) {
        this.grocery = grocery;
    }

    public BigDecimal getDineout() {
        return dineout;
    }

    public void setDineout(BigDecimal dineout) {
        this.dineout = dineout;
    }

}
