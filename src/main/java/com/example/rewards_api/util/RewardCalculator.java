package com.example.rewards_api.util;

import com.example.rewards_api.constants.RewardConstants;

public class RewardCalculator {

    private RewardCalculator() {
    }

    public static int calculate(double amount) {

        int points = 0;

        if (amount > RewardConstants.SECOND_LIMIT) {

            points +=
                    (amount - RewardConstants.SECOND_LIMIT)
                            * RewardConstants.MULTIPLIER;

            points +=
                    RewardConstants.SECOND_LIMIT
                            - RewardConstants.FIRST_LIMIT;

        } else if (amount >
                RewardConstants.FIRST_LIMIT) {

            points +=
                    amount -
                            RewardConstants.FIRST_LIMIT;
        }

        return points;
    }
}
