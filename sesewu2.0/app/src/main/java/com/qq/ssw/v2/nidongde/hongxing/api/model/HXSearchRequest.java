package com.qq.ssw.v2.nidongde.hongxing.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: HXSearchRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXSearchRequest */
/* loaded from: classes.dex */
public final class HXSearchRequest {
    private final String keyword;
    private final String page;
    private final String page_size;

    public HXSearchRequest(String str, String str2, String str3) {
        outline.m3612n0(str, "keyword", str2, "page", str3, "page_size");
        this.keyword = str;
        this.page = str2;
        this.page_size = str3;
    }

    public static /* synthetic */ HXSearchRequest copy$default(HXSearchRequest hXSearchRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hXSearchRequest.keyword;
        }
        if ((i & 2) != 0) {
            str2 = hXSearchRequest.page;
        }
        if ((i & 4) != 0) {
            str3 = hXSearchRequest.page_size;
        }
        return hXSearchRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.keyword;
    }

    public final String component2() {
        return this.page;
    }

    public final String component3() {
        return this.page_size;
    }

    public final HXSearchRequest copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "keyword");
        C5964j.m2153e(str2, "page");
        C5964j.m2153e(str3, "page_size");
        return new HXSearchRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXSearchRequest)) {
            return false;
        }
        HXSearchRequest hXSearchRequest = (HXSearchRequest) obj;
        return C5964j.m2157a(this.keyword, hXSearchRequest.keyword) && C5964j.m2157a(this.page, hXSearchRequest.page) && C5964j.m2157a(this.page_size, hXSearchRequest.page_size);
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getPage_size() {
        return this.page_size;
    }

    public int hashCode() {
        return this.page_size.hashCode() + outline.m3647S(this.page, this.keyword.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXSearchRequest(keyword=");
        T.append(this.keyword);
        T.append(", page=");
        T.append(this.page);
        T.append(", page_size=");
        return outline.m3654L(T, this.page_size, ')');
    }

    public /* synthetic */ HXSearchRequest(String str, String str2, String str3, int i, DefaultConstructorMarker fVar) {
        this(str, str2, (i & 4) != 0 ? "10" : str3);
    }
}
