package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class BuyVipModel {
    private String jump;
    private String link;
    private String type;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public boolean getJump() {
        return this.jump.equals("y") || this.jump.equals("true");
    }

    public void setJump(String str) {
        this.jump = str;
    }

    public String getLink() {
        return this.link;
    }

    public void setLink(String str) {
        this.link = str;
    }
}
