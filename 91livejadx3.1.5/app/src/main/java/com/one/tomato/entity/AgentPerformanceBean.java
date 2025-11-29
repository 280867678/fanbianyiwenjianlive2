package com.one.tomato.entity;

/* loaded from: classes3.dex */
public class AgentPerformanceBean {
    private AgentLevelCfgBean agentLevelCfg;
    private double balance;
    private int childAgentPersons;
    private int childPayPersons;
    private int childPersons;
    private Object createTime;
    private int currentLevel;
    private double earnChildAmount;
    private double earnLevelAmount;
    private int id;
    private int memberId;
    private double todayEarn;
    private double totalEarn;
    private Object updateTime;
    private double yesterdayEarn;

    public AgentLevelCfgBean getAgentLevelCfg() {
        return this.agentLevelCfg;
    }

    public void setAgentLevelCfg(AgentLevelCfgBean agentLevelCfgBean) {
        this.agentLevelCfg = agentLevelCfgBean;
    }

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double d) {
        this.balance = d;
    }

    public int getChildAgentPersons() {
        return this.childAgentPersons;
    }

    public void setChildAgentPersons(int i) {
        this.childAgentPersons = i;
    }

    public int getChildPayPersons() {
        return this.childPayPersons;
    }

    public void setChildPayPersons(int i) {
        this.childPayPersons = i;
    }

    public int getChildPersons() {
        return this.childPersons;
    }

    public void setChildPersons(int i) {
        this.childPersons = i;
    }

    public Object getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(Object obj) {
        this.createTime = obj;
    }

    public int getCurrentLevel() {
        return this.currentLevel;
    }

    public void setCurrentLevel(int i) {
        this.currentLevel = i;
    }

    public double getEarnChildAmount() {
        return this.earnChildAmount;
    }

    public void setEarnChildAmount(double d) {
        this.earnChildAmount = d;
    }

    public double getEarnLevelAmount() {
        return this.earnLevelAmount;
    }

    public void setEarnLevelAmount(double d) {
        this.earnLevelAmount = d;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public double getTotalEarn() {
        return this.totalEarn;
    }

    public void setTotalEarn(double d) {
        this.totalEarn = d;
    }

    public Object getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(Object obj) {
        this.updateTime = obj;
    }

    public double getYesterdayEarn() {
        return this.yesterdayEarn;
    }

    public void setYesterdayEarn(double d) {
        this.yesterdayEarn = d;
    }

    public double getTodayEarn() {
        return this.todayEarn;
    }

    public void setTodayEarn(double d) {
        this.todayEarn = d;
    }

    /* loaded from: classes3.dex */
    public static class AgentLevelCfgBean {
        private int currentLevelRate;
        private int levelDiffRate;
        private int nextAgentAmount;
        private int nextLevelRate;
        private int nextMemberAmount;

        public int getCurrentLevelRate() {
            return this.currentLevelRate;
        }

        public void setCurrentLevelRate(int i) {
            this.currentLevelRate = i;
        }

        public int getLevelDiffRate() {
            return this.levelDiffRate;
        }

        public void setLevelDiffRate(int i) {
            this.levelDiffRate = i;
        }

        public int getNextAgentAmount() {
            return this.nextAgentAmount;
        }

        public void setNextAgentAmount(int i) {
            this.nextAgentAmount = i;
        }

        public int getNextLevelRate() {
            return this.nextLevelRate;
        }

        public void setNextLevelRate(int i) {
            this.nextLevelRate = i;
        }

        public int getNextMemberAmount() {
            return this.nextMemberAmount;
        }

        public void setNextMemberAmount(int i) {
            this.nextMemberAmount = i;
        }
    }
}
