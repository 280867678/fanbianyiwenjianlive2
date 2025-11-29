package com.qq.ssw.v2.nidongde.riye.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeZhuanTiResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeZhuanTiResponse */
/* loaded from: classes.dex */
public final class RiYeZhuanTiResponse {
    private final List<RiYeZhuanTi> list;

    public RiYeZhuanTiResponse(List<RiYeZhuanTi> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiYeZhuanTiResponse copy$default(RiYeZhuanTiResponse riYeZhuanTiResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = riYeZhuanTiResponse.list;
        }
        return riYeZhuanTiResponse.copy(list);
    }

    public final List<RiYeZhuanTi> component1() {
        return this.list;
    }

    public final RiYeZhuanTiResponse copy(List<RiYeZhuanTi> list) {
        C5964j.m2153e(list, "list");
        return new RiYeZhuanTiResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiYeZhuanTiResponse) && C5964j.m2157a(this.list, ((RiYeZhuanTiResponse) obj).list);
    }

    public final List<RiYeZhuanTi> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("RiYeZhuanTiResponse(list="), this.list, ')');
    }
}
