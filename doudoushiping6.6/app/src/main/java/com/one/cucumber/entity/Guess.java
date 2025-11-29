package com.one.cucumber.entity;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class Guess {
    public AddressBean address;
    private String cover;

    /* renamed from: id */
    private int f29516id;
    private int isHot;
    private int isLimit;
    private int isOriginal;
    private String mins;
    private String movName;
    private int movPackageId;
    private String movScore;
    private String movSnOri;
    private int playCnt;
    private ArrayList<RelTagNameBean> relTagName;
    private int score;
    private String selector;
    private String strPlayCnt;
    private String thumbnail;
    private int vipFlag;

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public void setMovSnOri(String str) {
        this.movSnOri = str;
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
        return this.f29516id;
    }

    public void setId(int i) {
        this.f29516id = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public int getPlayCnt() {
        return this.playCnt;
    }

    public void setPlayCnt(int i) {
        this.playCnt = i;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int i) {
        this.score = i;
    }

    public String getSelector() {
        return this.selector;
    }

    public void setSelector(String str) {
        this.selector = str;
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

    public ArrayList<RelTagNameBean> getRelTagName() {
        return this.relTagName;
    }

    public void setRelTagName(ArrayList<RelTagNameBean> arrayList) {
        this.relTagName = arrayList;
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

    /* loaded from: classes4.dex */
    public static class RelTagNameBean {

        /* renamed from: id */
        private int f29517id;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getId() {
            return this.f29517id;
        }

        public void setId(int i) {
            this.f29517id = i;
        }
    }
}
