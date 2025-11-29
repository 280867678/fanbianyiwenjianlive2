package com.qq.ssw.v2.nidongde.riye.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeTagVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeTagVideoResponse */
/* loaded from: classes.dex */
public final class RiYeTagVideoResponse {
    private final List<RiYeVideo> list;

    public RiYeTagVideoResponse(List<RiYeVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiYeTagVideoResponse copy$default(RiYeTagVideoResponse riYeTagVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = riYeTagVideoResponse.list;
        }
        return riYeTagVideoResponse.copy(list);
    }

    public final List<RiYeVideo> component1() {
        return this.list;
    }

    public final RiYeTagVideoResponse copy(List<RiYeVideo> list) {
        C5964j.m2153e(list, "list");
        return new RiYeTagVideoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiYeTagVideoResponse) && C5964j.m2157a(this.list, ((RiYeTagVideoResponse) obj).list);
    }

    public final List<RiYeVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("RiYeTagVideoResponse(list="), this.list, ')');
    }
}
