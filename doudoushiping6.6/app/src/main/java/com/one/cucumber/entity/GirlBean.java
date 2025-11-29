package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class GirlBean implements Serializable {
    private ActorDTOBean actorDTO;
    private ArrayList<MovieListBean> movieList;

    public ActorDTOBean getActorDTO() {
        return this.actorDTO;
    }

    public void setActorDTO(ActorDTOBean actorDTOBean) {
        this.actorDTO = actorDTOBean;
    }

    public ArrayList<MovieListBean> getMovieList() {
        return this.movieList;
    }

    public void setMovieList(ArrayList<MovieListBean> arrayList) {
        this.movieList = arrayList;
    }

    /* loaded from: classes4.dex */
    public static class ActorDTOBean implements Serializable {
        private String briefIntroduction;

        /* renamed from: id */
        private int f29514id;
        private String myInviteCode;
        private String nameCn;
        private String photoUrl;
        private int videosCount;

        public String getBriefIntroduction() {
            return this.briefIntroduction;
        }

        public void setBriefIntroduction(String str) {
            this.briefIntroduction = str;
        }

        public int getId() {
            return this.f29514id;
        }

        public void setId(int i) {
            this.f29514id = i;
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
        public AddressBean address;
        private String cover;

        /* renamed from: id */
        private int f29515id;
        private String mins = "";
        private String movName;
        private int movPackageId;
        private String movScore;
        private Object playCnt;
        private String thumbnail;
        private int vipFlag;

        public String getMins() {
            return this.mins;
        }

        public void setMins(String str) {
            this.mins = str;
        }

        public String getMovScore() {
            return this.movScore;
        }

        public void setMovScore(String str) {
            this.movScore = str;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public int getId() {
            return this.f29515id;
        }

        public void setId(int i) {
            this.f29515id = i;
        }

        public String getMovName() {
            return this.movName;
        }

        public void setMovName(String str) {
            this.movName = str;
        }

        public Object getPlayCnt() {
            return this.playCnt;
        }

        public void setPlayCnt(Object obj) {
            this.playCnt = obj;
        }

        public String getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(String str) {
            this.thumbnail = str;
        }

        public int getVipFlag() {
            return this.vipFlag;
        }

        public void setVipFlag(int i) {
            this.vipFlag = i;
        }

        public AddressBean getAddress() {
            return this.address;
        }

        public void setAddress(AddressBean addressBean) {
            this.address = addressBean;
        }

        public int getMovPackageId() {
            return this.movPackageId;
        }

        public void setMovPackageId(int i) {
            this.movPackageId = i;
        }
    }
}
