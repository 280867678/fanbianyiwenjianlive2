package com.niming.weipa.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class CityBean implements Serializable {
    private int id;
    private boolean isSelected;
    private int pid;
    private String province;
    private List<SearchSonCityBean> search_son_city;
    private List<SearchSonCityBean> son_city;

    /* loaded from: classes2.dex */
    public static class SearchSonCityBean implements Serializable {
        private String city;
        private int id;
        private int pid;

        public String getCity() {
            return this.city;
        }

        public int getId() {
            return this.id;
        }

        public int getPid() {
            return this.pid;
        }

        public void setCity(String str) {
            this.city = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setPid(int i) {
            this.pid = i;
        }
    }

    public int getId() {
        return this.id;
    }

    public int getPid() {
        return this.pid;
    }

    public String getProvince() {
        return this.province;
    }

    public List<SearchSonCityBean> getSearch_son_city() {
        return this.search_son_city;
    }

    public List<SearchSonCityBean> getSon_city() {
        return this.son_city;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setPid(int i) {
        this.pid = i;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public void setSearch_son_city(List<SearchSonCityBean> list) {
        this.search_son_city = list;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public void setSon_city(List<SearchSonCityBean> list) {
        this.son_city = list;
    }
}
