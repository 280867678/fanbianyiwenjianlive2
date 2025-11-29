package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: ZYDVideosRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDVideosRequest */
/* loaded from: classes.dex */
public final class ZYDVideosRequest extends ZYDBaseRequest {
    private final String limit;
    private final String page;

    public /* synthetic */ ZYDVideosRequest(String str, String str2, int i, DefaultConstructorMarker fVar) {
        this(str, (i & 2) != 0 ? "10" : str2);
    }

    public static /* synthetic */ ZYDVideosRequest copy$default(ZYDVideosRequest zYDVideosRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDVideosRequest.page;
        }
        if ((i & 2) != 0) {
            str2 = zYDVideosRequest.limit;
        }
        return zYDVideosRequest.copy(str, str2);
    }

    public final String component1() {
        return this.page;
    }

    public final String component2() {
        return this.limit;
    }

    public final ZYDVideosRequest copy(String str, String str2) {
        C5964j.m2153e(str, "page");
        C5964j.m2153e(str2, "limit");
        return new ZYDVideosRequest(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDVideosRequest)) {
            return false;
        }
        ZYDVideosRequest zYDVideosRequest = (ZYDVideosRequest) obj;
        return C5964j.m2157a(this.page, zYDVideosRequest.page) && C5964j.m2157a(this.limit, zYDVideosRequest.limit);
    }

    public final String getLimit() {
        return this.limit;
    }

    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return this.limit.hashCode() + (this.page.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ZYDVideosRequest(page=");
        T.append(this.page);
        T.append(", limit=");
        return outline.m3654L(T, this.limit, ')');
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDVideosRequest(String str, String str2) {
        super(null, 1, null);
        C5964j.m2153e(str, "page");
        C5964j.m2153e(str2, "limit");
        this.page = str;
        this.limit = str2;
    }
}
