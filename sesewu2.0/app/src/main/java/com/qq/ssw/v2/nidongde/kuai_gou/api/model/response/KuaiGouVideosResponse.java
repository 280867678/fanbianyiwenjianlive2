package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouVideosResponse */
/* loaded from: classes.dex */
public final class KuaiGouVideosResponse {
    private final List<KuaiGouVideo> data;

    public KuaiGouVideosResponse(List<KuaiGouVideo> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KuaiGouVideosResponse copy$default(KuaiGouVideosResponse kuaiGouVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = kuaiGouVideosResponse.data;
        }
        return kuaiGouVideosResponse.copy(list);
    }

    public final List<KuaiGouVideo> component1() {
        return this.data;
    }

    public final KuaiGouVideosResponse copy(List<KuaiGouVideo> list) {
        C5964j.m2153e(list, "data");
        return new KuaiGouVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KuaiGouVideosResponse) && C5964j.m2157a(this.data, ((KuaiGouVideosResponse) obj).data);
    }

    public final List<KuaiGouVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("KuaiGouVideosResponse(data="), this.data, ')');
    }
}
