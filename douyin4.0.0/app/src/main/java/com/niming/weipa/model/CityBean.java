package com.niming.weipa.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class CityBean implements Serializable {

    /* renamed from: id */
    private int f29283id;
    private boolean isSelected;
    private int pid;
    private String province;
    private List<SearchSonCityBean> search_son_city;
    private List<SearchSonCityBean> son_city;

    public List<SearchSonCityBean> getSon_city() {
        return this.son_city;
    }

    public void setSon_city(List<SearchSonCityBean> list) {
        this.son_city = list;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public int getId() {
        return this.f29283id;
    }

    public void setId(int i) {
        this.f29283id = i;
    }

    public int getPid() {
        return this.pid;
    }

    public void setPid(int i) {
        this.pid = i;
    }

    public String getProvince() {
        return this.province;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public List<SearchSonCityBean> getSearch_son_city() {
        return this.search_son_city;
    }

    public void setSearch_son_city(List<SearchSonCityBean> list) {
        this.search_son_city = list;
    }

    /* loaded from: classes2.dex */
    public static class SearchSonCityBean implements Serializable {
        private String city;

        /* renamed from: id */
        private int f29284id;
        private int pid;

        public int getId() {
            return this.f29284id;
        }

        public void setId(int i) {
            this.f29284id = i;
        }

        public int getPid() {
            return this.pid;
        }

        public void setPid(int i) {
            this.pid = i;
        }

        public String getCity() {
            return this.city;
        }

        public void setCity(String str) {
            this.city = str;
        }
    }
}
