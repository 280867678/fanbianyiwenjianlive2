package com.qq.ssw.v2.nidongde.hongxing.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: HXCategoryListRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXCategoryListRequest */
/* loaded from: classes.dex */
public final class HXCategoryListRequest {
    private final String cate_id;
    private final String page;
    private final String page_size;

    public HXCategoryListRequest(String str, String str2, String str3) {
        outline.m3612n0(str, "cate_id", str2, "page", str3, "page_size");
        this.cate_id = str;
        this.page = str2;
        this.page_size = str3;
    }

    public static /* synthetic */ HXCategoryListRequest copy$default(HXCategoryListRequest hXCategoryListRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hXCategoryListRequest.cate_id;
        }
        if ((i & 2) != 0) {
            str2 = hXCategoryListRequest.page;
        }
        if ((i & 4) != 0) {
            str3 = hXCategoryListRequest.page_size;
        }
        return hXCategoryListRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.cate_id;
    }

    public final String component2() {
        return this.page;
    }

    public final String component3() {
        return this.page_size;
    }

    public final HXCategoryListRequest copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "cate_id");
        C5964j.m2153e(str2, "page");
        C5964j.m2153e(str3, "page_size");
        return new HXCategoryListRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXCategoryListRequest)) {
            return false;
        }
        HXCategoryListRequest hXCategoryListRequest = (HXCategoryListRequest) obj;
        return C5964j.m2157a(this.cate_id, hXCategoryListRequest.cate_id) && C5964j.m2157a(this.page, hXCategoryListRequest.page) && C5964j.m2157a(this.page_size, hXCategoryListRequest.page_size);
    }

    public final String getCate_id() {
        return this.cate_id;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getPage_size() {
        return this.page_size;
    }

    public int hashCode() {
        return this.page_size.hashCode() + outline.m3647S(this.page, this.cate_id.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXCategoryListRequest(cate_id=");
        T.append(this.cate_id);
        T.append(", page=");
        T.append(this.page);
        T.append(", page_size=");
        return outline.m3654L(T, this.page_size, ')');
    }

    public /* synthetic */ HXCategoryListRequest(String str, String str2, String str3, int i, DefaultConstructorMarker fVar) {
        this(str, str2, (i & 4) != 0 ? "10" : str3);
    }
}
