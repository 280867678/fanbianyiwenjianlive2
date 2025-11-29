package com.seven.movie.commonservice.content.bean;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.google.gson.annotations.Expose;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.CodeState;
import java.util.List;

public class VideoDataBean {
    @Expose
    private PBootADs bootADs;
    private boolean createFlag;
    private int duration;
    private int id;
    private String imgUrl;
    private int isFree;
    private int isTop;
    private String labelUrl;
    private int likeNum;
    private String name;
    private int playNum;
    private int price;
    private boolean showPrice;
    private int type = 0;
    private List<String> typeNameList;
    private String upName;
    private String vodIssuer;
    private String vodNumber;

    public boolean isTop() {
        return this.isTop == 1;
    }

    public void setTop(int i) {
        this.isTop = i;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public boolean isShowPrice() {
        return this.showPrice;
    }

    public void setShowPrice(boolean z) {
        this.showPrice = z;
    }

    public String getLabelUrl() {
        return this.labelUrl;
    }

    public void setLabelUrl(String str) {
        this.labelUrl = str;
    }

    public boolean isCreateFlag() {
        return this.createFlag;
    }

    public void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public List<String> getTypeNameList() {
        return this.typeNameList;
    }

    public void setTypeNameList(List<String> list) {
        this.typeNameList = list;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        return StringUtils.emptyString(this.name);
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public int getLikeNum() {
        return this.likeNum;
    }

    public void setLikeNum(int i) {
        this.likeNum = i;
    }

    public int getPlayNum() {
        return this.playNum;
    }

    public void setPlayNum(int i) {
        this.playNum = i;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public String getVodNumber() {
        return this.vodNumber;
    }

    public void setVodNumber(String str) {
        this.vodNumber = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public String getVodIssuer() {
        return this.vodIssuer;
    }

    public void setVodIssuer(String str) {
        this.vodIssuer = str;
    }

    public PBootADs getBootADs() {
        return this.bootADs;
    }

    public void setBootADs(PBootADs pBootADs) {
        this.bootADs = pBootADs;
    }

    public String getStringLikeNum() {
        if (this.likeNum <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.likeNum);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        double d = (double) this.likeNum;
        Double.isNaN(d);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("w");
        return stringBuilder.toString();
    }

    public String getFilmTime() {
        return TimeUtils.stringForTime(this.duration * 1000);
    }

    public String getStringPlayNum() {
        if (this.playNum <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.playNum);
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        double d = (double) this.playNum;
        Double.isNaN(d);
        stringBuilder.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        stringBuilder.append("w");
        return stringBuilder.toString();
    }

    public String getRealPrice() {
        return MoneyUtils.getRealMoneyCent((long) this.price);
    }

    public String getVodIssuerOrUpName(boolean z) {
        String str = "";
        if (isVodIssuerOrUpName()) {
            if (!TextUtils.isEmpty(this.upName) && !z) {
                return this.upName;
            }
            if (!TextUtils.isEmpty(this.upName) && z) {
                return str;
            }
            if (!TextUtils.isEmpty(this.vodIssuer) && !TextUtils.isEmpty(this.vodNumber)) {
                z = new StringBuilder();
                z.append(this.vodIssuer);
                z.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                z.append(this.vodNumber);
                return z.toString();
            } else if (!TextUtils.isEmpty(this.vodIssuer)) {
                return this.vodIssuer;
            } else {
                if (!TextUtils.isEmpty(this.vodNumber)) {
                    return this.vodNumber;
                }
            }
        }
        return str;
    }

    public boolean isVodIssuerOrUpName() {
        return (TextUtils.isEmpty(this.vodIssuer) && TextUtils.isEmpty(this.upName) && TextUtils.isEmpty(this.vodNumber)) ? false : true;
    }
}
