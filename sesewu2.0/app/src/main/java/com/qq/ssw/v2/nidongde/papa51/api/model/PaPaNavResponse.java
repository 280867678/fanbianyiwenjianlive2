package com.qq.ssw.v2.nidongde.papa51.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaNavResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNavResponse */
/* loaded from: classes.dex */
public final class PaPaNavResponse {
    private final List<PaPaNav> rows;

    public PaPaNavResponse(List<PaPaNav> list) {
        C5964j.m2153e(list, "rows");
        this.rows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaPaNavResponse copy$default(PaPaNavResponse paPaNavResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paPaNavResponse.rows;
        }
        return paPaNavResponse.copy(list);
    }

    public final List<PaPaNav> component1() {
        return this.rows;
    }

    public final PaPaNavResponse copy(List<PaPaNav> list) {
        C5964j.m2153e(list, "rows");
        return new PaPaNavResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaPaNavResponse) && C5964j.m2157a(this.rows, ((PaPaNavResponse) obj).rows);
    }

    public final List<PaPaNav> getRows() {
        return this.rows;
    }

    public int hashCode() {
        return this.rows.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("PaPaNavResponse(rows="), this.rows, ')');
    }
}
