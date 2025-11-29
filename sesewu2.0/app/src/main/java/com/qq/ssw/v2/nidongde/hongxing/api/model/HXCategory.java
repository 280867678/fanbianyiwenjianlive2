package com.qq.ssw.v2.nidongde.hongxing.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXCategory */
/* loaded from: classes.dex */
public final class HXCategory {

    /* renamed from: id */
    private final int f2761id;
    private final String title;

    public HXCategory(int i, String str) {
        C5964j.m2153e(str, "title");
        this.f2761id = i;
        this.title = str;
    }

    public static /* synthetic */ HXCategory copy$default(HXCategory hXCategory, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hXCategory.f2761id;
        }
        if ((i2 & 2) != 0) {
            str = hXCategory.title;
        }
        return hXCategory.copy(i, str);
    }

    public final int component1() {
        return this.f2761id;
    }

    public final String component2() {
        return this.title;
    }

    public final HXCategory copy(int i, String str) {
        C5964j.m2153e(str, "title");
        return new HXCategory(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXCategory)) {
            return false;
        }
        HXCategory hXCategory = (HXCategory) obj;
        return this.f2761id == hXCategory.f2761id && C5964j.m2157a(this.title, hXCategory.title);
    }

    public final int getId() {
        return this.f2761id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + (Integer.hashCode(this.f2761id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXCategory(id=");
        T.append(this.f2761id);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
