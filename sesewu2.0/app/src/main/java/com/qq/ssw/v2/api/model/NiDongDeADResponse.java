package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NiDongDeAppListResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.NiDongDeADResponse */
/* loaded from: classes.dex */
public final class NiDongDeADResponse {
    private final String href;
    private final String icon;
    private final String pkgName;
    private final String title;

    public NiDongDeADResponse(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "href", str2, "icon", str3, "title", str4, "pkgName");
        this.href = str;
        this.icon = str2;
        this.title = str3;
        this.pkgName = str4;
    }

    public static /* synthetic */ NiDongDeADResponse copy$default(NiDongDeADResponse niDongDeADResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = niDongDeADResponse.href;
        }
        if ((i & 2) != 0) {
            str2 = niDongDeADResponse.icon;
        }
        if ((i & 4) != 0) {
            str3 = niDongDeADResponse.title;
        }
        if ((i & 8) != 0) {
            str4 = niDongDeADResponse.pkgName;
        }
        return niDongDeADResponse.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.href;
    }

    public final String component2() {
        return this.icon;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.pkgName;
    }

    public final NiDongDeADResponse copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "href");
        C5964j.m2153e(str2, "icon");
        C5964j.m2153e(str3, "title");
        C5964j.m2153e(str4, "pkgName");
        return new NiDongDeADResponse(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NiDongDeADResponse)) {
            return false;
        }
        NiDongDeADResponse niDongDeADResponse = (NiDongDeADResponse) obj;
        return C5964j.m2157a(this.href, niDongDeADResponse.href) && C5964j.m2157a(this.icon, niDongDeADResponse.icon) && C5964j.m2157a(this.title, niDongDeADResponse.title) && C5964j.m2157a(this.pkgName, niDongDeADResponse.pkgName);
    }

    public final String getHref() {
        return this.href;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getPkgName() {
        return this.pkgName;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.pkgName.hashCode() + outline.m3647S(this.title, outline.m3647S(this.icon, this.href.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NiDongDeADResponse(href=");
        T.append(this.href);
        T.append(", icon=");
        T.append(this.icon);
        T.append(", title=");
        T.append(this.title);
        T.append(", pkgName=");
        return outline.m3654L(T, this.pkgName, ')');
    }
}
