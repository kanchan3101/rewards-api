package com.example.rewards_api.dto.response;

import java.util.List;

public class CustomerRewardResponseDTO {

    private Long customerId;

    private String customerName;

    private List<MonthlyRewardDTO> monthlyRewards;

    private int totalRewards;

    public CustomerRewardResponseDTO() {
    }

    public CustomerRewardResponseDTO(
            Long customerId,
            String customerName,
            List<MonthlyRewardDTO> monthlyRewards,
            int totalRewards) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.monthlyRewards = monthlyRewards;
        this.totalRewards = totalRewards;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<MonthlyRewardDTO> getMonthlyRewards() {
        return monthlyRewards;
    }

    public void setMonthlyRewards(
            List<MonthlyRewardDTO> monthlyRewards) {

        this.monthlyRewards = monthlyRewards;
    }

    public int getTotalRewards() {
        return totalRewards;
    }

    public void setTotalRewards(int totalRewards) {
        this.totalRewards = totalRewards;
    }
}