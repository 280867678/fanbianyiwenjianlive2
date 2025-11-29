package com.seven.movie.player.mvp.model.entity.rep;

import java.util.List;

/* loaded from: classes3.dex */
public class PSelectNotice {
    private List<DataListBean> dataList;
    private int popWay;

    public int getPopWay() {
        return this.popWay;
    }

    public void setPopWay(int i) {
        this.popWay = i;
    }

    public List<DataListBean> getDataList() {
        return this.dataList;
    }

    public void setDataList(List<DataListBean> list) {
        this.dataList = list;
    }

    /* loaded from: classes3.dex */
    public static class DataListBean {
        private int displayWay;
        private int ejectionMode;

        /* renamed from: id */
        private Object f2656id;
        private String imgAddress;
        private String imgUrl;
        private int imgUrlWay;
        private String noticeName;
        private String noticeUrl;
        private long time;

        public Object getId() {
            return this.f2656id;
        }

        public void setId(Object obj) {
            this.f2656id = obj;
        }

        public String getNoticeName() {
            return this.noticeName;
        }

        public void setNoticeName(String str) {
            this.noticeName = str;
        }

        public String getNoticeUrl() {
            return this.noticeUrl;
        }

        public void setNoticeUrl(String str) {
            this.noticeUrl = str;
        }

        public int getEjectionMode() {
            return this.ejectionMode;
        }

        public void setEjectionMode(int i) {
            this.ejectionMode = i;
        }

        public String getImgAddress() {
            return this.imgAddress;
        }

        public void setImgAddress(String str) {
            this.imgAddress = str;
        }

        public String getImgUrl() {
            return this.imgUrl;
        }

        public void setImgUrl(String str) {
            this.imgUrl = str;
        }

        public int getImgUrlWay() {
            return this.imgUrlWay;
        }

        public void setImgUrlWay(int i) {
            this.imgUrlWay = i;
        }

        public int getDisplayWay() {
            return this.displayWay;
        }

        public void setDisplayWay(int i) {
            this.displayWay = i;
        }

        public long getTime() {
            return this.time;
        }

        public void setTime(long j) {
            this.time = j;
        }
    }
}
