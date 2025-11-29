package com.qq.ssw.v2.nidongde.p014mt.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MTV2ActorResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.api.model.response.MTV2ActorResponse */
/* loaded from: classes.dex */
public final class MTV2ActorResponse {
    private final List<MTV2Actor> list;

    public MTV2ActorResponse(List<MTV2Actor> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MTV2ActorResponse copy$default(MTV2ActorResponse mTV2ActorResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mTV2ActorResponse.list;
        }
        return mTV2ActorResponse.copy(list);
    }

    public final List<MTV2Actor> component1() {
        return this.list;
    }

    public final MTV2ActorResponse copy(List<MTV2Actor> list) {
        C5964j.m2153e(list, "list");
        return new MTV2ActorResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MTV2ActorResponse) && C5964j.m2157a(this.list, ((MTV2ActorResponse) obj).list);
    }

    public final List<MTV2Actor> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("MTV2ActorResponse(list="), this.list, ')');
    }
}
