package com.cxw.hv_xj.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class VodInfoEntity {
    public final int encurl;
    public final String httpurl;
    public final int isfavorite;
    public final int iszan;

    public VodInfoEntity(int i, String str, int i2, int i3) {
        C1907tw.OooO0o0(str, "httpurl");
        this.encurl = i;
        this.httpurl = str;
        this.isfavorite = i2;
        this.iszan = i3;
    }

    public static /* synthetic */ VodInfoEntity copy$default(VodInfoEntity vodInfoEntity, int i, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = vodInfoEntity.encurl;
        }
        if ((i4 & 2) != 0) {
            str = vodInfoEntity.httpurl;
        }
        if ((i4 & 4) != 0) {
            i2 = vodInfoEntity.isfavorite;
        }
        if ((i4 & 8) != 0) {
            i3 = vodInfoEntity.iszan;
        }
        return vodInfoEntity.copy(i, str, i2, i3);
    }

    public final int component1() {
        return this.encurl;
    }

    public final String component2() {
        return this.httpurl;
    }

    public final int component3() {
        return this.isfavorite;
    }

    public final int component4() {
        return this.iszan;
    }

    public final VodInfoEntity copy(int i, String str, int i2, int i3) {
        C1907tw.OooO0o0(str, "httpurl");
        return new VodInfoEntity(i, str, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodInfoEntity)) {
            return false;
        }
        VodInfoEntity vodInfoEntity = (VodInfoEntity) obj;
        return this.encurl == vodInfoEntity.encurl && C1907tw.OooO00o(this.httpurl, vodInfoEntity.httpurl) && this.isfavorite == vodInfoEntity.isfavorite && this.iszan == vodInfoEntity.iszan;
    }

    public final int getEncurl() {
        return this.encurl;
    }

    public final String getHttpurl() {
        return this.httpurl;
    }

    public final int getIsfavorite() {
        return this.isfavorite;
    }

    public final int getIszan() {
        return this.iszan;
    }

    public int hashCode() {
        int i = this.encurl * 31;
        String str = this.httpurl;
        return ((((i + (str != null ? str.hashCode() : 0)) * 31) + this.isfavorite) * 31) + this.iszan;
    }

    public String toString() {
        return "VodInfoEntity(encurl=" + this.encurl + ", httpurl=" + this.httpurl + ", isfavorite=" + this.isfavorite + ", iszan=" + this.iszan + ")";
    }
}
