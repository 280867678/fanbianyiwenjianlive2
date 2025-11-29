package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouZhiBoPlatformResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoPlatformResponse */
/* loaded from: classes.dex */
public final class KuaiGouZhiBoPlatformResponse {
    private final List<KuaiGouZhiBoPlatform> data;

    public KuaiGouZhiBoPlatformResponse(List<KuaiGouZhiBoPlatform> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KuaiGouZhiBoPlatformResponse copy$default(KuaiGouZhiBoPlatformResponse kuaiGouZhiBoPlatformResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = kuaiGouZhiBoPlatformResponse.data;
        }
        return kuaiGouZhiBoPlatformResponse.copy(list);
    }

    public final List<KuaiGouZhiBoPlatform> component1() {
        return this.data;
    }

    public final KuaiGouZhiBoPlatformResponse copy(List<KuaiGouZhiBoPlatform> list) {
        C5964j.m2153e(list, "data");
        return new KuaiGouZhiBoPlatformResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KuaiGouZhiBoPlatformResponse) && C5964j.m2157a(this.data, ((KuaiGouZhiBoPlatformResponse) obj).data);
    }

    public final List<KuaiGouZhiBoPlatform> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("KuaiGouZhiBoPlatformResponse(data="), this.data, ')');
    }
}
