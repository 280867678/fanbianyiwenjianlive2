package com.tomatolive.library.model;

import android.text.TextUtils;
import com.blankj.utilcode.util.e;

/* loaded from: classes2.dex */
public class GiftDownloadItemEntity extends BaseGiftBackpackEntity {
    public int active_time;
    public String boxId;
    public String boxName;
    public String boxType;
    public String broadcastRange;
    public int duration;
    public int effect_type;
    public String giftDirPath;
    public String id;
    public String imgurl;
    public String isBroadcast;
    public boolean isStayTuned;
    public String jsonname;
    public String name;
    public int num;
    public String onlineUrl;
    public String price;
    public String tomatoPrice;
    public String typeid;
    public String zipurl;

    public GiftDownloadItemEntity() {
        this.giftDirPath = "";
        this.id = "";
        this.typeid = "";
        this.name = "";
        this.imgurl = "";
        this.price = "";
        this.tomatoPrice = "";
        this.num = 1;
        this.isStayTuned = false;
    }

    public String getLocalDirName() {
        return e.d(this.zipurl);
    }

    public boolean isBigAnim() {
        return this.effect_type == 2;
    }

    public boolean isBroadcastFlag() {
        return TextUtils.equals(this.isBroadcast, "1") && TextUtils.equals(this.broadcastRange, "3");
    }

    public String toString() {
        return "GiftDownloadItemEntity{giftDirPath='" + this.giftDirPath.length() + "', id='" + this.id + "', typeid='" + this.typeid + "', name='" + this.name + "'}";
    }

    public GiftDownloadItemEntity(String str, String str2, boolean z) {
        this.giftDirPath = "";
        this.id = "";
        this.typeid = "";
        this.name = "";
        this.imgurl = "";
        this.price = "";
        this.tomatoPrice = "";
        this.num = 1;
        this.isStayTuned = false;
        this.name = str;
        this.price = str2;
        this.isStayTuned = z;
    }
}
