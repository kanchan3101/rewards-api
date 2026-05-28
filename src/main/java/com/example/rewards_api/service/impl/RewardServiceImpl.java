package com.example.rewards_api.service.impl;

import com.example.rewards_api.dto.response.CustomerRewardResponseDTO;
import com.example.rewards_api.dto.response.MonthlyRewardDTO;
import com.example.rewards_api.entity.Transaction;
import com.example.rewards_api.repository.TransactionRepository;
import com.example.rewards_api.service.RewardService;
import com.example.rewards_api.util.RewardCalculator;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RewardServiceImpl
        implements RewardService {

    private final TransactionRepository repository;

    public RewardServiceImpl(
            TransactionRepository repository) {

        this.repository = repository;
    }

    @Override
    public List<CustomerRewardResponseDTO>
    getRewards() {

        List<Transaction> transactions =
                repository.findAll();

        return calculateRewards(transactions);
    }

    @Override
    public List<CustomerRewardResponseDTO>
    getRewardsByDateRange(
            String startDate,
            String endDate) {

        List<Transaction> transactions =
                repository.findByTransactionDateBetween(
                        LocalDate.parse(startDate),
                        LocalDate.parse(endDate)
                );

        return calculateRewards(transactions);
    }

    private List<CustomerRewardResponseDTO>
    calculateRewards(
            List<Transaction> transactions) {

        Map<Long, List<Transaction>> customerMap =
                transactions.stream()
                        .collect(Collectors.groupingBy(
                                Transaction::getCustomerId
                        ));

        List<CustomerRewardResponseDTO> response =
                new ArrayList<>();

        for (Map.Entry<Long,
                List<Transaction>> entry
                : customerMap.entrySet()) {

            List<Transaction> customerTransactions =
                    entry.getValue();

            Map<Month, Integer> monthlyMap =
                    new HashMap<>();

            int totalRewards = 0;

            for (Transaction transaction
                    : customerTransactions) {

                int reward =
                        RewardCalculator.calculate(
                                transaction.getAmount()
                        );

                Month month =
                        transaction.getTransactionDate()
                                .getMonth();

                monthlyMap.put(
                        month,
                        monthlyMap.getOrDefault(
                                month,
                                0
                        ) + reward
                );

                totalRewards += reward;
            }

            List<MonthlyRewardDTO> monthlyRewards =
                    monthlyMap.entrySet()
                            .stream()
                            .map(e ->
                                    new MonthlyRewardDTO(
                                            e.getKey().toString(),
                                            e.getValue()
                                    )
                            )
                            .collect(Collectors.toList());

            response.add(
                    new CustomerRewardResponseDTO(
                            entry.getKey(),
                            customerTransactions.get(0)
                                    .getCustomerName(),
                            monthlyRewards,
                            totalRewards
                    )
            );
        }

        return response;
    }
}
