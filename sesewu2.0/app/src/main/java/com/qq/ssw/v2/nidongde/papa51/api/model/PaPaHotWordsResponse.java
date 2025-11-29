package com.qq.ssw.v2.nidongde.papa51.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaHotWordsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaHotWordsResponse */
/* loaded from: classes.dex */
public final class PaPaHotWordsResponse {
    private final List<PaPaHotWord> rows;

    public PaPaHotWordsResponse(List<PaPaHotWord> list) {
        C5964j.m2153e(list, "rows");
        this.rows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaPaHotWordsResponse copy$default(PaPaHotWordsResponse paPaHotWordsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paPaHotWordsResponse.rows;
        }
        return paPaHotWordsResponse.copy(list);
    }

    public final List<PaPaHotWord> component1() {
        return this.rows;
    }

    public final PaPaHotWordsResponse copy(List<PaPaHotWord> list) {
        C5964j.m2153e(list, "rows");
        return new PaPaHotWordsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaPaHotWordsResponse) && C5964j.m2157a(this.rows, ((PaPaHotWordsResponse) obj).rows);
    }

    public final List<PaPaHotWord> getRows() {
        return this.rows;
    }

    public int hashCode() {
        return this.rows.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("PaPaHotWordsResponse(rows="), this.rows, ')');
    }
}
