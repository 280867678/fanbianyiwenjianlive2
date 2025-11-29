package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJActorsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJActorsResponse */
/* loaded from: classes.dex */
public final class LSJActorsResponse {
    private final List<LSJActor> data;

    public LSJActorsResponse(List<LSJActor> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJActorsResponse copy$default(LSJActorsResponse lSJActorsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJActorsResponse.data;
        }
        return lSJActorsResponse.copy(list);
    }

    public final List<LSJActor> component1() {
        return this.data;
    }

    public final LSJActorsResponse copy(List<LSJActor> list) {
        C5964j.m2153e(list, "data");
        return new LSJActorsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJActorsResponse) && C5964j.m2157a(this.data, ((LSJActorsResponse) obj).data);
    }

    public final List<LSJActor> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LSJActorsResponse(data="), this.data, ')');
    }
}
