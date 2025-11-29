package com.qq.ssw.v2.nidongde.ningmeng.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NMRelevantVideoRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRelevantVideoRequest */
/* loaded from: classes.dex */
public final class NMRelevantVideoRequest {

    /* renamed from: id */
    private final String f2898id;
    private final int page;
    private final int pageSize;

    public NMRelevantVideoRequest(String str, int i, int i2) {
        C5964j.m2153e(str, "id");
        this.f2898id = str;
        this.page = i;
        this.pageSize = i2;
    }

    public static /* synthetic */ NMRelevantVideoRequest copy$default(NMRelevantVideoRequest nMRelevantVideoRequest, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = nMRelevantVideoRequest.f2898id;
        }
        if ((i3 & 2) != 0) {
            i = nMRelevantVideoRequest.page;
        }
        if ((i3 & 4) != 0) {
            i2 = nMRelevantVideoRequest.pageSize;
        }
        return nMRelevantVideoRequest.copy(str, i, i2);
    }

    public final String component1() {
        return this.f2898id;
    }

    public final int component2() {
        return this.page;
    }

    public final int component3() {
        return this.pageSize;
    }

    public final NMRelevantVideoRequest copy(String str, int i, int i2) {
        C5964j.m2153e(str, "id");
        return new NMRelevantVideoRequest(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMRelevantVideoRequest)) {
            return false;
        }
        NMRelevantVideoRequest nMRelevantVideoRequest = (NMRelevantVideoRequest) obj;
        return C5964j.m2157a(this.f2898id, nMRelevantVideoRequest.f2898id) && this.page == nMRelevantVideoRequest.page && this.pageSize == nMRelevantVideoRequest.pageSize;
    }

    public final String getId() {
        return this.f2898id;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        return Integer.hashCode(this.pageSize) + outline.m3637b(this.page, this.f2898id.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NMRelevantVideoRequest(id=");
        T.append(this.f2898id);
        T.append(", page=");
        T.append(this.page);
        T.append(", pageSize=");
        return outline.m3658H(T, this.pageSize, ')');
    }
}
