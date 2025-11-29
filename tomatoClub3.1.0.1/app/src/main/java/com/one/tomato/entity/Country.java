package com.one.tomato.entity;

/* loaded from: classes.dex */
public class Country extends rh {
    private String countryCode;
    private String countryName;
    private boolean isTop;

    public Country(String str) {
        this.countryCode = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Country)) {
            return false;
        }
        Country country = (Country) obj;
        return this == country || this.countryCode.equals(country.getCountryCode());
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getCountryName() {
        return this.countryName;
    }

    @Override // defpackage.rh
    public String getTarget() {
        return this.countryName;
    }

    public int hashCode() {
        return this.countryCode.hashCode();
    }

    @Override // defpackage.rh
    public boolean isNeedToPinyin() {
        return !this.isTop;
    }

    @Override // defpackage.qh, com.mcxtzhang.indexlib.suspension.a
    public boolean isShowSuspension() {
        return !this.isTop;
    }

    public boolean isTop() {
        return this.isTop;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setCountryName(String str) {
        this.countryName = str;
    }

    public Country setTop(boolean z) {
        this.isTop = z;
        return this;
    }

    public Country(String str, String str2) {
        this.countryCode = str;
        this.countryName = str2;
    }
}
