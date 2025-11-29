package com.qq.ssw.v2.nidongde.zyd.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: ZYDSearchRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDSearchRequest */
/* loaded from: classes.dex */
public final class ZYDSearchRequest {
    private final String key_word;
    private final String limit;
    private final String page;

    public ZYDSearchRequest(String str, String str2, String str3) {
        outline.m3612n0(str, "key_word", str2, "page", str3, "limit");
        this.key_word = str;
        this.page = str2;
        this.limit = str3;
    }

    public static /* synthetic */ ZYDSearchRequest copy$default(ZYDSearchRequest zYDSearchRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDSearchRequest.key_word;
        }
        if ((i & 2) != 0) {
            str2 = zYDSearchRequest.page;
        }
        if ((i & 4) != 0) {
            str3 = zYDSearchRequest.limit;
        }
        return zYDSearchRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.key_word;
    }

    public final String component2() {
        return this.page;
    }

    public final String component3() {
        return this.limit;
    }

    public final ZYDSearchRequest copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "key_word");
        C5964j.m2153e(str2, "page");
        C5964j.m2153e(str3, "limit");
        return new ZYDSearchRequest(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDSearchRequest)) {
            return false;
        }
        ZYDSearchRequest zYDSearchRequest = (ZYDSearchRequest) obj;
        return C5964j.m2157a(this.key_word, zYDSearchRequest.key_word) && C5964j.m2157a(this.page, zYDSearchRequest.page) && C5964j.m2157a(this.limit, zYDSearchRequest.limit);
    }

    public final String getKey_word() {
        return this.key_word;
    }

    public final String getLimit() {
        return this.limit;
    }

    public final String getPage() {
        return this.page;
    }

    public int hashCode() {
        return this.limit.hashCode() + outline.m3647S(this.page, this.key_word.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ZYDSearchRequest(key_word=");
        T.append(this.key_word);
        T.append(", page=");
        T.append(this.page);
        T.append(", limit=");
        return outline.m3654L(T, this.limit, ')');
    }

    public /* synthetic */ ZYDSearchRequest(String str, String str2, String str3, int i, DefaultConstructorMarker fVar) {
        this(str, str2, (i & 4) != 0 ? "10" : str3);
    }
}
