package com.qq.ssw.v2.nidongde.p014mt.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MTV2VideoListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.api.model.response.MTV2VideoListResponse */
/* loaded from: classes.dex */
public final class MTV2VideoListResponse {
    private final List<MTV2Video> list;

    public MTV2VideoListResponse(List<MTV2Video> list) {
        C5964j.m2153e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MTV2VideoListResponse copy$default(MTV2VideoListResponse mTV2VideoListResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mTV2VideoListResponse.list;
        }
        return mTV2VideoListResponse.copy(list);
    }

    public final List<MTV2Video> component1() {
        return this.list;
    }

    public final MTV2VideoListResponse copy(List<MTV2Video> list) {
        C5964j.m2153e(list, "list");
        return new MTV2VideoListResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MTV2VideoListResponse) && C5964j.m2157a(this.list, ((MTV2VideoListResponse) obj).list);
    }

    public final List<MTV2Video> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("MTV2VideoListResponse(list="), this.list, ')');
    }
}
