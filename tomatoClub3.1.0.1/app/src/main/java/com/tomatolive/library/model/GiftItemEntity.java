package com.tomatolive.library.model;

/* loaded from: classes2.dex */
public class GiftItemEntity extends GiftDownloadItemEntity {
    public int activeTime;
    public String anchorId;
    public String anchorName;
    public int animalType;
    public String animalUrl;
    public String avatar;
    public String clientIp;
    public String expGrade;
    public int guardType;
    public boolean isProp = false;
    public String liveCount;
    public String liveId;
    public String role;
    public int sendIndex;
    public String sendUserName;
    public String sex;
    public String userId;

    public boolean isBigProp() {
        return this.animalType == 2;
    }

    @Override // com.tomatolive.library.model.GiftDownloadItemEntity
    public String toString() {
        return "GiftItemEntity{giftDirPath='" + this.giftDirPath.length() + "', id='" + this.id + "', typeid='" + this.typeid + "', name='" + this.name + "'}";
    }
}
