package com.one.cucumber.entity;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class StartUpAD {
    private String adName;
    private int browserFlag;
    private ArrayList<CfgAdRslDtoListBean> cfgAdRslDtoList;
    private int downloadFlag;

    /* renamed from: id */
    private int f29554id;
    private String linkAddr;
    private int showSec;
    private String thumbnail;

    public int getBrowserFlag() {
        return this.browserFlag;
    }

    public void setBrowserFlag(int i) {
        this.browserFlag = i;
    }

    public int getDownloadFlag() {
        return this.downloadFlag;
    }

    public void setDownloadFlag(int i) {
        this.downloadFlag = i;
    }

    public ArrayList<CfgAdRslDtoListBean> getCfgAdRslDtoList() {
        return this.cfgAdRslDtoList;
    }

    public void setCfgAdRslDtoList(ArrayList<CfgAdRslDtoListBean> arrayList) {
        this.cfgAdRslDtoList = arrayList;
    }

    /* loaded from: classes4.dex */
    public static class CfgAdRslDtoListBean {
        private int adId;
        private String resolution;
        private String thumbnail;

        public int getAdId() {
            return this.adId;
        }

        public void setAdId(int i) {
            this.adId = i;
        }

        public String getResolution() {
            return this.resolution;
        }

        public void setResolution(String str) {
            this.resolution = str;
        }

        public String getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(String str) {
            this.thumbnail = str;
        }
    }

    public int getId() {
        return this.f29554id;
    }

    public void setId(int i) {
        this.f29554id = i;
    }

    public String getAdName() {
        return this.adName;
    }

    public void setAdName(String str) {
        this.adName = str;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public String getLinkAddr() {
        return this.linkAddr;
    }

    public void setLinkAddr(String str) {
        this.linkAddr = str;
    }

    public int getShowSec() {
        return this.showSec;
    }

    public void setShowSec(int i) {
        this.showSec = i;
    }
}
