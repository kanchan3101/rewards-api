package com.example.rewards_api.util;

import org.junit.Assert;
import org.junit.Test;

public class RewardCalculatorTest {

    @Test
    public void shouldCalculateRewards() {

        int points =
                RewardCalculator.calculate(120);

        Assert.assertEquals(90, points);
    }
}