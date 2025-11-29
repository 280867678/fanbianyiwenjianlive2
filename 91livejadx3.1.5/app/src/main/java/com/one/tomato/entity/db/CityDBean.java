package com.one.tomato.entity.db;

import java.util.Objects;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes3.dex */
public class CityDBean extends LitePalSupport {
    private String cityCode;
    private String cityName;
    private String provinceCode;

    public CityDBean(String str) {
        this.cityName = str;
    }

    public String getCityName() {
        return this.cityName;
    }

    public void setCityName(String str) {
        this.cityName = str;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public void setCityCode(String str) {
        this.cityCode = str;
    }

    public String getProvinceCode() {
        return this.provinceCode;
    }

    public void setProvinceCode(String str) {
        this.provinceCode = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CityDBean)) {
            return false;
        }
        return Objects.equals(getCityName(), ((CityDBean) obj).getCityName());
    }

    public int hashCode() {
        return Objects.hash(getCityCode());
    }
}
