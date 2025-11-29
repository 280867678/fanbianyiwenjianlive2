package com.one.tomato.entity;

import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public class LocationProvince {
    private ArrayList<LocationCity> cityList;
    private String provinceCode;
    private String provinceName;

    public LocationProvince(String str) {
        this.provinceName = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationProvince)) {
            return false;
        }
        return Objects.equals(getProvinceName(), ((LocationProvince) obj).getProvinceName());
    }

    public ArrayList<LocationCity> getCityList() {
        return this.cityList;
    }

    public String getProvinceCode() {
        return this.provinceCode;
    }

    public String getProvinceName() {
        return this.provinceName;
    }

    public int hashCode() {
        return Objects.hash(getProvinceName());
    }

    public void setCityList(ArrayList<LocationCity> arrayList) {
        this.cityList = arrayList;
    }

    public void setProvinceCode(String str) {
        this.provinceCode = str;
    }

    public void setProvinceName(String str) {
        this.provinceName = str;
    }
}
