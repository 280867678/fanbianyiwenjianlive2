package com.qq.ssw.v2.nidongde.papa51.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideosResponse */
/* loaded from: classes.dex */
public final class PaPaVideosResponse {
    private final List<PaPaVideo> rows;

    public PaPaVideosResponse(List<PaPaVideo> list) {
        C5964j.m2153e(list, "rows");
        this.rows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaPaVideosResponse copy$default(PaPaVideosResponse paPaVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paPaVideosResponse.rows;
        }
        return paPaVideosResponse.copy(list);
    }

    public final List<PaPaVideo> component1() {
        return this.rows;
    }

    public final PaPaVideosResponse copy(List<PaPaVideo> list) {
        C5964j.m2153e(list, "rows");
        return new PaPaVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaPaVideosResponse) && C5964j.m2157a(this.rows, ((PaPaVideosResponse) obj).rows);
    }

    public final List<PaPaVideo> getRows() {
        return this.rows;
    }

    public int hashCode() {
        return this.rows.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("PaPaVideosResponse(rows="), this.rows, ')');
    }
}
