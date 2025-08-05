package com.zxc.pricing;

import com.zxc.enums.Fruit;

import java.util.Map;

public interface PriceCalculator {
    double calculateTotal(Map<Fruit, Integer> fruits);
}
