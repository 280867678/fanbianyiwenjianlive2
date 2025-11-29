package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class UploadUserBean implements Serializable {
    private String aliasName;
    private int fansNum;
    private int favoCnt;
    private boolean hasAtten;
    private String icon;
    private int isMcn;
    private int isOfficial;
    private int isUper;
    private int isWanghong;
    private int isZhenren;
    private int isZhubo;
    private String myInviteCode;

    public int getIsZhubo() {
        return this.isZhubo;
    }

    public int getIsOfficial() {
        return this.isOfficial;
    }

    public boolean isHasAtten() {
        return this.hasAtten;
    }

    public void setHasAtten(boolean z) {
        this.hasAtten = z;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public void setAliasName(String str) {
        this.aliasName = str;
    }

    public int getFansNum() {
        return this.fansNum;
    }

    public void setFansNum(int i) {
        this.fansNum = i;
    }

    public int getFavoCnt() {
        return this.favoCnt;
    }

    public void setFavoCnt(int i) {
        this.favoCnt = i;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public int getIsMcn() {
        return this.isMcn;
    }

    public void setIsMcn(int i) {
        this.isMcn = i;
    }

    public int getIsUper() {
        return this.isUper;
    }

    public void setIsUper(int i) {
        this.isUper = i;
    }

    public int getIsWanghong() {
        return this.isWanghong;
    }

    public void setIsWanghong(int i) {
        this.isWanghong = i;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public void setIsZhenren(int i) {
        this.isZhenren = i;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }
}
