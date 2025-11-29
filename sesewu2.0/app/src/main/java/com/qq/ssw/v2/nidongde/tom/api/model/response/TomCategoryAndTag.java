package com.qq.ssw.v2.nidongde.tom.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TomCategoryAndTag.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tom.api.model.response.TomCategoryAndTag */
/* loaded from: classes.dex */
public final class TomCategoryAndTag {

    /* renamed from: id */
    private final int f2981id;
    private final String title;

    public TomCategoryAndTag(int i, String str) {
        C5964j.m2153e(str, "title");
        this.f2981id = i;
        this.title = str;
    }

    public static /* synthetic */ TomCategoryAndTag copy$default(TomCategoryAndTag tomCategoryAndTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tomCategoryAndTag.f2981id;
        }
        if ((i2 & 2) != 0) {
            str = tomCategoryAndTag.title;
        }
        return tomCategoryAndTag.copy(i, str);
    }

    public final int component1() {
        return this.f2981id;
    }

    public final String component2() {
        return this.title;
    }

    public final TomCategoryAndTag copy(int i, String str) {
        C5964j.m2153e(str, "title");
        return new TomCategoryAndTag(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomCategoryAndTag)) {
            return false;
        }
        TomCategoryAndTag tomCategoryAndTag = (TomCategoryAndTag) obj;
        return this.f2981id == tomCategoryAndTag.f2981id && C5964j.m2157a(this.title, tomCategoryAndTag.title);
    }

    public final int getId() {
        return this.f2981id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + (Integer.hashCode(this.f2981id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TomCategoryAndTag(id=");
        T.append(this.f2981id);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
