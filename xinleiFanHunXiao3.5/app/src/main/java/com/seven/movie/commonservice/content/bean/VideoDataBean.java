package com.seven.movie.commonservice.content.bean;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.google.gson.annotations.Expose;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;

/* loaded from: classes10.dex */
public class VideoDataBean {
    @Expose
    private PBootADs bootADs;
    private boolean createFlag;
    private int duration;

    /* renamed from: id */
    private int f1934id;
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
        return this.f1934id;
    }

    public void setId(int i) {
        this.f1934id = i;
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
        if (this.likeNum <= 9999) {
            return this.likeNum + "";
        }
        StringBuilder sb = new StringBuilder();
        double d = this.likeNum;
        Double.isNaN(d);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        sb.append("w");
        return sb.toString();
    }

    public String getFilmTime() {
        return TimeUtils.stringForTime(this.duration * 1000);
    }

    public String getStringPlayNum() {
        if (this.playNum <= 9999) {
            return this.playNum + "";
        }
        StringBuilder sb = new StringBuilder();
        double d = this.playNum;
        Double.isNaN(d);
        sb.append(MoneyUtils.keepNumDigits(Double.valueOf(d / 10000.0d), 1));
        sb.append("w");
        return sb.toString();
    }

    public String getRealPrice() {
        return MoneyUtils.getRealMoneyCent(this.price);
    }

    public String getVodIssuerOrUpName(boolean z) {
        if (isVodIssuerOrUpName()) {
            if (!TextUtils.isEmpty(this.upName) && !z) {
                return this.upName;
            }
            if (!TextUtils.isEmpty(this.upName) && z) {
                return "";
            }
            if (!TextUtils.isEmpty(this.vodIssuer) && !TextUtils.isEmpty(this.vodNumber)) {
                return this.vodIssuer + ConstantUtils.PLACEHOLDER_STR_TWO + this.vodNumber;
            } else if (!TextUtils.isEmpty(this.vodIssuer)) {
                return this.vodIssuer;
            } else {
                if (!TextUtils.isEmpty(this.vodNumber)) {
                    return this.vodNumber;
                }
            }
        }
        return "";
    }

    public boolean isVodIssuerOrUpName() {
        return !TextUtils.isEmpty(this.vodIssuer) || !TextUtils.isEmpty(this.upName) || !TextUtils.isEmpty(this.vodNumber);
    }
}
