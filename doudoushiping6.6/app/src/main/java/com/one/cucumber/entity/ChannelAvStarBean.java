package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class ChannelAvStarBean implements Serializable {
    private ActorDTOBean actorDTO;
    private List<MovieListBean> movieList;

    public ActorDTOBean getActorDTO() {
        return this.actorDTO;
    }

    public void setActorDTO(ActorDTOBean actorDTOBean) {
        this.actorDTO = actorDTOBean;
    }

    public List<MovieListBean> getMovieList() {
        return this.movieList;
    }

    public void setMovieList(List<MovieListBean> list) {
        this.movieList = list;
    }

    /* loaded from: classes4.dex */
    public static class ActorDTOBean implements Serializable {
        private String briefIntroduction;

        /* renamed from: id */
        private int f29486id;
        private String myInviteCode;
        private String nameCn;
        private String nameEn;
        private String nameJpn;
        private String photoUrl;
        private int videosCount;

        public String getBriefIntroduction() {
            return this.briefIntroduction;
        }

        public void setBriefIntroduction(String str) {
            this.briefIntroduction = str;
        }

        public int getId() {
            return this.f29486id;
        }

        public void setId(int i) {
            this.f29486id = i;
        }

        public String getNameCn() {
            return this.nameCn;
        }

        public void setNameCn(String str) {
            this.nameCn = str;
        }

        public String getNameEn() {
            return this.nameEn;
        }

        public void setNameEn(String str) {
            this.nameEn = str;
        }

        public String getNameJpn() {
            return this.nameJpn;
        }

        public void setNameJpn(String str) {
            this.nameJpn = str;
        }

        public String getPhotoUrl() {
            return this.photoUrl;
        }

        public void setPhotoUrl(String str) {
            this.photoUrl = str;
        }

        public int getVideosCount() {
            return this.videosCount;
        }

        public void setVideosCount(int i) {
            this.videosCount = i;
        }

        public String getMyInviteCode() {
            return this.myInviteCode;
        }

        public void setMyInviteCode(String str) {
            this.myInviteCode = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class MovieListBean implements Serializable {
        private AddressBean address;
        private String cover;

        /* renamed from: id */
        private int f29487id;
        private String mins;
        private String movName;
        private int movPackageId;
        private String movScore;
        private int playCnt;
        private String strPlayCnt;
        private String thumbnail;
        private int vipFlag;

        public int getMovPackageId() {
            return this.movPackageId;
        }

        public void setMovPackageId(int i) {
            this.movPackageId = i;
        }

        public int getVipFlag() {
            return this.vipFlag;
        }

        public void setVipFlag(int i) {
            this.vipFlag = i;
        }

        public String getMins() {
            return this.mins;
        }

        public void setMins(String str) {
            this.mins = str;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public int getId() {
            return this.f29487id;
        }

        public void setId(int i) {
            this.f29487id = i;
        }

        public String getMovName() {
            return this.movName;
        }

        public void setMovName(String str) {
            this.movName = str;
        }

        public String getMovScore() {
            return this.movScore;
        }

        public void setMovScore(String str) {
            this.movScore = str;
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

        public String getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(String str) {
            this.thumbnail = str;
        }

        public AddressBean getAddress() {
            return this.address;
        }

        public void setAddress(AddressBean addressBean) {
            this.address = addressBean;
        }
    }
}
