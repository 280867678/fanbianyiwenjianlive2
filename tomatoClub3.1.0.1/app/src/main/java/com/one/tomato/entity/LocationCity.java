package com.one.tomato.entity;

import java.util.Objects;

/* loaded from: classes.dex */
public class LocationCity {
    private String cityCode;
    private String cityName;
    private String provinceCode;

    public LocationCity(String str) {
        this.cityName = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCity)) {
            return false;
        }
        return Objects.equals(getCityName(), ((LocationCity) obj).getCityName());
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public String getCityName() {
        return this.cityName;
    }

    public String getProvinceCode() {
        return this.provinceCode;
    }

    public int hashCode() {
        return Objects.hash(getCityName());
    }

    public void setCityCode(String str) {
        this.cityCode = str;
    }

    public void setCityName(String str) {
        this.cityName = str;
    }

    public void setProvinceCode(String str) {
        this.provinceCode = str;
    }
}
