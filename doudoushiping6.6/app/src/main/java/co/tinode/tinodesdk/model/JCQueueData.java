package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class JCQueueData implements Serializable {
    int amount;
    int appId;
    String buyCount;
    int buyType;

    /* renamed from: id */
    int f3970id;
    String logo;
    int platformId;
    int skuId;
    long tinodeIdDecode;
    String tinodeIdEncode;
    String typeName;
    int userClass;
    int userId;
    int waitingCount;

    public int getId() {
        return this.f3970id;
    }

    public void setId(int i) {
        this.f3970id = i;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public String getBuyCount() {
        return this.buyCount;
    }

    public void setBuyCount(String str) {
        this.buyCount = str;
    }

    public int getBuyType() {
        return this.buyType;
    }

    public void setBuyType(int i) {
        this.buyType = i;
    }

    public int getAmount() {
        return this.amount;
    }

    public void setAmount(int i) {
        this.amount = i;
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

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public int getUserClass() {
        return this.userClass;
    }

    public void setUserClass(int i) {
        this.userClass = i;
    }

    public long getTinodeIdDecode() {
        return this.tinodeIdDecode;
    }

    public void setTinodeIdDecode(long j) {
        this.tinodeIdDecode = j;
    }

    public String getTinodeIdEncode() {
        return this.tinodeIdEncode;
    }

    public void setTinodeIdEncode(String str) {
        this.tinodeIdEncode = str;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public int getSkuId() {
        return this.skuId;
    }

    public void setSkuId(int i) {
        this.skuId = i;
    }

    public int getWaitingCount() {
        return this.waitingCount;
    }

    public void setWaitingCount(int i) {
        this.waitingCount = i;
    }
}
