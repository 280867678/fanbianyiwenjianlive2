package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ADResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.SplashAD */
/* loaded from: classes.dex */
public final class SplashAD {
    private final int during;
    private final String href;
    private final String icon;

    public SplashAD(String str, String str2, int i) {
        C5964j.m2153e(str, "href");
        C5964j.m2153e(str2, "icon");
        this.href = str;
        this.icon = str2;
        this.during = i;
    }

    public static /* synthetic */ SplashAD copy$default(SplashAD splashAD, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = splashAD.href;
        }
        if ((i2 & 2) != 0) {
            str2 = splashAD.icon;
        }
        if ((i2 & 4) != 0) {
            i = splashAD.during;
        }
        return splashAD.copy(str, str2, i);
    }

    public final String component1() {
        return this.href;
    }

    public final String component2() {
        return this.icon;
    }

    public final int component3() {
        return this.during;
    }

    public final SplashAD copy(String str, String str2, int i) {
        C5964j.m2153e(str, "href");
        C5964j.m2153e(str2, "icon");
        return new SplashAD(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplashAD)) {
            return false;
        }
        SplashAD splashAD = (SplashAD) obj;
        return C5964j.m2157a(this.href, splashAD.href) && C5964j.m2157a(this.icon, splashAD.icon) && this.during == splashAD.during;
    }

    public final int getDuring() {
        return this.during;
    }

    public final String getHref() {
        return this.href;
    }

    public final String getIcon() {
        return this.icon;
    }

    public int hashCode() {
        return Integer.hashCode(this.during) + outline.m3647S(this.icon, this.href.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SplashAD(href=");
        T.append(this.href);
        T.append(", icon=");
        T.append(this.icon);
        T.append(", during=");
        return outline.m3658H(T, this.during, ')');
    }
}
