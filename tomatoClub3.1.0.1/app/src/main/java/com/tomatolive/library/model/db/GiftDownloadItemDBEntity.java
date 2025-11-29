package com.tomatolive.library.model.db;

/* loaded from: classes2.dex */
public class GiftDownloadItemDBEntity extends BaseDBEntity {
    public int active_time;
    public String boxId;
    public String boxName;
    public String boxType;
    public String broadcastRange;
    public int duration;
    public int effect_type;
    public String giftId;
    public String isBroadcast;
    public String jsonname;
    public String onlineUrl;
    public String zipurl;
    public String giftDirPath = "";
    public String typeid = "";
    public String name = "";
    public String imgurl = "";
    public String price = "";
    public String tomatoPrice = "";
    public int num = 1;

    public String toString() {
        return "GiftDownloadItemDBEntity{giftId='" + this.giftId + "', giftDirPath='" + this.giftDirPath.length() + "', typeid='" + this.typeid + "', name='" + this.name + "'}";
    }
}
