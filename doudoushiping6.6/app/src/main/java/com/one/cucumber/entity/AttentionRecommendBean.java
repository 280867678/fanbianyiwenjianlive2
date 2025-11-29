package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class AttentionRecommendBean {
    private String icon;
    private String myInviteCode;
    private String name;
    private int type;
    private int worksCnt;

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public int getWorksCnt() {
        return this.worksCnt;
    }

    public void setWorksCnt(int i) {
        this.worksCnt = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "AttentionRecommendBean{icon='" + this.icon + "', name='" + this.name + "', myInviteCode='" + this.myInviteCode + "', worksCnt=" + this.worksCnt + ", type=" + this.type + '}';
    }
}
