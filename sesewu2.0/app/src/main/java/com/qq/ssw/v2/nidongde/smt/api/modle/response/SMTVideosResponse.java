package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideosResponse */
/* loaded from: classes.dex */
public final class SMTVideosResponse {
    private final List<SMTVideo> list;

    public SMTVideosResponse(List<SMTVideo> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTVideosResponse copy$default(SMTVideosResponse sMTVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTVideosResponse.list;
        }
        return sMTVideosResponse.copy(list);
    }

    public final List<SMTVideo> component1() {
        return this.list;
    }

    public final SMTVideosResponse copy(List<SMTVideo> list) {
        C5964j.m2153e(list, "list");
        return new SMTVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTVideosResponse) && C5964j.m2157a(this.list, ((SMTVideosResponse) obj).list);
    }

    public final List<SMTVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("SMTVideosResponse(list="), this.list, ')');
    }
}
