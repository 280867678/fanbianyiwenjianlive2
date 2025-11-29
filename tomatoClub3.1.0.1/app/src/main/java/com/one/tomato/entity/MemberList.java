package com.one.tomato.entity;

/* loaded from: classes.dex */
public class MemberList {
    private String avatar;
    private int blackId;
    private int follow;
    private int id;
    private String isBlack;
    private String isKeepSilent;
    private int keepSilentId;
    private String name;
    private String sex;
    private String signature;

    public MemberList(int i, String str) {
        this.follow = 1;
        this.id = i;
        this.avatar = str;
    }

    public boolean equals(Object obj) {
        MemberList memberList;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemberList) && (this == (memberList = (MemberList) obj) || this.id == memberList.getId());
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getBlackId() {
        return this.blackId;
    }

    public int getFollow() {
        return this.follow;
    }

    public int getId() {
        return this.id;
    }

    public String getIsBlack() {
        return this.isBlack;
    }

    public String getIsKeepSilent() {
        return this.isKeepSilent;
    }

    public int getKeepSilentId() {
        return this.keepSilentId;
    }

    public String getName() {
        return this.name;
    }

    public String getSex() {
        return this.sex;
    }

    public String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        return this.id;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBlackId(int i) {
        this.blackId = i;
    }

    public void setFollow(int i) {
        this.follow = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIsBlack(String str) {
        this.isBlack = str;
    }

    public void setIsKeepSilent(String str) {
        this.isKeepSilent = str;
    }

    public void setKeepSilentId(int i) {
        this.keepSilentId = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public MemberList(int i, int i2) {
        this.follow = 1;
        this.id = i;
        this.follow = i2;
    }
}
