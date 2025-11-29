package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NiDongDeAppModel.kt */
/* renamed from: com.qq.ssw.v2.api.model.NiDongDeAppModel */
/* loaded from: classes.dex */
public final class NiDongDeAppModel {
    private final int appRight;
    private final String appTitle;
    private final String href;
    private final String iconUrl;

    /* renamed from: id */
    private final int f2670id;
    private final boolean isHot;
    private final int kind;

    public NiDongDeAppModel(int i, String str, String str2, int i2, String str3, boolean z, int i3) {
        outline.m3612n0(str, "appTitle", str2, "href", str3, "iconUrl");
        this.f2670id = i;
        this.appTitle = str;
        this.href = str2;
        this.kind = i2;
        this.iconUrl = str3;
        this.isHot = z;
        this.appRight = i3;
    }

    public static /* synthetic */ NiDongDeAppModel copy$default(NiDongDeAppModel niDongDeAppModel, int i, String str, String str2, int i2, String str3, boolean z, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = niDongDeAppModel.f2670id;
        }
        if ((i4 & 2) != 0) {
            str = niDongDeAppModel.appTitle;
        }
        String str4 = str;
        if ((i4 & 4) != 0) {
            str2 = niDongDeAppModel.href;
        }
        String str5 = str2;
        if ((i4 & 8) != 0) {
            i2 = niDongDeAppModel.kind;
        }
        int i5 = i2;
        if ((i4 & 16) != 0) {
            str3 = niDongDeAppModel.iconUrl;
        }
        String str6 = str3;
        if ((i4 & 32) != 0) {
            z = niDongDeAppModel.isHot;
        }
        boolean z2 = z;
        if ((i4 & 64) != 0) {
            i3 = niDongDeAppModel.appRight;
        }
        return niDongDeAppModel.copy(i, str4, str5, i5, str6, z2, i3);
    }

    public final int component1() {
        return this.f2670id;
    }

    public final String component2() {
        return this.appTitle;
    }

    public final String component3() {
        return this.href;
    }

    public final int component4() {
        return this.kind;
    }

    public final String component5() {
        return this.iconUrl;
    }

    public final boolean component6() {
        return this.isHot;
    }

    public final int component7() {
        return this.appRight;
    }

    public final NiDongDeAppModel copy(int i, String str, String str2, int i2, String str3, boolean z, int i3) {
        C5964j.m2153e(str, "appTitle");
        C5964j.m2153e(str2, "href");
        C5964j.m2153e(str3, "iconUrl");
        return new NiDongDeAppModel(i, str, str2, i2, str3, z, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NiDongDeAppModel)) {
            return false;
        }
        NiDongDeAppModel niDongDeAppModel = (NiDongDeAppModel) obj;
        return this.f2670id == niDongDeAppModel.f2670id && C5964j.m2157a(this.appTitle, niDongDeAppModel.appTitle) && C5964j.m2157a(this.href, niDongDeAppModel.href) && this.kind == niDongDeAppModel.kind && C5964j.m2157a(this.iconUrl, niDongDeAppModel.iconUrl) && this.isHot == niDongDeAppModel.isHot && this.appRight == niDongDeAppModel.appRight;
    }

    public final int getAppRight() {
        return this.appRight;
    }

    public final String getAppTitle() {
        return this.appTitle;
    }

    public final String getHref() {
        return this.href;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getId() {
        return this.f2670id;
    }

    public final int getKind() {
        return this.kind;
    }

    public int hashCode() {
        int S = outline.m3647S(this.iconUrl, outline.m3637b(this.kind, outline.m3647S(this.href, outline.m3647S(this.appTitle, Integer.hashCode(this.f2670id) * 31, 31), 31), 31), 31);
        boolean z = this.isHot;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return Integer.hashCode(this.appRight) + ((S + i) * 31);
    }

    public final boolean isHot() {
        return this.isHot;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NiDongDeAppModel(id=");
        T.append(this.f2670id);
        T.append(", appTitle=");
        T.append(this.appTitle);
        T.append(", href=");
        T.append(this.href);
        T.append(", kind=");
        T.append(this.kind);
        T.append(", iconUrl=");
        T.append(this.iconUrl);
        T.append(", isHot=");
        T.append(this.isHot);
        T.append(", appRight=");
        return outline.m3658H(T, this.appRight, ')');
    }
}
