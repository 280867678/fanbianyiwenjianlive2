package com.slzhibo.library.model;

import android.text.TextUtils;
import com.blankj.utilcode.util.FileUtils;
import java.util.List;

public class GiftDownloadItemEntity extends BaseGiftBackpackEntity {
    public int active_time;
    public String anchorName;
    public String animalUrl;
    public String avatar;
    public String boomModeNum;
    public String boxId;
    public String boxName;
    public String boxType;
    public String broadcastRange;
    public String caption;
    public String currentSendTotalNum = "0";
    public int duration;
    public int effect_type;
    public List<GiftBatchItemEntity> giftBatchItemList;
    public String giftCostType;
    public String giftDirPath;
    public String imgurl;
    public boolean isBoom = false;
    public String isBroadcast;
    public String isShakeGift;
    public String isStarGift;
    public boolean isStayTuned = false;
    public String name;
    public String onlineDefaultUrl;
    public String price;
    public boolean showThermometer = false;
    public String userName;

    public GiftBatchItemEntity getGiftBatchByNum(String str) {
        List<GiftBatchItemEntity> list = this.giftBatchItemList;
        if (list != null) {
            for (GiftBatchItemEntity giftBatchItemEntity : list) {
                if (TextUtils.equals(str, String.valueOf(giftBatchItemEntity.num))) {
                    return giftBatchItemEntity;
                }
            }
        }
        return null;
    }

    public GiftDownloadItemEntity() {
        String str = "";
        this.giftDirPath = str;
        this.name = str;
        this.imgurl = str;
        this.price = str;
    }

    public GiftDownloadItemEntity(String str, String str2, boolean z) {
        String str3 = "";
        this.giftDirPath = str3;
        this.name = str3;
        this.imgurl = str3;
        this.price = str3;
        this.name = str;
        this.price = str2;
        this.isStayTuned = z;
    }

    public boolean isBigAnim() {
        return this.effect_type == 2;
    }

    public boolean isBroadcastFlag() {
        return TextUtils.equals(this.isBroadcast, "1") && TextUtils.equals(this.broadcastRange, "3");
    }

    public boolean isBatchGiftFlag() {
        List list = this.giftBatchItemList;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean isLuckyGift() {
        return TextUtils.equals(this.boxType, "3");
    }

    public boolean isScoreGift() {
        return TextUtils.equals(this.giftCostType, "2");
    }

    public String getLocalDirName() {
        return FileUtils.getFileNameNoExtension(this.animalUrl);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GiftDownloadItemEntity{giftDirPath='");
        stringBuilder.append(this.giftDirPath);
        stringBuilder.append('\'');
        stringBuilder.append(", id='");
        stringBuilder.append(this.markId);
        stringBuilder.append('\'');
        stringBuilder.append(", name='");
        stringBuilder.append(this.name);
        stringBuilder.append('\'');
        stringBuilder.append(", animalUrl='");
        stringBuilder.append(this.animalUrl);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public boolean isCurWeekStarGift() {
        return TextUtils.equals(this.isStarGift, "1");
    }

    public boolean isLastWeekStarGift() {
        return (TextUtils.isEmpty(this.anchorName) || TextUtils.isEmpty(this.userName)) ? false : true;
    }

    public boolean isShowThermometer() {
        return this.showThermometer;
    }

    public boolean isShakeGiftFlag() {
        return TextUtils.equals(this.isShakeGift, "1");
    }
}
