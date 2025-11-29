package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class ChannelAvStarNewBean implements Serializable {
    private List<ActorsBean> actors;
    private int tuijianCnt;

    public int getTuijianCnt() {
        return this.tuijianCnt;
    }

    public void setTuijianCnt(int i) {
        this.tuijianCnt = i;
    }

    public List<ActorsBean> getActors() {
        return this.actors;
    }

    public void setActors(List<ActorsBean> list) {
        this.actors = list;
    }

    /* loaded from: classes4.dex */
    public static class ActorsBean implements Serializable {
        private AddressBean address;
        private String briefIntroduction;
        private int bust;
        private String cover;
        private String cup;
        private int height;
        private int hips;

        /* renamed from: id */
        private int f29488id;
        private int isHot;
        private int isLimit;
        private int isOriginal;
        private String jThumbnail;
        private int movId;
        private int movPackageId;
        private String myInviteCode;
        private String nameCn;
        private String thumbnail;
        private String videosCount;
        private int waist;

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

        public int getMovId() {
            return this.movId;
        }

        public void setMovId(int i) {
            this.movId = i;
        }

        public AddressBean getAddress() {
            return this.address;
        }

        public void setAddress(AddressBean addressBean) {
            this.address = addressBean;
        }

        public String getBriefIntroduction() {
            return this.briefIntroduction;
        }

        public void setBriefIntroduction(String str) {
            this.briefIntroduction = str;
        }

        public int getBust() {
            return this.bust;
        }

        public void setBust(int i) {
            this.bust = i;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public String getCup() {
            return this.cup;
        }

        public void setCup(String str) {
            this.cup = str;
        }

        public int getHeight() {
            return this.height;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public int getHips() {
            return this.hips;
        }

        public void setHips(int i) {
            this.hips = i;
        }

        public int getId() {
            return this.f29488id;
        }

        public void setId(int i) {
            this.f29488id = i;
        }

        public String getJThumbnail() {
            return this.jThumbnail;
        }

        public void setJThumbnail(String str) {
            this.jThumbnail = str;
        }

        public String getMyInviteCode() {
            return this.myInviteCode;
        }

        public void setMyInviteCode(String str) {
            this.myInviteCode = str;
        }

        public String getNameCn() {
            return this.nameCn;
        }

        public void setNameCn(String str) {
            this.nameCn = str;
        }

        public String getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(String str) {
            this.thumbnail = str;
        }

        public String getVideosCount() {
            return this.videosCount;
        }

        public void setVideosCount(String str) {
            this.videosCount = str;
        }

        public int getWaist() {
            return this.waist;
        }

        public void setWaist(int i) {
            this.waist = i;
        }

        public int getMovPackageId() {
            return this.movPackageId;
        }

        public void setMovPackageId(int i) {
            this.movPackageId = i;
        }

        public int getIsOriginal() {
            return this.isOriginal;
        }

        public void setIsOriginal(int i) {
            this.isOriginal = i;
        }
    }
}
