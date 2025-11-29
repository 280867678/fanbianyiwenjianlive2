package com.qq.ssw.v2.nidongde.lutube.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTCategoriesResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTCategoriesResponse */
/* loaded from: classes.dex */
public final class LTCategoriesResponse {
    private final List<LTCategoryModel> categories;

    public LTCategoriesResponse(List<LTCategoryModel> list) {
        C5964j.m2153e(list, "categories");
        this.categories = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTCategoriesResponse copy$default(LTCategoriesResponse lTCategoriesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTCategoriesResponse.categories;
        }
        return lTCategoriesResponse.copy(list);
    }

    public final List<LTCategoryModel> component1() {
        return this.categories;
    }

    public final LTCategoriesResponse copy(List<LTCategoryModel> list) {
        C5964j.m2153e(list, "categories");
        return new LTCategoriesResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTCategoriesResponse) && C5964j.m2157a(this.categories, ((LTCategoriesResponse) obj).categories);
    }

    public final List<LTCategoryModel> getCategories() {
        return this.categories;
    }

    public int hashCode() {
        return this.categories.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LTCategoriesResponse(categories="), this.categories, ')');
    }
}
