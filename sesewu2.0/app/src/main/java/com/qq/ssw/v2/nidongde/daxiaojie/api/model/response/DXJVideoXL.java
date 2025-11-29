package com.qq.ssw.v2.nidongde.daxiaojie.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DXJVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoXL */
/* loaded from: classes.dex */
public final class DXJVideoXL {
    private final String xl1;
    private final String xl2;

    public DXJVideoXL(String str, String str2) {
        C5964j.m2153e(str, "xl1");
        C5964j.m2153e(str2, "xl2");
        this.xl1 = str;
        this.xl2 = str2;
    }

    public static /* synthetic */ DXJVideoXL copy$default(DXJVideoXL dXJVideoXL, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dXJVideoXL.xl1;
        }
        if ((i & 2) != 0) {
            str2 = dXJVideoXL.xl2;
        }
        return dXJVideoXL.copy(str, str2);
    }

    public final String component1() {
        return this.xl1;
    }

    public final String component2() {
        return this.xl2;
    }

    public final DXJVideoXL copy(String str, String str2) {
        C5964j.m2153e(str, "xl1");
        C5964j.m2153e(str2, "xl2");
        return new DXJVideoXL(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DXJVideoXL)) {
            return false;
        }
        DXJVideoXL dXJVideoXL = (DXJVideoXL) obj;
        return C5964j.m2157a(this.xl1, dXJVideoXL.xl1) && C5964j.m2157a(this.xl2, dXJVideoXL.xl2);
    }

    public final String getVideoBaseUrl() {
        boolean z = true;
        if (this.xl1.length() > 0) {
            return this.xl1;
        }
        if (this.xl2.length() <= 0) {
            z = false;
        }
        return z ? this.xl2 : "";
    }

    public final String getXl1() {
        return this.xl1;
    }

    public final String getXl2() {
        return this.xl2;
    }

    public int hashCode() {
        return this.xl2.hashCode() + (this.xl1.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DXJVideoXL(xl1=");
        T.append(this.xl1);
        T.append(", xl2=");
        return outline.m3654L(T, this.xl2, ')');
    }
}
