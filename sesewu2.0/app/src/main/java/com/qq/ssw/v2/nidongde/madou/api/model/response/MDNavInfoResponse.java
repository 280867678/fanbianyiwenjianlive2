package com.qq.ssw.v2.nidongde.madou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MDNavInfoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDNavInfoResponse */
/* loaded from: classes.dex */
public final class MDNavInfoResponse {
    private final List<MDNavInfo> nav;

    public MDNavInfoResponse(List<MDNavInfo> list) {
        C5964j.m2153e(list, "nav");
        this.nav = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDNavInfoResponse copy$default(MDNavInfoResponse mDNavInfoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mDNavInfoResponse.nav;
        }
        return mDNavInfoResponse.copy(list);
    }

    public final List<MDNavInfo> component1() {
        return this.nav;
    }

    public final MDNavInfoResponse copy(List<MDNavInfo> list) {
        C5964j.m2153e(list, "nav");
        return new MDNavInfoResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDNavInfoResponse) && C5964j.m2157a(this.nav, ((MDNavInfoResponse) obj).nav);
    }

    public final List<MDNavInfo> getNav() {
        return this.nav;
    }

    public int hashCode() {
        return this.nav.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("MDNavInfoResponse(nav="), this.nav, ')');
    }
}
