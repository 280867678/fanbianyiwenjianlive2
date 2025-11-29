package com.one.cucumber.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class PayMovieListBean implements MultiItemEntity, Serializable {
    private AddressBean address;
    private String cover;
    private int disCnt;
    private int fansNum;
    private int favoCnt;
    private int gender;
    private String gmtCreate;
    private boolean hasAtten;
    private boolean hasFavor;
    private String icon;
    private int isHot;
    private int isLimit;
    private int isMcn;
    private int isOfficial;
    private int isOriginal;
    private int isUper;
    private int isWanghong;
    private int isZhenren;
    private int isZhubo;
    private int itemType;
    private String mins;
    private int movId;
    private String movName;
    private int movPackageId;
    private String movSnOri;
    private int movType;
    private String myInviteCode;
    private String nickName;
    private String playCnt;
    private String strDate;
    private String tag;
    private long upUserId;

    public int getIsZhubo() {
        return this.isZhubo;
    }

    public int getIsOfficial() {
        return this.isOfficial;
    }

    public int getGender() {
        return this.gender;
    }

    public void setGender(int i) {
        this.gender = i;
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

    public int getIsMcn() {
        return this.isMcn;
    }

    public void setIsMcn(int i) {
        this.isMcn = i;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public void setIsZhenren(int i) {
        this.isZhenren = i;
    }

    public int getDisCnt() {
        return this.disCnt;
    }

    public void setDisCnt(int i) {
        this.disCnt = i;
    }

    public int getFavoCnt() {
        return this.favoCnt;
    }

    public void setFavoCnt(int i) {
        this.favoCnt = i;
    }

    public String getPlayCnt() {
        return this.playCnt;
    }

    public void setPlayCnt(String str) {
        this.playCnt = str;
    }

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public void setMovSnOri(String str) {
        this.movSnOri = str;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getFansNum() {
        return this.fansNum;
    }

    public void setFansNum(int i) {
        this.fansNum = i;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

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

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public int getMovType() {
        return this.movType;
    }

    public void setMovType(int i) {
        this.movType = i;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public String getStrDate() {
        return this.strDate;
    }

    public void setStrDate(String str) {
        this.strDate = str;
    }

    public long getUpUserId() {
        return this.upUserId;
    }

    public void setUpUserId(long j) {
        this.upUserId = j;
    }

    public boolean isHasAtten() {
        return this.hasAtten;
    }

    public void setHasAtten(boolean z) {
        this.hasAtten = z;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setIsZhubo(int i) {
        this.isZhubo = i;
    }

    public void setIsOfficial(int i) {
        this.isOfficial = i;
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

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}
