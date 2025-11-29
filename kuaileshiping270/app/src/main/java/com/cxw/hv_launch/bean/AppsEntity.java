package com.cxw.hv_launch.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class AppsEntity {
    public final int img;
    public final String name;
    public final String param;
    public final String path;

    public AppsEntity(String str, int i, String str2, String str3) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "path");
        C1907tw.OooO0o0(str3, "param");
        this.name = str;
        this.img = i;
        this.path = str2;
        this.param = str3;
    }

    public static /* synthetic */ AppsEntity copy$default(AppsEntity appsEntity, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = appsEntity.name;
        }
        if ((i2 & 2) != 0) {
            i = appsEntity.img;
        }
        if ((i2 & 4) != 0) {
            str2 = appsEntity.path;
        }
        if ((i2 & 8) != 0) {
            str3 = appsEntity.param;
        }
        return appsEntity.copy(str, i, str2, str3);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.img;
    }

    public final String component3() {
        return this.path;
    }

    public final String component4() {
        return this.param;
    }

    public final AppsEntity copy(String str, int i, String str2, String str3) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "path");
        C1907tw.OooO0o0(str3, "param");
        return new AppsEntity(str, i, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppsEntity)) {
            return false;
        }
        AppsEntity appsEntity = (AppsEntity) obj;
        return C1907tw.OooO00o(this.name, appsEntity.name) && this.img == appsEntity.img && C1907tw.OooO00o(this.path, appsEntity.path) && C1907tw.OooO00o(this.param, appsEntity.param);
    }

    public final int getImg() {
        return this.img;
    }

    public final String getName() {
        return this.name;
    }

    public final String getParam() {
        return this.param;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        String str = this.name;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.img) * 31;
        String str2 = this.path;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.param;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "AppsEntity(name=" + this.name + ", img=" + this.img + ", path=" + this.path + ", param=" + this.param + ")";
    }

    public /* synthetic */ AppsEntity(String str, int i, String str2, String str3, int i2, C1728ow owVar) {
        this(str, i, str2, (i2 & 8) != 0 ? "" : str3);
    }
}
