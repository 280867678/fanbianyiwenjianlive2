package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJCategoriesResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategoriesResponse */
/* loaded from: classes.dex */
public final class LSJCategoriesResponse {
    private final List<LSJCategory> list;

    public LSJCategoriesResponse(List<LSJCategory> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJCategoriesResponse copy$default(LSJCategoriesResponse lSJCategoriesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJCategoriesResponse.list;
        }
        return lSJCategoriesResponse.copy(list);
    }

    public final List<LSJCategory> component1() {
        return this.list;
    }

    public final LSJCategoriesResponse copy(List<LSJCategory> list) {
        C5964j.m2153e(list, "list");
        return new LSJCategoriesResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJCategoriesResponse) && C5964j.m2157a(this.list, ((LSJCategoriesResponse) obj).list);
    }

    public final List<LSJCategory> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LSJCategoriesResponse(list="), this.list, ')');
    }
}
