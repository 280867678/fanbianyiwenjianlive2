package com.qq.ssw.v2.nidongde.riye.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoResponse */
/* loaded from: classes.dex */
public final class RiYeVideoResponse {
    private final List<RiYeVideo> list;

    public RiYeVideoResponse(List<RiYeVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiYeVideoResponse copy$default(RiYeVideoResponse riYeVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = riYeVideoResponse.list;
        }
        return riYeVideoResponse.copy(list);
    }

    public final List<RiYeVideo> component1() {
        return this.list;
    }

    public final RiYeVideoResponse copy(List<RiYeVideo> list) {
        C5964j.m2153e(list, "list");
        return new RiYeVideoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiYeVideoResponse) && C5964j.m2157a(this.list, ((RiYeVideoResponse) obj).list);
    }

    public final List<RiYeVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("RiYeVideoResponse(list="), this.list, ')');
    }
}
