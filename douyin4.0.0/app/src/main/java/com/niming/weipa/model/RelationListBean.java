package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class RelationListBean {
    private String avatar;
    private String code;
    private int fans;
    private String intro;
    private boolean isMore;
    private int is_attention;
    private String nick;

    public int getFans() {
        return this.fans;
    }

    public void setFans(int i) {
        this.fans = i;
    }

    public boolean isMore() {
        return this.isMore;
    }

    public void setMore(boolean z) {
        this.isMore = z;
    }

    public int getIs_attention() {
        return this.is_attention;
    }

    public void setIs_attention(int i) {
        this.is_attention = i;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public String getNick() {
        return this.nick;
    }

    public void setNick(String str) {
        this.nick = str;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }
}
