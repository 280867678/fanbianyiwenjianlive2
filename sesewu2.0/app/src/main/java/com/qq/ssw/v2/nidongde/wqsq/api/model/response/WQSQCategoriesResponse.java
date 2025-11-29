package com.qq.ssw.v2.nidongde.wqsq.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WQSQCategoriesResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCategoriesResponse */
/* loaded from: classes.dex */
public final class WQSQCategoriesResponse {
    private final List<WQSQCategory> data;

    public WQSQCategoriesResponse(List<WQSQCategory> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQCategoriesResponse copy$default(WQSQCategoriesResponse wQSQCategoriesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = wQSQCategoriesResponse.data;
        }
        return wQSQCategoriesResponse.copy(list);
    }

    public final List<WQSQCategory> component1() {
        return this.data;
    }

    public final WQSQCategoriesResponse copy(List<WQSQCategory> list) {
        C5964j.m2153e(list, "data");
        return new WQSQCategoriesResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WQSQCategoriesResponse) && C5964j.m2157a(this.data, ((WQSQCategoriesResponse) obj).data);
    }

    public final List<WQSQCategory> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("WQSQCategoriesResponse(data="), this.data, ')');
    }
}
