package com.one.cucumber.entity;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class LabelSearchList {
    private AddressBean address;
    private String cover;

    /* renamed from: id */
    private int f29522id;
    private String mins;
    private String movName;
    private String movScore;
    private String movSn;
    private String movSnOri;
    private int playCnt;
    private ArrayList<RelTagNameBean> relTagName;
    private String strPlayCnt;
    private String thumbnail;
    private int vipFlag;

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

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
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

    public int getId() {
        return this.f29522id;
    }

    public void setId(int i) {
        this.f29522id = i;
    }

    public String getMovSn() {
        return this.movSn;
    }

    public void setMovSn(String str) {
        this.movSn = str;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public ArrayList<RelTagNameBean> getRelTagName() {
        return this.relTagName;
    }

    public void setRelTagName(ArrayList<RelTagNameBean> arrayList) {
        this.relTagName = arrayList;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    /* loaded from: classes4.dex */
    public static class RelTagNameBean {

        /* renamed from: id */
        private String f29523id;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getId() {
            return this.f29523id;
        }

        public void setId(String str) {
            this.f29523id = str;
        }
    }
}
