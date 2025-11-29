package com.qq.ssw.v2.nidongde.wowo.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WoWoSearchResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoSearchResponse */
/* loaded from: classes.dex */
public final class WoWoSearchResponse {
    private final List<WoWoVideo> data;

    public WoWoSearchResponse(List<WoWoVideo> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WoWoSearchResponse copy$default(WoWoSearchResponse woWoSearchResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = woWoSearchResponse.data;
        }
        return woWoSearchResponse.copy(list);
    }

    public final List<WoWoVideo> component1() {
        return this.data;
    }

    public final WoWoSearchResponse copy(List<WoWoVideo> list) {
        C5964j.m2153e(list, "data");
        return new WoWoSearchResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WoWoSearchResponse) && C5964j.m2157a(this.data, ((WoWoSearchResponse) obj).data);
    }

    public final List<WoWoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("WoWoSearchResponse(data="), this.data, ')');
    }
}
