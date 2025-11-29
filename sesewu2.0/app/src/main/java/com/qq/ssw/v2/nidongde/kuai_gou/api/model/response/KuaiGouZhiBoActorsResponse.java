package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouZhiBoActorsResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoActorsResponse */
/* loaded from: classes.dex */
public final class KuaiGouZhiBoActorsResponse {
    private final List<KuaiGouZhiBoActor> data;

    public KuaiGouZhiBoActorsResponse(List<KuaiGouZhiBoActor> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KuaiGouZhiBoActorsResponse copy$default(KuaiGouZhiBoActorsResponse kuaiGouZhiBoActorsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = kuaiGouZhiBoActorsResponse.data;
        }
        return kuaiGouZhiBoActorsResponse.copy(list);
    }

    public final List<KuaiGouZhiBoActor> component1() {
        return this.data;
    }

    public final KuaiGouZhiBoActorsResponse copy(List<KuaiGouZhiBoActor> list) {
        C5964j.m2153e(list, "data");
        return new KuaiGouZhiBoActorsResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KuaiGouZhiBoActorsResponse) && C5964j.m2157a(this.data, ((KuaiGouZhiBoActorsResponse) obj).data);
    }

    public final List<KuaiGouZhiBoActor> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("KuaiGouZhiBoActorsResponse(data="), this.data, ')');
    }
}
