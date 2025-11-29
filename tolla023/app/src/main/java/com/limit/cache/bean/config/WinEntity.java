package com.limit.cache.bean.config;

import java.util.List;

/* loaded from: classes.dex */
public class WinEntity {
    private int account;
    private List<String> games;
    private int interval;
    private int max_money;
    private int min_money;
    private List<String> pages;
    private int status;
    private int times;
    private String url;
    private int url_type;

    public int getAccount() {
        return this.account;
    }

    public List<String> getGames() {
        return this.games;
    }

    public int getInterval() {
        return this.interval;
    }

    public int getMax_money() {
        return this.max_money;
    }

    public int getMin_money() {
        return this.min_money;
    }

    public List<String> getPages() {
        return this.pages;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTimes() {
        return this.times;
    }

    public String getUrl() {
        return this.url;
    }

    public int getUrl_type() {
        return this.url_type;
    }

    public void setAccount(int i) {
        this.account = i;
    }

    public void setGames(List<String> list) {
        this.games = list;
    }

    public void setInterval(int i) {
        this.interval = i;
    }

    public void setMax_money(int i) {
        this.max_money = i;
    }

    public void setMin_money(int i) {
        this.min_money = i;
    }

    public void setPages(List<String> list) {
        this.pages = list;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTimes(int i) {
        this.times = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUrl_type(int i) {
        this.url_type = i;
    }
}
