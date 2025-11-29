package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouSearchResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouSearchResponse */
/* loaded from: classes.dex */
public final class KuaiGouSearchResponse {
    private final int code;
    private final List<KuaiGouSearchItem> data;

    public KuaiGouSearchResponse(int i, List<KuaiGouSearchItem> list) {
        C5964j.m2153e(list, "data");
        this.code = i;
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KuaiGouSearchResponse copy$default(KuaiGouSearchResponse kuaiGouSearchResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = kuaiGouSearchResponse.code;
        }
        if ((i2 & 2) != 0) {
            list = kuaiGouSearchResponse.data;
        }
        return kuaiGouSearchResponse.copy(i, list);
    }

    public final int component1() {
        return this.code;
    }

    public final List<KuaiGouSearchItem> component2() {
        return this.data;
    }

    public final KuaiGouSearchResponse copy(int i, List<KuaiGouSearchItem> list) {
        C5964j.m2153e(list, "data");
        return new KuaiGouSearchResponse(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuaiGouSearchResponse)) {
            return false;
        }
        KuaiGouSearchResponse kuaiGouSearchResponse = (KuaiGouSearchResponse) obj;
        return this.code == kuaiGouSearchResponse.code && C5964j.m2157a(this.data, kuaiGouSearchResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final List<KuaiGouSearchItem> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode() + (Integer.hashCode(this.code) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KuaiGouSearchResponse(code=");
        T.append(this.code);
        T.append(", data=");
        return outline.m3651O(T, this.data, ')');
    }
}
