package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJHotWordsResponse */
/* loaded from: classes.dex */
public final class LSJHotWordsResponse {
    private final List<LSJHotWord> list;

    public LSJHotWordsResponse(List<LSJHotWord> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJHotWordsResponse copy$default(LSJHotWordsResponse lSJHotWordsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lSJHotWordsResponse.list;
        }
        return lSJHotWordsResponse.copy(list);
    }

    public final List<LSJHotWord> component1() {
        return this.list;
    }

    public final LSJHotWordsResponse copy(List<LSJHotWord> list) {
        C5964j.m2153e(list, "list");
        return new LSJHotWordsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LSJHotWordsResponse) && C5964j.m2157a(this.list, ((LSJHotWordsResponse) obj).list);
    }

    public final List<LSJHotWord> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("LSJHotWordsResponse(list="), this.list, ')');
    }
}
