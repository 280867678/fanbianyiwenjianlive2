package com.one.tomato.entity;

import com.one.tomato.entity.db.CityDBean;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes3.dex */
public class ProvinceBean {
    private ArrayList<CityDBean> cityList;
    private String provinceCode;
    private String provinceName;

    public ProvinceBean(String str) {
        this.provinceName = str;
    }

    public String getProvinceCode() {
        return this.provinceCode;
    }

    public void setProvinceCode(String str) {
        this.provinceCode = str;
    }

    public String getProvinceName() {
        return this.provinceName;
    }

    public void setProvinceName(String str) {
        this.provinceName = str;
    }

    public ArrayList<CityDBean> getCityList() {
        return this.cityList;
    }

    public void setCityList(ArrayList<CityDBean> arrayList) {
        this.cityList = arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProvinceBean)) {
            return false;
        }
        return Objects.equals(getProvinceName(), ((ProvinceBean) obj).getProvinceName());
    }

    public int hashCode() {
        return Objects.hash(getProvinceName());
    }
}
