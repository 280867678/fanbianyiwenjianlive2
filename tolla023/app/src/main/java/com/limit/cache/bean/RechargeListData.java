package com.limit.cache.bean;

import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class RechargeListData {

    /* renamed from: id */
    private final String f23118id;
    private final String info;
    private boolean isChecked;
    private final String logo;
    private final String show_name;
    private final int type;

    public RechargeListData(String str, String str2, String str3, int i, String str4, boolean z) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "show_name");
        C7603l.m1980e(str3, "logo");
        C7603l.m1980e(str4, "info");
        this.f23118id = str;
        this.show_name = str2;
        this.logo = str3;
        this.type = i;
        this.info = str4;
        this.isChecked = z;
    }

    public static /* synthetic */ RechargeListData copy$default(RechargeListData rechargeListData, String str, String str2, String str3, int i, String str4, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rechargeListData.f23118id;
        }
        if ((i2 & 2) != 0) {
            str2 = rechargeListData.show_name;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = rechargeListData.logo;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            i = rechargeListData.type;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str4 = rechargeListData.info;
        }
        String str7 = str4;
        if ((i2 & 32) != 0) {
            z = rechargeListData.isChecked;
        }
        return rechargeListData.copy(str, str5, str6, i3, str7, z);
    }

    public final String component1() {
        return this.f23118id;
    }

    public final String component2() {
        return this.show_name;
    }

    public final String component3() {
        return this.logo;
    }

    public final int component4() {
        return this.type;
    }

    public final String component5() {
        return this.info;
    }

    public final boolean component6() {
        return this.isChecked;
    }

    public final RechargeListData copy(String str, String str2, String str3, int i, String str4, boolean z) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "show_name");
        C7603l.m1980e(str3, "logo");
        C7603l.m1980e(str4, "info");
        return new RechargeListData(str, str2, str3, i, str4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RechargeListData)) {
            return false;
        }
        RechargeListData rechargeListData = (RechargeListData) obj;
        return C7603l.m1984a(this.f23118id, rechargeListData.f23118id) && C7603l.m1984a(this.show_name, rechargeListData.show_name) && C7603l.m1984a(this.logo, rechargeListData.logo) && this.type == rechargeListData.type && C7603l.m1984a(this.info, rechargeListData.info) && this.isChecked == rechargeListData.isChecked;
    }

    public final String getId() {
        return this.f23118id;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getShow_name() {
        return this.show_name;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((((((((this.f23118id.hashCode() * 31) + this.show_name.hashCode()) * 31) + this.logo.hashCode()) * 31) + this.type) * 31) + this.info.hashCode()) * 31;
        boolean z = this.isChecked;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return hashCode + i;
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public String toString() {
        return "RechargeListData(id=" + this.f23118id + ", show_name=" + this.show_name + ", logo=" + this.logo + ", type=" + this.type + ", info=" + this.info + ", isChecked=" + this.isChecked + ')';
    }
}
