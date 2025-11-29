package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuHanManComicsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuShouYeCategory */
/* loaded from: classes.dex */
public final class ManManLuShouYeCategory {
    private final String name;
    private final String tag;

    public ManManLuShouYeCategory(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "tag");
        this.name = str;
        this.tag = str2;
    }

    public static /* synthetic */ ManManLuShouYeCategory copy$default(ManManLuShouYeCategory manManLuShouYeCategory, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = manManLuShouYeCategory.name;
        }
        if ((i & 2) != 0) {
            str2 = manManLuShouYeCategory.tag;
        }
        return manManLuShouYeCategory.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.tag;
    }

    public final ManManLuShouYeCategory copy(String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "tag");
        return new ManManLuShouYeCategory(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuShouYeCategory)) {
            return false;
        }
        ManManLuShouYeCategory manManLuShouYeCategory = (ManManLuShouYeCategory) obj;
        return C5964j.m2157a(this.name, manManLuShouYeCategory.name) && C5964j.m2157a(this.tag, manManLuShouYeCategory.tag);
    }

    public final String getName() {
        return this.name;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        return this.tag.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuShouYeCategory(name=");
        T.append(this.name);
        T.append(", tag=");
        return outline.m3654L(T, this.tag, ')');
    }
}
