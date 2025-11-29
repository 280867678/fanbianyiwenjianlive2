package com.qq.ssw.v2.nidongde.hongxing.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXCategoryResponse */
/* loaded from: classes.dex */
public final class HXCategoryResponse {
    private final List<HXCategory> children;

    /* renamed from: id */
    private final int f2762id;
    private final String title;

    public HXCategoryResponse(int i, String str, List<HXCategory> list) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(list, "children");
        this.f2762id = i;
        this.title = str;
        this.children = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXCategoryResponse copy$default(HXCategoryResponse hXCategoryResponse, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hXCategoryResponse.f2762id;
        }
        if ((i2 & 2) != 0) {
            str = hXCategoryResponse.title;
        }
        if ((i2 & 4) != 0) {
            list = hXCategoryResponse.children;
        }
        return hXCategoryResponse.copy(i, str, list);
    }

    public final int component1() {
        return this.f2762id;
    }

    public final String component2() {
        return this.title;
    }

    public final List<HXCategory> component3() {
        return this.children;
    }

    public final HXCategoryResponse copy(int i, String str, List<HXCategory> list) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(list, "children");
        return new HXCategoryResponse(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXCategoryResponse)) {
            return false;
        }
        HXCategoryResponse hXCategoryResponse = (HXCategoryResponse) obj;
        return this.f2762id == hXCategoryResponse.f2762id && C5964j.m2157a(this.title, hXCategoryResponse.title) && C5964j.m2157a(this.children, hXCategoryResponse.children);
    }

    public final List<HXCategory> getChildren() {
        return this.children;
    }

    public final int getId() {
        return this.f2762id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.children.hashCode() + outline.m3647S(this.title, Integer.hashCode(this.f2762id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXCategoryResponse(id=");
        T.append(this.f2762id);
        T.append(", title=");
        T.append(this.title);
        T.append(", children=");
        return outline.m3651O(T, this.children, ')');
    }
}
