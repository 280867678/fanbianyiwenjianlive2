package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ADResponse.kt */
/* renamed from: com.qq.ssw.v2.api.model.ADModel */
/* loaded from: classes.dex */
public final class ADModel {
    private final String href;
    private final String icon;

    public ADModel(String str, String str2) {
        C5964j.m2153e(str, "href");
        C5964j.m2153e(str2, "icon");
        this.href = str;
        this.icon = str2;
    }

    public static /* synthetic */ ADModel copy$default(ADModel aDModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aDModel.href;
        }
        if ((i & 2) != 0) {
            str2 = aDModel.icon;
        }
        return aDModel.copy(str, str2);
    }

    public final String component1() {
        return this.href;
    }

    public final String component2() {
        return this.icon;
    }

    public final ADModel copy(String str, String str2) {
        C5964j.m2153e(str, "href");
        C5964j.m2153e(str2, "icon");
        return new ADModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ADModel)) {
            return false;
        }
        ADModel aDModel = (ADModel) obj;
        return C5964j.m2157a(this.href, aDModel.href) && C5964j.m2157a(this.icon, aDModel.icon);
    }

    public final String getHref() {
        return this.href;
    }

    public final String getIcon() {
        return this.icon;
    }

    public int hashCode() {
        return this.icon.hashCode() + (this.href.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ADModel(href=");
        T.append(this.href);
        T.append(", icon=");
        return outline.m3654L(T, this.icon, ')');
    }
}
