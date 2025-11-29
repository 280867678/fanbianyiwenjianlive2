package com.one.tomato.entity;

public class UpRankListBean {
    private Object agentLevelCfg;
    private int balance;
    private int childAgentPersons;
    private int childPayPersons;
    private int childPersons;
    private Object createTime;
    private int currentLevel;
    private int earnChildAmount;
    private int earnLevelAmount;

    /* renamed from: id */
    private int f1761id;
    private String memberAvatar;
    private int memberId;
    private String memberName;
    private double todayEarn;
    private double totalEarn;
    private Object updateTime;
    private int yesterdayEarn;
    private int yesterdayEarnUpdateTime;

    public UpRankListBean() {
    }

    public UpRankListBean(String str, String str2, double d) {
        this.memberAvatar = str;
        this.memberName = str2;
        this.totalEarn = d;
    }

    public Object getAgentLevelCfg() {
        return this.agentLevelCfg;
    }

    public void setAgentLevelCfg(Object obj) {
        this.agentLevelCfg = obj;
    }

    public int getBalance() {
        return this.balance;
    }

    public void setBalance(int i) {
        this.balance = i;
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

    public int getEarnChildAmount() {
        return this.earnChildAmount;
    }

    public void setEarnChildAmount(int i) {
        this.earnChildAmount = i;
    }

    public int getEarnLevelAmount() {
        return this.earnLevelAmount;
    }

    public void setEarnLevelAmount(int i) {
        this.earnLevelAmount = i;
    }

    public int getId() {
        return this.f1761id;
    }

    public void setId(int i) {
        this.f1761id = i;
    }

    public String getMemberAvatar() {
        return this.memberAvatar;
    }

    public void setMemberAvatar(String str) {
        this.memberAvatar = str;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public String getMemberName() {
        return this.memberName;
    }

    public void setMemberName(String str) {
        this.memberName = str;
    }

    public double getTodayEarn() {
        return this.todayEarn;
    }

    public void setTodayEarn(double d) {
        this.todayEarn = d;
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

    public int getYesterdayEarn() {
        return this.yesterdayEarn;
    }

    public void setYesterdayEarn(int i) {
        this.yesterdayEarn = i;
    }

    public int getYesterdayEarnUpdateTime() {
        return this.yesterdayEarnUpdateTime;
    }

    public void setYesterdayEarnUpdateTime(int i) {
        this.yesterdayEarnUpdateTime = i;
    }
}
