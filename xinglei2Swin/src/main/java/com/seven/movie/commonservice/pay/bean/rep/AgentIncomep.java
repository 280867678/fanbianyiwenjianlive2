package com.seven.movie.commonservice.pay.bean.rep;

public class AgentIncomep {
    private int monthLevelFour;
    private int monthLevelOne;
    private int monthLevelThree;
    private int monthLevelTwo;
    private String monthTotalIncome;
    private String monthTotalSettlement;
    private String totalIncome;
    private String totalSettlement;
    private Long transferMoneyStandard;
    private String unusedIncome;
    private String yesterdayIncome;

    public Long getTransferMoneyStandard() {
        return this.transferMoneyStandard;
    }

    public void setTransferMoneyStandard(Long l) {
        this.transferMoneyStandard = l;
    }

    public int getMonthLevelFour() {
        return this.monthLevelFour;
    }

    public void setMonthLevelFour(int i) {
        this.monthLevelFour = i;
    }

    public int getMonthLevelOne() {
        return this.monthLevelOne;
    }

    public void setMonthLevelOne(int i) {
        this.monthLevelOne = i;
    }

    public int getMonthLevelThree() {
        return this.monthLevelThree;
    }

    public void setMonthLevelThree(int i) {
        this.monthLevelThree = i;
    }

    public int getMonthLevelTwo() {
        return this.monthLevelTwo;
    }

    public void setMonthLevelTwo(int i) {
        this.monthLevelTwo = i;
    }

    public String getMonthTotalIncome() {
        return this.monthTotalIncome;
    }

    public void setMonthTotalIncome(String str) {
        this.monthTotalIncome = str;
    }

    public String getMonthTotalSettlement() {
        return this.monthTotalSettlement;
    }

    public void setMonthTotalSettlement(String str) {
        this.monthTotalSettlement = str;
    }

    public String getTotalIncome() {
        return this.totalIncome;
    }

    public void setTotalIncome(String str) {
        this.totalIncome = str;
    }

    public String getTotalSettlement() {
        return this.totalSettlement;
    }

    public void setTotalSettlement(String str) {
        this.totalSettlement = str;
    }

    public String getUnusedIncome() {
        return this.unusedIncome;
    }

    public void setUnusedIncome(String str) {
        this.unusedIncome = str;
    }

    public String getYesterdayIncome() {
        return this.yesterdayIncome;
    }

    public void setYesterdayIncome(String str) {
        this.yesterdayIncome = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AgentIncomep{monthLevelFour=");
        stringBuilder.append(this.monthLevelFour);
        stringBuilder.append(", monthLevelOne=");
        stringBuilder.append(this.monthLevelOne);
        stringBuilder.append(", monthLevelThree=");
        stringBuilder.append(this.monthLevelThree);
        stringBuilder.append(", monthLevelTwo=");
        stringBuilder.append(this.monthLevelTwo);
        stringBuilder.append(", monthTotalIncome='");
        stringBuilder.append(this.monthTotalIncome);
        stringBuilder.append('\'');
        stringBuilder.append(", monthTotalSettlement='");
        stringBuilder.append(this.monthTotalSettlement);
        stringBuilder.append('\'');
        stringBuilder.append(", totalIncome='");
        stringBuilder.append(this.totalIncome);
        stringBuilder.append('\'');
        stringBuilder.append(", totalSettlement='");
        stringBuilder.append(this.totalSettlement);
        stringBuilder.append('\'');
        stringBuilder.append(", unusedIncome='");
        stringBuilder.append(this.unusedIncome);
        stringBuilder.append('\'');
        stringBuilder.append(", yesterdayIncome='");
        stringBuilder.append(this.yesterdayIncome);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
