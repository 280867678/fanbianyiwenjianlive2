package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJSearchVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJSearchVideosResponse */
/* loaded from: classes.dex */
public final class LSJSearchVideosResponse {
    private final List<LSJVideo> list;

    public LSJSearchVideosResponse(List<LSJVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJSearchVideosResponse copy$default(LSJSearchVideosResponse lSJSearchVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJSearchVideosResponse.list;
        }
        return lSJSearchVideosResponse.copy(list);
    }

    public final List<LSJVideo> component1() {
        return this.list;
    }

    public final LSJSearchVideosResponse copy(List<LSJVideo> list) {
        C5964j.m2153e(list, "list");
        return new LSJSearchVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJSearchVideosResponse) && C5964j.m2157a(this.list, ((LSJSearchVideosResponse) obj).list);
    }

    public final List<LSJVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LSJSearchVideosResponse(list="), this.list, ')');
    }
}
