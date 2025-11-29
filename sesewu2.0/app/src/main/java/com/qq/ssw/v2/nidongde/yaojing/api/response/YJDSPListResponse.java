package com.qq.ssw.v2.nidongde.yaojing.api.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YJDSPListResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yaojing.api.response.YJDSPListResponse */
/* loaded from: classes.dex */
public final class YJDSPListResponse {
    private final List<YJDSP> list;
    private final String next;

    public YJDSPListResponse(List<YJDSP> list, String str) {
        C5964j.m2153e(list, "list");
        C5964j.m2153e(str, "next");
        this.list = list;
        this.next = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJDSPListResponse copy$default(YJDSPListResponse yJDSPListResponse, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yJDSPListResponse.list;
        }
        if ((i & 2) != 0) {
            str = yJDSPListResponse.next;
        }
        return yJDSPListResponse.copy(list, str);
    }

    public final List<YJDSP> component1() {
        return this.list;
    }

    public final String component2() {
        return this.next;
    }

    public final YJDSPListResponse copy(List<YJDSP> list, String str) {
        C5964j.m2153e(list, "list");
        C5964j.m2153e(str, "next");
        return new YJDSPListResponse(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJDSPListResponse)) {
            return false;
        }
        YJDSPListResponse yJDSPListResponse = (YJDSPListResponse) obj;
        return C5964j.m2157a(this.list, yJDSPListResponse.list) && C5964j.m2157a(this.next, yJDSPListResponse.next);
    }

    public final List<YJDSP> getList() {
        return this.list;
    }

    public final String getNext() {
        return this.next;
    }

    public int hashCode() {
        return this.next.hashCode() + (this.list.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YJDSPListResponse(list=");
        T.append(this.list);
        T.append(", next=");
        return outline.m3654L(T, this.next, ')');
    }
}
