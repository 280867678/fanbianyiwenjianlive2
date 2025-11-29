package com.one.cucumber.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class VideoDetail {
    private String actor;
    private ArrayList<ActorListBean> actorList;
    private AddressBean address;
    private int attenStatus;
    private String browId;
    private String cover;
    private String director;
    private String domain;
    private String encryKey;
    private String endTime;
    private String gmtCreate;
    private boolean hasBuy;
    private boolean hasDown;
    private boolean hasFavor;

    /* renamed from: id */
    private int f29565id;
    private int isFree;
    private int isHot;
    private int isLimit;
    private int isMcn;
    private int isMosaic;
    private int isOfficial;
    private int isOriginal;
    private int isUper;
    private int isVr;
    private int isWanghong;
    private int isZhenren;
    private int isZhubo;
    private int loveCnt;
    private String mins;
    private int minus;
    private String movDesc;
    private String movName;
    private int movPackageId;
    private String movScore;
    private MovSizeBean movSize;
    private String movSnOri;
    private int originalMovid;
    private int orignalPrice;
    private int playCnt;
    private int remainPlayCnt;
    private String strPlayCnt;
    private ArrayList<TagsBean> tags;
    private int uploadUserFans;
    private String uploadUserIcon;
    private String uploadUserName;
    private String uploaderInviteCode;
    private int vipFlag;
    private int vipPrice;

    public int getIsZhubo() {
        return this.isZhubo;
    }

    public int getIsMcn() {
        return this.isMcn;
    }

    public int getIsOfficial() {
        return this.isOfficial;
    }

    public int getIsUper() {
        return this.isUper;
    }

    public int getIsWanghong() {
        return this.isWanghong;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getEncryKey() {
        return this.encryKey;
    }

    public void setEncryKey(String str) {
        this.encryKey = str;
    }

    public String getDomain() {
        return this.domain;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public int getId() {
        return this.f29565id;
    }

    public void setId(int i) {
        this.f29565id = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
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

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    public int getPlayCnt() {
        return this.playCnt;
    }

    public void setPlayCnt(int i) {
        this.playCnt = i;
    }

    public String getStrPlayCnt() {
        return this.strPlayCnt;
    }

    public void setStrPlayCnt(String str) {
        this.strPlayCnt = str;
    }

    public int getLoveCnt() {
        return this.loveCnt;
    }

    public void setLoveCnt(int i) {
        this.loveCnt = i;
    }

    public String getDirector() {
        return this.director;
    }

    public void setDirector(String str) {
        this.director = str;
    }

    public String getActor() {
        return this.actor;
    }

    public void setActor(String str) {
        this.actor = str;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public int getMinus() {
        return this.minus;
    }

    public void setMinus(int i) {
        this.minus = i;
    }

    public String getBrowId() {
        return this.browId;
    }

    public void setBrowId(String str) {
        this.browId = str;
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public boolean isHasDown() {
        return this.hasDown;
    }

    public void setHasDown(boolean z) {
        this.hasDown = z;
    }

    public int getIsMosaic() {
        return this.isMosaic;
    }

    public void setIsMosaic(int i) {
        this.isMosaic = i;
    }

    public int getRemainPlayCnt() {
        return this.remainPlayCnt;
    }

    public void setRemainPlayCnt(int i) {
        this.remainPlayCnt = i;
    }

    public MovSizeBean getMovSize() {
        return this.movSize;
    }

    public void setMovSize(MovSizeBean movSizeBean) {
        this.movSize = movSizeBean;
    }

    public ArrayList<TagsBean> getTags() {
        return this.tags;
    }

    public void setTags(ArrayList<TagsBean> arrayList) {
        this.tags = arrayList;
    }

    public ArrayList<ActorListBean> getActorList() {
        return this.actorList;
    }

    public void setActorList(ArrayList<ActorListBean> arrayList) {
        this.actorList = arrayList;
    }

    public String getMovScore() {
        return this.movScore;
    }

    public void setMovScore(String str) {
        this.movScore = str;
    }

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public void setMovSnOri(String str) {
        this.movSnOri = str;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public int getUploadUserFans() {
        return this.uploadUserFans;
    }

    public void setUploadUserFans(int i) {
        this.uploadUserFans = i;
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

    public int getAttenStatus() {
        return this.attenStatus;
    }

    public void setAttenStatus(int i) {
        this.attenStatus = i;
    }

    public int getIsVr() {
        return this.isVr;
    }

    public void setIsVr(int i) {
        this.isVr = i;
    }

    public int getOriginalMovid() {
        return this.originalMovid;
    }

    public void setOriginalMovid(int i) {
        this.originalMovid = i;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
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

    /* loaded from: classes4.dex */
    public static class MovSizeBean {
        @SerializedName("useless1080P")
        private String _$1080P;
        @SerializedName("240P")
        private String _$240P;
        @SerializedName("360P")
        private String _$360P;
        @SerializedName("480P")
        private String _$480P;
        @SerializedName("720P")
        private String _$720P;

        public String get_$240P() {
            return this._$240P;
        }

        public void set_$240P(String str) {
            this._$240P = str;
        }

        public String get_$360P() {
            return this._$360P;
        }

        public void set_$360P(String str) {
            this._$360P = str;
        }

        public String get_$480P() {
            return this._$480P;
        }

        public void set_$480P(String str) {
            this._$480P = str;
        }

        public String get_$720P() {
            return this._$720P;
        }

        public void set_$720P(String str) {
            this._$720P = str;
        }

        public String get_$1080P() {
            return this._$1080P;
        }

        public void set_$1080P(String str) {
            this._$1080P = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class TagsBean {

        /* renamed from: id */
        private int f29567id;
        private String name;

        public int getId() {
            return this.f29567id;
        }

        public void setId(int i) {
            this.f29567id = i;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class ActorListBean {

        /* renamed from: id */
        private int f29566id;
        private String nameCn;
        private String photoUrl;

        public int getId() {
            return this.f29566id;
        }

        public void setId(int i) {
            this.f29566id = i;
        }

        public String getNameCn() {
            return this.nameCn;
        }

        public void setNameCn(String str) {
            this.nameCn = str;
        }

        public String getPhotoUrl() {
            return this.photoUrl;
        }

        public void setPhotoUrl(String str) {
            this.photoUrl = str;
        }
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}
