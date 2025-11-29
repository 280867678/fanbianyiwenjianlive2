package com.qq.ssw.v2.nidongde.madou.api.model.response;

import tencent.p127dc.C1553s;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MDFetchVideoUrlResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDFetchVideoUrlResponse */
/* loaded from: classes.dex */
public final class MDFetchVideoUrlResponse {
    private final String vodUrl;

    public MDFetchVideoUrlResponse(String str) {
        C5964j.m2153e(str, "vodUrl");
        this.vodUrl = str;
    }

    public static /* synthetic */ MDFetchVideoUrlResponse copy$default(MDFetchVideoUrlResponse mDFetchVideoUrlResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mDFetchVideoUrlResponse.vodUrl;
        }
        return mDFetchVideoUrlResponse.copy(str);
    }

    public final String component1() {
        return this.vodUrl;
    }

    public final MDFetchVideoUrlResponse copy(String str) {
        C5964j.m2153e(str, "vodUrl");
        return new MDFetchVideoUrlResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDFetchVideoUrlResponse) && C5964j.m2157a(this.vodUrl, ((MDFetchVideoUrlResponse) obj).vodUrl);
    }

    public final String getVideoUrl() {
        return C5964j.m2149i(C1553s.f7714i, this.vodUrl);
    }

    public final String getVodUrl() {
        return this.vodUrl;
    }

    public int hashCode() {
        return this.vodUrl.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("MDFetchVideoUrlResponse(vodUrl="), this.vodUrl, ')');
    }
}
