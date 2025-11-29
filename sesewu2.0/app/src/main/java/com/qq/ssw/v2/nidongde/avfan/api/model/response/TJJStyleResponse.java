package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TJJStyleResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.TJJStyleResponse */
/* loaded from: classes.dex */
public final class TJJStyleResponse {
    private final List<TJJStyle> data;

    public TJJStyleResponse(List<TJJStyle> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TJJStyleResponse copy$default(TJJStyleResponse tJJStyleResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tJJStyleResponse.data;
        }
        return tJJStyleResponse.copy(list);
    }

    public final List<TJJStyle> component1() {
        return this.data;
    }

    public final TJJStyleResponse copy(List<TJJStyle> list) {
        C5964j.m2153e(list, "data");
        return new TJJStyleResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TJJStyleResponse) && C5964j.m2157a(this.data, ((TJJStyleResponse) obj).data);
    }

    public final List<TJJStyle> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("TJJStyleResponse(data="), this.data, ')');
    }
}
