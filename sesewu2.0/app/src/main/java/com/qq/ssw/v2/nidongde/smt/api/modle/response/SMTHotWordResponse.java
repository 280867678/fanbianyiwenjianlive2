package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTHotWordResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTHotWordResponse */
/* loaded from: classes.dex */
public final class SMTHotWordResponse {
    private final List<SMTHotWordItem> list;

    public SMTHotWordResponse(List<SMTHotWordItem> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTHotWordResponse copy$default(SMTHotWordResponse sMTHotWordResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTHotWordResponse.list;
        }
        return sMTHotWordResponse.copy(list);
    }

    public final List<SMTHotWordItem> component1() {
        return this.list;
    }

    public final SMTHotWordResponse copy(List<SMTHotWordItem> list) {
        C5964j.m2153e(list, "list");
        return new SMTHotWordResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTHotWordResponse) && C5964j.m2157a(this.list, ((SMTHotWordResponse) obj).list);
    }

    public final List<SMTHotWordItem> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("SMTHotWordResponse(list="), this.list, ')');
    }
}
