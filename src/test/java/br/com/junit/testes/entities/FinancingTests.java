package br.com.junit.testes.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FinancingTests {

    // ================= CONSTRUTOR =================

    @Test
    public void constructorShouldCreateObjectWhenDataIsValid() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        Assertions.assertEquals(100000.0, financing.getTotalAmount());
        Assertions.assertEquals(2000.0, financing.getIncome());
        Assertions.assertEquals(80, financing.getMonths());
    }

    @Test
    public void constructorShouldThrowExceptionWhenDataIsInvalid() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Financing(100000.0, 2000.0, 20);
        });
    }

    // ================= setTotalAmount =================

    @Test
    public void setTotalAmountShouldUpdateValueWhenDataIsValid() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        financing.setTotalAmount(90000.0);

        Assertions.assertEquals(90000.0, financing.getTotalAmount());
    }

    @Test
    public void setTotalAmountShouldThrowExceptionWhenDataIsInvalid() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            financing.setTotalAmount(200000.0);
        });
    }

    // ================= setIncome =================

    @Test
    public void setIncomeShouldUpdateValueWhenDataIsValid() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        financing.setIncome(3000.0);

        Assertions.assertEquals(3000.0, financing.getIncome());
    }

    @Test
    public void setIncomeShouldThrowExceptionWhenDataIsInvalid() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            financing.setIncome(1000.0);
        });
    }

    // ================= setMonths =================

    @Test
    public void setMonthsShouldUpdateValueWhenDataIsValid() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        financing.setMonths(100);

        Assertions.assertEquals(100, financing.getMonths());
    }

    @Test
    public void setMonthsShouldThrowExceptionWhenDataIsInvalid() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            financing.setMonths(10);
        });
    }

    // ================= entry =================

    @Test
    public void entryShouldCalculateCorrectly() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        Assertions.assertEquals(20000.0, financing.entry());
    }

    // ================= quota =================

    @Test
    public void quotaShouldCalculateCorrectly() {
        Financing financing = new Financing(100000.0, 2000.0, 80);

        Assertions.assertEquals(1000.0, financing.quota());
    }
}
