package com.one.cucumber.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class RankBean implements MultiItemEntity, Serializable {
    private int actorsId;
    private AddressBean addressBean;
    private int arrowState;
    private int collectNumber;
    private int disNumber;
    private int downloadNumber;
    private String gmtCreate;
    private String gmtModified;

    /* renamed from: id */
    private int f29543id;
    private int itemType;
    private String keyWord;
    private String mins;
    private int movId;
    private int movNumber;
    private int movPackageId;
    private String myInviteCode;
    private String name;
    private String photoUrl;
    private int playNumber;
    private int popularityNumber;
    private int ranking;
    private int release_time = 1;
    private int srchId;
    private String starLevel;
    private int tucaoNumber;
    private int type;
    private UrlBean url;
    private int vipFlag;

    public int getDisNumber() {
        return this.disNumber;
    }

    public void setDisNumber(int i) {
        this.disNumber = i;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public AddressBean getAddressBean() {
        return this.addressBean;
    }

    public void setAddressBean(AddressBean addressBean) {
        this.addressBean = addressBean;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public int getRelease_time() {
        return this.release_time;
    }

    public void setRelease_time(int i) {
        this.release_time = i;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public int getArrowState() {
        return this.arrowState;
    }

    public void setArrowState(int i) {
        this.arrowState = i;
    }

    public int getCollectNumber() {
        return this.collectNumber;
    }

    public void setCollectNumber(int i) {
        this.collectNumber = i;
    }

    public int getDownloadNumber() {
        return this.downloadNumber;
    }

    public void setDownloadNumber(int i) {
        this.downloadNumber = i;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public String getGmtModified() {
        return this.gmtModified;
    }

    public void setGmtModified(String str) {
        this.gmtModified = str;
    }

    public int getId() {
        return this.f29543id;
    }

    public void setId(int i) {
        this.f29543id = i;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getPlayNumber() {
        return this.playNumber;
    }

    public void setPlayNumber(int i) {
        this.playNumber = i;
    }

    public int getRanking() {
        return this.ranking;
    }

    public void setRanking(int i) {
        this.ranking = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getReleaseTime() {
        return this.release_time;
    }

    public void setReleaseTime(int i) {
        this.release_time = i;
    }

    public int getTucaoNumber() {
        return this.tucaoNumber;
    }

    public void setTucaoNumber(int i) {
        this.tucaoNumber = i;
    }

    public String getKeyWord() {
        return this.keyWord;
    }

    public void setKeyWord(String str) {
        this.keyWord = str;
    }

    public int getPopularityNumber() {
        return this.popularityNumber;
    }

    public void setPopularityNumber(int i) {
        this.popularityNumber = i;
    }

    public String getPhotoUrl() {
        return this.photoUrl;
    }

    public void setPhotoUrl(String str) {
        this.photoUrl = str;
    }

    public void setActorsId(int i) {
        this.actorsId = i;
    }

    public int getSrchId() {
        return this.srchId;
    }

    public void setSrchId(int i) {
        this.srchId = i;
    }

    public int getActorsId() {
        return this.actorsId;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public void setAuthorId(int i) {
        this.actorsId = i;
    }

    public String getStarLevel() {
        return this.starLevel;
    }

    public void setStarLevel(String str) {
        this.starLevel = str;
    }

    public int getMovNumber() {
        return this.movNumber;
    }

    public void setMovNumber(int i) {
        this.movNumber = i;
    }

    public UrlBean getUrl() {
        return this.url;
    }

    public void setUrl(UrlBean urlBean) {
        this.url = urlBean;
    }

    /* loaded from: classes4.dex */
    public static class UrlBean implements Serializable {
        private String horizontal_large;
        private String horizontal_small;
        private String vertical_large;
        private String vertical_small;

        public String getHorizontal_large() {
            return this.horizontal_large;
        }

        public void setHorizontal_large(String str) {
            this.horizontal_large = str;
        }

        public String getVertical_small() {
            return this.vertical_small;
        }

        public void setVertical_small(String str) {
            this.vertical_small = str;
        }

        public String getHorizontal_small() {
            return this.horizontal_small;
        }

        public void setHorizontal_small(String str) {
            this.horizontal_small = str;
        }

        public String getVertical_large() {
            return this.vertical_large;
        }

        public void setVertical_large(String str) {
            this.vertical_large = str;
        }

        public String toString() {
            return "UrlBean{horizontal_large='" + this.horizontal_large + "', vertical_small='" + this.vertical_small + "', horizontal_small='" + this.horizontal_small + "', vertical_large='" + this.vertical_large + "'}";
        }
    }

    public String toString() {
        return "RankBean{arrowState=" + this.arrowState + ", collectNumber=" + this.collectNumber + ", downloadNumber=" + this.downloadNumber + ", gmtCreate='" + this.gmtCreate + "', gmtModified='" + this.gmtModified + "', id=" + this.f29543id + ", movId=" + this.movId + ", name='" + this.name + "', playNumber=" + this.playNumber + ", ranking=" + this.ranking + ", type=" + this.type + ", url=" + this.url + ", photoUrl='" + this.photoUrl + "', releaseTime=" + this.release_time + ", tucaoNumber=" + this.tucaoNumber + ", keyWord='" + this.keyWord + "', popularityNumber=" + this.popularityNumber + ", srchId=" + this.srchId + ", actorsId=" + this.actorsId + ", starLevel='" + this.starLevel + "', movNumber=" + this.movNumber + '}';
    }
}
