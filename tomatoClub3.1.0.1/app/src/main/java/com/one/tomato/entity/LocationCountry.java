package com.one.tomato.entity;

import java.util.Objects;

/* loaded from: classes.dex */
public class LocationCountry {
    private String countryCode;
    private String countryName;
    private String shortPinyin;

    public LocationCountry(String str) {
        this.countryName = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCountry)) {
            return false;
        }
        return Objects.equals(getCountryName(), ((LocationCountry) obj).getCountryName());
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getCountryName() {
        return this.countryName;
    }

    public String getShortPinyin() {
        return this.shortPinyin;
    }

    public int hashCode() {
        return Objects.hash(getCountryName());
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setCountryName(String str) {
        this.countryName = str;
    }

    public void setShortPinyin(String str) {
        this.shortPinyin = str;
    }
}
