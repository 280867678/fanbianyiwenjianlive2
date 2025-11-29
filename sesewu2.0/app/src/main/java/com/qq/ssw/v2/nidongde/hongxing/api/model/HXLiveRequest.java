package com.qq.ssw.v2.nidongde.hongxing.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: HXLiveRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveRequest */
/* loaded from: classes.dex */
public final class HXLiveRequest {
    private final String cid;
    private final String page;
    private final String page_size;

    public HXLiveRequest(String str, String str2, String str3) {
        outline.m3612n0(str, "page", str2, "page_size", str3, "cid");
        this.page = str;
        this.page_size = str2;
        this.cid = str3;
    }

    public static /* synthetic */ HXLiveRequest copy$default(HXLiveRequest hXLiveRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hXLiveRequest.page;
        }
        if ((i & 2) != 0) {
            str2 = hXLiveRequest.page_size;
        }
        if ((i & 4) != 0) {
            str3 = hXLiveRequest.cid;
        }
        return hXLiveRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.page;
    }

    public final String component2() {
        return this.page_size;
    }

    public final String component3() {
        return this.cid;
    }

    public final HXLiveRequest copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "page");
        C5964j.m2153e(str2, "page_size");
        C5964j.m2153e(str3, "cid");
        return new HXLiveRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXLiveRequest)) {
            return false;
        }
        HXLiveRequest hXLiveRequest = (HXLiveRequest) obj;
        return C5964j.m2157a(this.page, hXLiveRequest.page) && C5964j.m2157a(this.page_size, hXLiveRequest.page_size) && C5964j.m2157a(this.cid, hXLiveRequest.cid);
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getPage_size() {
        return this.page_size;
    }

    public int hashCode() {
        return this.cid.hashCode() + outline.m3647S(this.page_size, this.page.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXLiveRequest(page=");
        T.append(this.page);
        T.append(", page_size=");
        T.append(this.page_size);
        T.append(", cid=");
        return outline.m3654L(T, this.cid, ')');
    }

    public /* synthetic */ HXLiveRequest(String str, String str2, String str3, int i, DefaultConstructorMarker fVar) {
        this(str, (i & 2) != 0 ? "10" : str2, (i & 4) != 0 ? "1" : str3);
    }
}
