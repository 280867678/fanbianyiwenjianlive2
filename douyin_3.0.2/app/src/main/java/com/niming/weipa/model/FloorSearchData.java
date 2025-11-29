package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class FloorSearchData {

    /* renamed from: ad */
    private List<Ad2> f27036ad;
    private String bulletin;
    private List<ListBean> list;

    public String getBulletin() {
        return this.bulletin;
    }

    public void setBulletin(String str) {
        this.bulletin = str;
    }

    public List<Ad2> getAd() {
        return this.f27036ad;
    }

    public void setAd(List<Ad2> list) {
        this.f27036ad = list;
    }

    public List<ListBean> getList() {
        return this.list;
    }

    public void setList(List<ListBean> list) {
        this.list = list;
    }

    /* loaded from: classes2.dex */
    public static class ListBean {
        private String province;
        private List<String> son_city;

        public String getProvince() {
            return this.province;
        }

        public void setProvince(String str) {
            this.province = str;
        }

        public List<String> getSon_city() {
            return this.son_city;
        }

        public void setSon_city(List<String> list) {
            this.son_city = list;
        }
    }
}
