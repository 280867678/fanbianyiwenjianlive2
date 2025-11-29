package com.slzhibo.library.model;

import android.text.TextUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.FileUtils;
import java.util.List;

public class GiftItemEntity extends GiftDownloadItemEntity {
    public int activeTime;
    public String anchorId;
    public int animalType;
    public String animalUrl;
    public String appId;
    public int bigAnimType = ConstantUtils.BIG_ANIM_GIFT_TYPE;
    public String clientIp;
    public String expGrade;
    public int guardType;
    public String liveCount;
    public String liveId;
    public List<String> marks;
    public int nobilityType;
    public String openId;
    public String role;
    public int sendIndex;
    public String sendUserName;
    public String sex;
    public String userId;
    public String userRole;
    public String weekStar;

    public boolean isBigProp() {
        return this.animalType == 2;
    }

    public boolean isGiftBigAnimType() {
        return this.bigAnimType == ConstantUtils.BIG_ANIM_GIFT_TYPE;
    }

    public boolean isPropBigAnimType() {
        return this.bigAnimType == ConstantUtils.BIG_ANIM_PROP_TYPE;
    }

    public boolean isUpdateGiftAnimRes() {
        return isGiftBigAnimType() && !isBigAnim() && isSendSingleGift() && !FileUtils.isFile(AppUtils.getLocalGiftFilePath(this.giftDirPath));
    }

    public boolean isSendSingleGift() {
        return TextUtils.equals(this.giftNum, "1");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GiftItemEntity{giftDirPath = ");
        stringBuilder.append(this.giftDirPath);
        stringBuilder.append('\'');
        stringBuilder.append(", markId='");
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

    public String getLocalDirName() {
        return com.blankj.utilcode.util.FileUtils.getFileNameNoExtension(this.animalUrl);
    }
}
