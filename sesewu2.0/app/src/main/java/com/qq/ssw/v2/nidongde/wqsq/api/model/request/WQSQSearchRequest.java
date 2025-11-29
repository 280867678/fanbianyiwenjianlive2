package com.qq.ssw.v2.nidongde.wqsq.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: WQSQSearchRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.request.WQSQSearchRequest */
/* loaded from: classes.dex */
public final class WQSQSearchRequest {
    private final String current;
    private final String keywords;
    private final String page;

    public WQSQSearchRequest(String str, String str2, String str3) {
        outline.m3612n0(str, "current", str2, "keywords", str3, "page");
        this.current = str;
        this.keywords = str2;
        this.page = str3;
    }

    public static /* synthetic */ WQSQSearchRequest copy$default(WQSQSearchRequest wQSQSearchRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQSearchRequest.current;
        }
        if ((i & 2) != 0) {
            str2 = wQSQSearchRequest.keywords;
        }
        if ((i & 4) != 0) {
            str3 = wQSQSearchRequest.page;
        }
        return wQSQSearchRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.current;
    }

    public final String component2() {
        return this.keywords;
    }

    public final String component3() {
        return this.page;
    }

    public final WQSQSearchRequest copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "current");
        C5964j.m2153e(str2, "keywords");
        C5964j.m2153e(str3, "page");
        return new WQSQSearchRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQSearchRequest)) {
            return false;
        }
        WQSQSearchRequest wQSQSearchRequest = (WQSQSearchRequest) obj;
        return C5964j.m2157a(this.current, wQSQSearchRequest.current) && C5964j.m2157a(this.keywords, wQSQSearchRequest.keywords) && C5964j.m2157a(this.page, wQSQSearchRequest.page);
    }

    public final String getCurrent() {
        return this.current;
    }

    public final String getKeywords() {
        return this.keywords;
    }

    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return this.page.hashCode() + outline.m3647S(this.keywords, this.current.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WQSQSearchRequest(current=");
        T.append(this.current);
        T.append(", keywords=");
        T.append(this.keywords);
        T.append(", page=");
        return outline.m3654L(T, this.page, ')');
    }

    public /* synthetic */ WQSQSearchRequest(String str, String str2, String str3, int i, DefaultConstructorMarker fVar) {
        this(str, str2, (i & 4) != 0 ? "10" : str3);
    }
}
