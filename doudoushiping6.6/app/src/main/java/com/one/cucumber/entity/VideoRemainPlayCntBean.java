package com.one.cucumber.entity;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class VideoRemainPlayCntBean implements Serializable {
    private AddressBean address;
    private int attenStatus;
    private String endTime;
    private boolean hasBuy;
    private boolean hasFavor;
    private int isFree;
    private int isHot;
    private int isLimit;
    private int isMcn;
    private int isOfficial;
    private int isOriginal;
    private int isUper;
    private int isWanghong;
    private int isZhenren;
    private int isZhubo;
    private int movId;
    private String movName;
    private int movPackageId;
    private int orignalPrice;
    private String playUrl;
    private int remainPlayCnt;
    private String tag;
    private String uploadUserIcon;
    private String uploadUserName;
    private String uploaderInviteCode;
    private int vipPrice;

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getPlayUrl() {
        return this.playUrl;
    }

    public void setPlayUrl(String str) {
        this.playUrl = str;
    }

    public int getAttenStatus() {
        return this.attenStatus;
    }

    public void setAttenStatus(int i) {
        this.attenStatus = i;
    }

    public int getRemainPlayCnt() {
        return this.remainPlayCnt;
    }

    public void setRemainPlayCnt(int i) {
        this.remainPlayCnt = i;
    }

    public boolean isHasBuy() {
        return this.hasBuy;
    }

    public void setHasBuy(boolean z) {
        this.hasBuy = z;
    }

    public int getOrignalPrice() {
        return this.orignalPrice;
    }

    public void setOrignalPrice(int i) {
        this.orignalPrice = i;
    }

    public int getVipPrice() {
        return this.vipPrice;
    }

    public void setVipPrice(int i) {
        this.vipPrice = i;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public String getUploadUserIcon() {
        return this.uploadUserIcon;
    }

    public void setUploadUserIcon(String str) {
        this.uploadUserIcon = str;
    }

    public String getUploadUserName() {
        return this.uploadUserName;
    }

    public void setUploadUserName(String str) {
        this.uploadUserName = str;
    }

    public String getUploaderInviteCode() {
        return this.uploaderInviteCode;
    }

    public void setUploaderInviteCode(String str) {
        this.uploaderInviteCode = str;
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public int getIsHot() {
        return this.isHot;
    }

    public void setIsHot(int i) {
        this.isHot = i;
    }

    public int getIsLimit() {
        return this.isLimit;
    }

    public void setIsLimit(int i) {
        this.isLimit = i;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public int getIsMcn() {
        return this.isMcn;
    }

    public void setIsMcn(int i) {
        this.isMcn = i;
    }

    public int getIsOfficial() {
        return this.isOfficial;
    }

    public void setIsOfficial(int i) {
        this.isOfficial = i;
    }

    public int getIsUper() {
        return this.isUper;
    }

    public void setIsUper(int i) {
        this.isUper = i;
    }

    public int getIsWanghong() {
        return this.isWanghong;
    }

    public void setIsWanghong(int i) {
        this.isWanghong = i;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public void setIsZhenren(int i) {
        this.isZhenren = i;
    }

    public int getIsZhubo() {
        return this.isZhubo;
    }

    public void setIsZhubo(int i) {
        this.isZhubo = i;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public List<TagBean> getTags() {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(this.tag)) {
            return arrayList;
        }
        try {
            return (List) new Gson().fromJson(this.tag, new TypeToken<List<TagBean>>() { // from class: com.one.cucumber.entity.VideoRemainPlayCntBean.1
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }
}
