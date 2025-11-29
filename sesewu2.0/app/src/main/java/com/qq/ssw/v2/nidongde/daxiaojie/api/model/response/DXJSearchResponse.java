package com.qq.ssw.v2.nidongde.daxiaojie.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DXJSearchResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJSearchResponse */
/* loaded from: classes.dex */
public final class DXJSearchResponse {
    private final List<DXJSearchResult> data;

    public DXJSearchResponse(List<DXJSearchResult> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DXJSearchResponse copy$default(DXJSearchResponse dXJSearchResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dXJSearchResponse.data;
        }
        return dXJSearchResponse.copy(list);
    }

    public final List<DXJSearchResult> component1() {
        return this.data;
    }

    public final DXJSearchResponse copy(List<DXJSearchResult> list) {
        C5964j.m2153e(list, "data");
        return new DXJSearchResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DXJSearchResponse) && C5964j.m2157a(this.data, ((DXJSearchResponse) obj).data);
    }

    public final List<DXJSearchResult> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("DXJSearchResponse(data="), this.data, ')');
    }
}
