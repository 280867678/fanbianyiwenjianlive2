package com.qq.ssw.v2.nidongde.papa51.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaDSPResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaDSPResponse */
/* loaded from: classes.dex */
public final class PaPaDSPResponse {
    private final List<PaPaVideoDetail> rows;

    public PaPaDSPResponse(List<PaPaVideoDetail> list) {
        C5964j.m2153e(list, "rows");
        this.rows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaPaDSPResponse copy$default(PaPaDSPResponse paPaDSPResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paPaDSPResponse.rows;
        }
        return paPaDSPResponse.copy(list);
    }

    public final List<PaPaVideoDetail> component1() {
        return this.rows;
    }

    public final PaPaDSPResponse copy(List<PaPaVideoDetail> list) {
        C5964j.m2153e(list, "rows");
        return new PaPaDSPResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaPaDSPResponse) && C5964j.m2157a(this.rows, ((PaPaDSPResponse) obj).rows);
    }

    public final List<PaPaVideoDetail> getRows() {
        return this.rows;
    }

    public int hashCode() {
        return this.rows.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("PaPaDSPResponse(rows="), this.rows, ')');
    }
}
