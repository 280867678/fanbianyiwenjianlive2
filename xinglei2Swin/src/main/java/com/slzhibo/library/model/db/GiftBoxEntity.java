package com.slzhibo.library.model.db;

public class GiftBoxEntity extends BaseDBEntity {
    public long expirationTime;
    public String giftBoxUniqueCode;
    public volatile long incrementTime;
    public String liveId;
    public long openTime;
    public String presenterAvatar;
    public String presenterId;
    public String presenterName;
    public String userId;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GiftBoxEntity{, giftBoxUniqueCode='");
        stringBuilder.append(this.giftBoxUniqueCode);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
