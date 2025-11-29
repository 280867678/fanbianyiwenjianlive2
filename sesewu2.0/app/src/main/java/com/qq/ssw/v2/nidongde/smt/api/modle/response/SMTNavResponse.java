package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTNavResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTNavResponse */
/* loaded from: classes.dex */
public final class SMTNavResponse {
    private final List<KSTab> data;

    public SMTNavResponse(List<KSTab> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTNavResponse copy$default(SMTNavResponse sMTNavResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTNavResponse.data;
        }
        return sMTNavResponse.copy(list);
    }

    public final List<KSTab> component1() {
        return this.data;
    }

    public final SMTNavResponse copy(List<KSTab> list) {
        C5964j.m2153e(list, "data");
        return new SMTNavResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTNavResponse) && C5964j.m2157a(this.data, ((SMTNavResponse) obj).data);
    }

    public final List<KSTab> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("SMTNavResponse(data="), this.data, ')');
    }
}
