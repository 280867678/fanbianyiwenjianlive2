package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class JCInitData implements Serializable {
    String appFlag;
    int appId;
    String appKey;
    String appSecret;
    int moneyView;
    int openFriend;
    int openPersonalInf;
    int orderViewMax;
    int platformId;
    String token;
    String topic;

    public String getAppFlag() {
        return this.appFlag;
    }

    public void setAppFlag(String str) {
        this.appFlag = str;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public String getAppSecret() {
        return this.appSecret;
    }

    public void setAppSecret(String str) {
        this.appSecret = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public int getAppId() {
        return this.appId;
    }

    public void setAppId(int i) {
        this.appId = i;
    }

    public int getPlatformId() {
        return this.platformId;
    }

    public void setPlatformId(int i) {
        this.platformId = i;
    }

    public int getMoneyView() {
        return this.moneyView;
    }

    public void setMoneyView(int i) {
        this.moneyView = i;
    }

    public int getOpenFriend() {
        return this.openFriend;
    }

    public void setOpenFriend(int i) {
        this.openFriend = i;
    }

    public int getOpenPersonalInf() {
        return this.openPersonalInf;
    }

    public void setOpenPersonalInf(int i) {
        this.openPersonalInf = i;
    }

    public String getTopic() {
        return this.topic;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public int getOrderViewMax() {
        return this.orderViewMax;
    }

    public void setOrderViewMax(int i) {
        this.orderViewMax = i;
    }
}
