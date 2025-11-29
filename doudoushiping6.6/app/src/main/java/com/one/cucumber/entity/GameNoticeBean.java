package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class GameNoticeBean implements Serializable {
    private int activitySwitch;
    private int days;
    private String title;

    public int getDays() {
        return this.days;
    }

    public void setDays(int i) {
        this.days = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getActivitySwitch() {
        return this.activitySwitch;
    }

    public void setActivitySwitch(int i) {
        this.activitySwitch = i;
    }

    public String toString() {
        return "GameNoticeBean{days=" + this.days + ", title='" + this.title + "', activitySwitch=" + this.activitySwitch + '}';
    }
}
