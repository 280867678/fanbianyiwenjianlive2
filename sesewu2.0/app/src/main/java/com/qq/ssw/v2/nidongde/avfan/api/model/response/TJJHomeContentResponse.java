package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TJJHomeContentResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.TJJHomeContentResponse */
/* loaded from: classes.dex */
public final class TJJHomeContentResponse {
    private final List<TJJHomeContentModel> list;

    public TJJHomeContentResponse(List<TJJHomeContentModel> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TJJHomeContentResponse copy$default(TJJHomeContentResponse tJJHomeContentResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tJJHomeContentResponse.list;
        }
        return tJJHomeContentResponse.copy(list);
    }

    public final List<TJJHomeContentModel> component1() {
        return this.list;
    }

    public final TJJHomeContentResponse copy(List<TJJHomeContentModel> list) {
        C5964j.m2153e(list, "list");
        return new TJJHomeContentResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TJJHomeContentResponse) && C5964j.m2157a(this.list, ((TJJHomeContentResponse) obj).list);
    }

    public final List<TJJHomeContentModel> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("TJJHomeContentResponse(list="), this.list, ')');
    }
}
