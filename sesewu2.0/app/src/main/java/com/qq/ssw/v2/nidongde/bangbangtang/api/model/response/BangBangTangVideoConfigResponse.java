package com.qq.ssw.v2.nidongde.bangbangtang.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: BangBangTangVideoConfigResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangVideoConfigResponse */
/* loaded from: classes.dex */
public final class BangBangTangVideoConfigResponse {
    private final List<BangBangTangCategory> categories;
    private final List<BangBangTangCategory> tags;

    public BangBangTangVideoConfigResponse(List<BangBangTangCategory> list, List<BangBangTangCategory> list2) {
        C5964j.m2153e(list, "categories");
        C5964j.m2153e(list2, "tags");
        this.categories = list;
        this.tags = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BangBangTangVideoConfigResponse copy$default(BangBangTangVideoConfigResponse bangBangTangVideoConfigResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = bangBangTangVideoConfigResponse.categories;
        }
        if ((i & 2) != 0) {
            list2 = bangBangTangVideoConfigResponse.tags;
        }
        return bangBangTangVideoConfigResponse.copy(list, list2);
    }

    public final List<BangBangTangCategory> component1() {
        return this.categories;
    }

    public final List<BangBangTangCategory> component2() {
        return this.tags;
    }

    public final BangBangTangVideoConfigResponse copy(List<BangBangTangCategory> list, List<BangBangTangCategory> list2) {
        C5964j.m2153e(list, "categories");
        C5964j.m2153e(list2, "tags");
        return new BangBangTangVideoConfigResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BangBangTangVideoConfigResponse)) {
            return false;
        }
        BangBangTangVideoConfigResponse bangBangTangVideoConfigResponse = (BangBangTangVideoConfigResponse) obj;
        return C5964j.m2157a(this.categories, bangBangTangVideoConfigResponse.categories) && C5964j.m2157a(this.tags, bangBangTangVideoConfigResponse.tags);
    }

    public final List<BangBangTangCategory> getCategories() {
        return this.categories;
    }

    public final List<BangBangTangCategory> getTags() {
        return this.tags;
    }

    public int hashCode() {
        return this.tags.hashCode() + (this.categories.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("BangBangTangVideoConfigResponse(categories=");
        T.append(this.categories);
        T.append(", tags=");
        return outline.m3651O(T, this.tags, ')');
    }
}
