package com.qq.ssw.v2.nidongde.madou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MDVideoWithCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoWithCategoryResponse */
/* loaded from: classes.dex */
public final class MDVideoWithCategoryResponse {
    private final List<MDVideoWithCategory> start;

    public MDVideoWithCategoryResponse(List<MDVideoWithCategory> list) {
        C5964j.m2153e(list, "start");
        this.start = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDVideoWithCategoryResponse copy$default(MDVideoWithCategoryResponse mDVideoWithCategoryResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mDVideoWithCategoryResponse.start;
        }
        return mDVideoWithCategoryResponse.copy(list);
    }

    public final List<MDVideoWithCategory> component1() {
        return this.start;
    }

    public final MDVideoWithCategoryResponse copy(List<MDVideoWithCategory> list) {
        C5964j.m2153e(list, "start");
        return new MDVideoWithCategoryResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDVideoWithCategoryResponse) && C5964j.m2157a(this.start, ((MDVideoWithCategoryResponse) obj).start);
    }

    public final List<MDVideoWithCategory> getStart() {
        return this.start;
    }

    public int hashCode() {
        return this.start.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("MDVideoWithCategoryResponse(start="), this.start, ')');
    }
}
