package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJHotSearchVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotSearchVideosResponse */
/* loaded from: classes.dex */
public final class LSJHotSearchVideosResponse {
    private final List<LSJVideo> data;

    public LSJHotSearchVideosResponse(List<LSJVideo> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJHotSearchVideosResponse copy$default(LSJHotSearchVideosResponse lSJHotSearchVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJHotSearchVideosResponse.data;
        }
        return lSJHotSearchVideosResponse.copy(list);
    }

    public final List<LSJVideo> component1() {
        return this.data;
    }

    public final LSJHotSearchVideosResponse copy(List<LSJVideo> list) {
        C5964j.m2153e(list, "data");
        return new LSJHotSearchVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJHotSearchVideosResponse) && C5964j.m2157a(this.data, ((LSJHotSearchVideosResponse) obj).data);
    }

    public final List<LSJVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LSJHotSearchVideosResponse(data="), this.data, ')');
    }
}
