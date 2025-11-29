package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class AirborneSessionBean implements Serializable {
    private String bet_money;
    private String bet_num;

    /* renamed from: id */
    private String f29482id;
    private String last_user_avatar;
    private String last_user_name;
    private String least_bat;
    private String my_bet;
    private String name;
    private int open_time;
    private String period;
    private String worth;

    public String getLeast_bat() {
        return this.least_bat;
    }

    public String getPeriod() {
        return this.period;
    }

    public String getMy_bet() {
        return this.my_bet;
    }

    public int getOpen_time() {
        return this.open_time;
    }

    public String getWorth() {
        return this.worth;
    }

    public String getBet_num() {
        return this.bet_num;
    }

    public String getName() {
        return this.name;
    }

    public String getId() {
        return this.f29482id;
    }

    public String getBet_money() {
        return this.bet_money;
    }

    public String getLast_user_name() {
        return this.last_user_name;
    }

    public String getLast_user_avatar() {
        return this.last_user_avatar;
    }
}
