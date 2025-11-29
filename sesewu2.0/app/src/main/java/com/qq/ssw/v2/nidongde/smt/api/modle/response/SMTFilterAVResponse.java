package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTFilterAVResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTFilterAVResponse */
/* loaded from: classes.dex */
public final class SMTFilterAVResponse {
    private final List<SMTLabelCategory> category;
    private final List<SMTVideo> list;

    public SMTFilterAVResponse(List<SMTLabelCategory> list, List<SMTVideo> list2) {
        C5964j.m2153e(list, "category");
        C5964j.m2153e(list2, "list");
        this.category = list;
        this.list = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTFilterAVResponse copy$default(SMTFilterAVResponse sMTFilterAVResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTFilterAVResponse.category;
        }
        if ((i & 2) != 0) {
            list2 = sMTFilterAVResponse.list;
        }
        return sMTFilterAVResponse.copy(list, list2);
    }

    public final List<SMTLabelCategory> component1() {
        return this.category;
    }

    public final List<SMTVideo> component2() {
        return this.list;
    }

    public final SMTFilterAVResponse copy(List<SMTLabelCategory> list, List<SMTVideo> list2) {
        C5964j.m2153e(list, "category");
        C5964j.m2153e(list2, "list");
        return new SMTFilterAVResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTFilterAVResponse)) {
            return false;
        }
        SMTFilterAVResponse sMTFilterAVResponse = (SMTFilterAVResponse) obj;
        return C5964j.m2157a(this.category, sMTFilterAVResponse.category) && C5964j.m2157a(this.list, sMTFilterAVResponse.list);
    }

    public final List<SMTLabelCategory> getCategory() {
        return this.category;
    }

    public final List<SMTVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode() + (this.category.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTFilterAVResponse(category=");
        T.append(this.category);
        T.append(", list=");
        return outline.m3651O(T, this.list, ')');
    }
}
