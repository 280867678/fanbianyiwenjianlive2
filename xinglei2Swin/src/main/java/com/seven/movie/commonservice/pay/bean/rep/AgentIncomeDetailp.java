package com.seven.movie.commonservice.pay.bean.rep;

public class AgentIncomeDetailp {
    private String date;
    private String income;
    private int personNum;
    private String settlement;

    public String getDate() {
        return this.date;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public String getIncome() {
        return this.income;
    }

    public void setIncome(String str) {
        this.income = str;
    }

    public int getPersonNum() {
        return this.personNum;
    }

    public void setPersonNum(int i) {
        this.personNum = i;
    }

    public String getSettlement() {
        return this.settlement;
    }

    public void setSettlement(String str) {
        this.settlement = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AgentIncomeDetailp{date='");
        stringBuilder.append(this.date);
        stringBuilder.append('\'');
        stringBuilder.append(", income='");
        stringBuilder.append(this.income);
        stringBuilder.append('\'');
        stringBuilder.append(", personNum=");
        stringBuilder.append(this.personNum);
        stringBuilder.append(", settlement='");
        stringBuilder.append(this.settlement);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
