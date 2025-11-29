package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJFangYingTingResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJFangYingTingResponse */
/* loaded from: classes.dex */
public final class LSJFangYingTingResponse {
    private final List<LSJCollection> data;

    public LSJFangYingTingResponse(List<LSJCollection> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJFangYingTingResponse copy$default(LSJFangYingTingResponse lSJFangYingTingResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJFangYingTingResponse.data;
        }
        return lSJFangYingTingResponse.copy(list);
    }

    public final List<LSJCollection> component1() {
        return this.data;
    }

    public final LSJFangYingTingResponse copy(List<LSJCollection> list) {
        C5964j.m2153e(list, "data");
        return new LSJFangYingTingResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJFangYingTingResponse) && C5964j.m2157a(this.data, ((LSJFangYingTingResponse) obj).data);
    }

    public final List<LSJCollection> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LSJFangYingTingResponse(data="), this.data, ')');
    }
}
