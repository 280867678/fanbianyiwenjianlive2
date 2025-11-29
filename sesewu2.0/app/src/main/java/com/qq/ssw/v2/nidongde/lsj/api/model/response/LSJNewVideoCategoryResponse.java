package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJNewVideoCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJNewVideoCategoryResponse */
/* loaded from: classes.dex */
public final class LSJNewVideoCategoryResponse {
    private final List<LSJNewVideoCategory> data;

    public LSJNewVideoCategoryResponse(List<LSJNewVideoCategory> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJNewVideoCategoryResponse copy$default(LSJNewVideoCategoryResponse lSJNewVideoCategoryResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJNewVideoCategoryResponse.data;
        }
        return lSJNewVideoCategoryResponse.copy(list);
    }

    public final List<LSJNewVideoCategory> component1() {
        return this.data;
    }

    public final LSJNewVideoCategoryResponse copy(List<LSJNewVideoCategory> list) {
        C5964j.m2153e(list, "data");
        return new LSJNewVideoCategoryResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJNewVideoCategoryResponse) && C5964j.m2157a(this.data, ((LSJNewVideoCategoryResponse) obj).data);
    }

    public final List<LSJNewVideoCategory> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LSJNewVideoCategoryResponse(data="), this.data, ')');
    }
}
