package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJCommonVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCommonVideosResponse */
/* loaded from: classes.dex */
public final class LSJCommonVideosResponse {
    private final String domain;
    private final List<LSJVideo> list;

    public LSJCommonVideosResponse(String str, List<LSJVideo> list) {
        C5964j.m2153e(str, "domain");
        C5964j.m2153e(list, "list");
        this.domain = str;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJCommonVideosResponse copy$default(LSJCommonVideosResponse lSJCommonVideosResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJCommonVideosResponse.domain;
        }
        if ((i & 2) != 0) {
            list = lSJCommonVideosResponse.list;
        }
        return lSJCommonVideosResponse.copy(str, list);
    }

    public final String component1() {
        return this.domain;
    }

    public final List<LSJVideo> component2() {
        return this.list;
    }

    public final LSJCommonVideosResponse copy(String str, List<LSJVideo> list) {
        C5964j.m2153e(str, "domain");
        C5964j.m2153e(list, "list");
        return new LSJCommonVideosResponse(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJCommonVideosResponse)) {
            return false;
        }
        LSJCommonVideosResponse lSJCommonVideosResponse = (LSJCommonVideosResponse) obj;
        return C5964j.m2157a(this.domain, lSJCommonVideosResponse.domain) && C5964j.m2157a(this.list, lSJCommonVideosResponse.list);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<LSJVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode() + (this.domain.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJCommonVideosResponse(domain=");
        T.append(this.domain);
        T.append(", list=");
        return outline.m3651O(T, this.list, ')');
    }
}
