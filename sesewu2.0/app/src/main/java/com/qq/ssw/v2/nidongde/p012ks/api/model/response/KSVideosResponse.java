package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KSVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSVideosResponse */
/* loaded from: classes.dex */
public final class KSVideosResponse {
    private final List<KSVideo> list;
    private final int total;

    public KSVideosResponse(int i, List<KSVideo> list) {
        C5964j.m2153e(list, "list");
        this.total = i;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KSVideosResponse copy$default(KSVideosResponse kSVideosResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = kSVideosResponse.total;
        }
        if ((i2 & 2) != 0) {
            list = kSVideosResponse.list;
        }
        return kSVideosResponse.copy(i, list);
    }

    public final int component1() {
        return this.total;
    }

    public final List<KSVideo> component2() {
        return this.list;
    }

    public final KSVideosResponse copy(int i, List<KSVideo> list) {
        C5964j.m2153e(list, "list");
        return new KSVideosResponse(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSVideosResponse)) {
            return false;
        }
        KSVideosResponse kSVideosResponse = (KSVideosResponse) obj;
        return this.total == kSVideosResponse.total && C5964j.m2157a(this.list, kSVideosResponse.list);
    }

    public final List<KSVideo> getList() {
        return this.list;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return this.list.hashCode() + (Integer.hashCode(this.total) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KSVideosResponse(total=");
        T.append(this.total);
        T.append(", list=");
        return outline.m3651O(T, this.list, ')');
    }
}
