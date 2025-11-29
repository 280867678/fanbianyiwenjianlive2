package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: ZYDCategoryVideosRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDCategoryVideosRequest */
/* loaded from: classes.dex */
public final class ZYDCategoryVideosRequest {
    private final String category_id;
    private final String limit;
    private final String page;

    public ZYDCategoryVideosRequest(String str, String str2, String str3) {
        outline.m3612n0(str, "category_id", str2, "page", str3, "limit");
        this.category_id = str;
        this.page = str2;
        this.limit = str3;
    }

    public static /* synthetic */ ZYDCategoryVideosRequest copy$default(ZYDCategoryVideosRequest zYDCategoryVideosRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDCategoryVideosRequest.category_id;
        }
        if ((i & 2) != 0) {
            str2 = zYDCategoryVideosRequest.page;
        }
        if ((i & 4) != 0) {
            str3 = zYDCategoryVideosRequest.limit;
        }
        return zYDCategoryVideosRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.category_id;
    }

    public final String component2() {
        return this.page;
    }

    public final String component3() {
        return this.limit;
    }

    public final ZYDCategoryVideosRequest copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "category_id");
        C5964j.m2153e(str2, "page");
        C5964j.m2153e(str3, "limit");
        return new ZYDCategoryVideosRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDCategoryVideosRequest)) {
            return false;
        }
        ZYDCategoryVideosRequest zYDCategoryVideosRequest = (ZYDCategoryVideosRequest) obj;
        return C5964j.m2157a(this.category_id, zYDCategoryVideosRequest.category_id) && C5964j.m2157a(this.page, zYDCategoryVideosRequest.page) && C5964j.m2157a(this.limit, zYDCategoryVideosRequest.limit);
    }

    public final String getCategory_id() {
        return this.category_id;
    }

    public final String getLimit() {
        return this.limit;
    }

    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return this.limit.hashCode() + outline.m3647S(this.page, this.category_id.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ZYDCategoryVideosRequest(category_id=");
        T.append(this.category_id);
        T.append(", page=");
        T.append(this.page);
        T.append(", limit=");
        return outline.m3654L(T, this.limit, ')');
    }

    public /* synthetic */ ZYDCategoryVideosRequest(String str, String str2, String str3, int i, DefaultConstructorMarker fVar) {
        this(str, str2, (i & 4) != 0 ? "15" : str3);
    }
}
