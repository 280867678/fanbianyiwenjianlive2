package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuNovelCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuCategory */
/* loaded from: classes.dex */
public final class ManManLuCategory {

    /* renamed from: id */
    private final int f2851id;
    private final String name;

    public ManManLuCategory(int i, String str) {
        C5964j.m2153e(str, "name");
        this.f2851id = i;
        this.name = str;
    }

    public static /* synthetic */ ManManLuCategory copy$default(ManManLuCategory manManLuCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = manManLuCategory.f2851id;
        }
        if ((i2 & 2) != 0) {
            str = manManLuCategory.name;
        }
        return manManLuCategory.copy(i, str);
    }

    public final int component1() {
        return this.f2851id;
    }

    public final String component2() {
        return this.name;
    }

    public final ManManLuCategory copy(int i, String str) {
        C5964j.m2153e(str, "name");
        return new ManManLuCategory(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuCategory)) {
            return false;
        }
        ManManLuCategory manManLuCategory = (ManManLuCategory) obj;
        return this.f2851id == manManLuCategory.f2851id && C5964j.m2157a(this.name, manManLuCategory.name);
    }

    public final int getId() {
        return this.f2851id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (Integer.hashCode(this.f2851id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ManManLuCategory(id=");
        T.append(this.f2851id);
        T.append(", name=");
        return outline.m3654L(T, this.name, ')');
    }
}
