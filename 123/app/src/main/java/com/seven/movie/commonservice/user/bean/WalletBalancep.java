package com.seven.movie.commonservice.user.bean;

/* loaded from: classes10.dex */
public class WalletBalancep {
    private int agentNumber;
    private double settlement;
    private double walletBalance;
    private double yesterdaySettlement;

    public double getYesterdaySettlement() {
        return this.yesterdaySettlement;
    }

    public void setYesterdaySettlement(double d) {
        this.yesterdaySettlement = d;
    }

    public double getSettlement() {
        return this.settlement;
    }

    public void setSettlement(double d) {
        this.settlement = d;
    }

    public int getAgentNumber() {
        return this.agentNumber;
    }

    public void setAgentNumber(int i) {
        this.agentNumber = i;
    }

    public double getWalletBalance() {
        return this.walletBalance;
    }

    public void setWalletBalance(double d) {
        this.walletBalance = d;
    }
}
