package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouDSPResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouDSPResponse */
/* loaded from: classes.dex */
public final class KuaiGouDSPResponse {
    private final List<KuaiGouDSP> data;

    public KuaiGouDSPResponse(List<KuaiGouDSP> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KuaiGouDSPResponse copy$default(KuaiGouDSPResponse kuaiGouDSPResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = kuaiGouDSPResponse.data;
        }
        return kuaiGouDSPResponse.copy(list);
    }

    public final List<KuaiGouDSP> component1() {
        return this.data;
    }

    public final KuaiGouDSPResponse copy(List<KuaiGouDSP> list) {
        C5964j.m2153e(list, "data");
        return new KuaiGouDSPResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KuaiGouDSPResponse) && C5964j.m2157a(this.data, ((KuaiGouDSPResponse) obj).data);
    }

    public final List<KuaiGouDSP> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("KuaiGouDSPResponse(data="), this.data, ')');
    }
}
