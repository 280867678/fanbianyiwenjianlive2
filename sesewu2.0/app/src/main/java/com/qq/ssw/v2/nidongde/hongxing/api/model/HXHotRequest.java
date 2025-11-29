package com.qq.ssw.v2.nidongde.hongxing.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: HXHotRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXHotRequest */
/* loaded from: classes.dex */
public final class HXHotRequest {
    private final String cate;
    private final String page;
    private final String page_size;

    public HXHotRequest(String str, String str2, String str3) {
        outline.m3612n0(str, "page", str2, "page_size", str3, "cate");
        this.page = str;
        this.page_size = str2;
        this.cate = str3;
    }

    public static /* synthetic */ HXHotRequest copy$default(HXHotRequest hXHotRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hXHotRequest.page;
        }
        if ((i & 2) != 0) {
            str2 = hXHotRequest.page_size;
        }
        if ((i & 4) != 0) {
            str3 = hXHotRequest.cate;
        }
        return hXHotRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.page;
    }

    public final String component2() {
        return this.page_size;
    }

    public final String component3() {
        return this.cate;
    }

    public final HXHotRequest copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "page");
        C5964j.m2153e(str2, "page_size");
        C5964j.m2153e(str3, "cate");
        return new HXHotRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXHotRequest)) {
            return false;
        }
        HXHotRequest hXHotRequest = (HXHotRequest) obj;
        return C5964j.m2157a(this.page, hXHotRequest.page) && C5964j.m2157a(this.page_size, hXHotRequest.page_size) && C5964j.m2157a(this.cate, hXHotRequest.cate);
    }

    public final String getCate() {
        return this.cate;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getPage_size() {
        return this.page_size;
    }

    public int hashCode() {
        return this.cate.hashCode() + outline.m3647S(this.page_size, this.page.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXHotRequest(page=");
        T.append(this.page);
        T.append(", page_size=");
        T.append(this.page_size);
        T.append(", cate=");
        return outline.m3654L(T, this.cate, ')');
    }

    public /* synthetic */ HXHotRequest(String str, String str2, String str3, int i, DefaultConstructorMarker fVar) {
        this(str, (i & 2) != 0 ? "10" : str2, (i & 4) != 0 ? "2" : str3);
    }
}
