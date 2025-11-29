package com.one.cucumber.entity;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class Channel {
    private int cls;

    /* renamed from: id */
    private int f29485id;
    private String modName;
    private ArrayList<SubclassBean> subclass;
    private String thumbnail;

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public String getModName() {
        return this.modName;
    }

    public void setModName(String str) {
        this.modName = str;
    }

    public int getId() {
        return this.f29485id;
    }

    public void setId(int i) {
        this.f29485id = i;
    }

    public int getCls() {
        return this.cls;
    }

    public void setCls(int i) {
        this.cls = i;
    }

    public ArrayList<SubclassBean> getSubclass() {
        return this.subclass;
    }

    public void setSubclass(ArrayList<SubclassBean> arrayList) {
        this.subclass = arrayList;
    }

    /* loaded from: classes4.dex */
    public static class SubclassBean {
        private int banId;
        private String banImage;
        private String banLink;
        private String banName;
        private int clsId;
        private int deviceType;
        private String intro;
        private String lastUpdateTime;
        private int linkType;
        private int movId;
        private int navCls;
        private int navId;
        private String navImage;
        private String navLink;
        private String navName;

        public int getClsId() {
            return this.clsId;
        }

        public void setClsId(int i) {
            this.clsId = i;
        }

        public String getLastUpdateTime() {
            return this.lastUpdateTime;
        }

        public void setLastUpdateTime(String str) {
            this.lastUpdateTime = str;
        }

        public String getIntro() {
            return this.intro;
        }

        public void setIntro(String str) {
            this.intro = str;
        }

        public String getBanImage() {
            return this.banImage;
        }

        public void setBanImage(String str) {
            this.banImage = str;
        }

        public int getDeviceType() {
            return this.deviceType;
        }

        public void setDeviceType(int i) {
            this.deviceType = i;
        }

        public String getBanName() {
            return this.banName;
        }

        public void setBanName(String str) {
            this.banName = str;
        }

        public String getBanLink() {
            return this.banLink;
        }

        public void setBanLink(String str) {
            this.banLink = str;
        }

        public int getBanId() {
            return this.banId;
        }

        public void setBanId(int i) {
            this.banId = i;
        }

        public int getLinkType() {
            return this.linkType;
        }

        public void setLinkType(int i) {
            this.linkType = i;
        }

        public int getMovId() {
            return this.movId;
        }

        public void setMovId(int i) {
            this.movId = i;
        }

        public int getNavId() {
            return this.navId;
        }

        public void setNavId(int i) {
            this.navId = i;
        }

        public int getNavCls() {
            return this.navCls;
        }

        public void setNavCls(int i) {
            this.navCls = i;
        }

        public String getNavName() {
            return this.navName;
        }

        public void setNavName(String str) {
            this.navName = str;
        }

        public String getNavImage() {
            return this.navImage;
        }

        public void setNavImage(String str) {
            this.navImage = str;
        }

        public String getNavLink() {
            return this.navLink;
        }

        public void setNavLink(String str) {
            this.navLink = str;
        }
    }
}
