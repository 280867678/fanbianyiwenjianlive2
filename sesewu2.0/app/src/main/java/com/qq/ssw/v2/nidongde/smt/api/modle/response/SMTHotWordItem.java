package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTHotWordResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTHotWordItem */
/* loaded from: classes.dex */
public final class SMTHotWordItem {
    private final List<String> data;

    public SMTHotWordItem(List<String> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTHotWordItem copy$default(SMTHotWordItem sMTHotWordItem, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTHotWordItem.data;
        }
        return sMTHotWordItem.copy(list);
    }

    public final List<String> component1() {
        return this.data;
    }

    public final SMTHotWordItem copy(List<String> list) {
        C5964j.m2153e(list, "data");
        return new SMTHotWordItem(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTHotWordItem) && C5964j.m2157a(this.data, ((SMTHotWordItem) obj).data);
    }

    public final List<String> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("SMTHotWordItem(data="), this.data, ')');
    }
}
