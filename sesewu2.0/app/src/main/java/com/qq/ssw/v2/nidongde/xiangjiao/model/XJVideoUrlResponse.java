package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJVideoUrlResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoUrlResponse */
/* loaded from: classes.dex */
public final class XJVideoUrlResponse {
    private final String httpurl;

    public XJVideoUrlResponse(String str) {
        C5964j.m2153e(str, "httpurl");
        this.httpurl = str;
    }

    public static /* synthetic */ XJVideoUrlResponse copy$default(XJVideoUrlResponse xJVideoUrlResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJVideoUrlResponse.httpurl;
        }
        return xJVideoUrlResponse.copy(str);
    }

    public final String component1() {
        return this.httpurl;
    }

    public final XJVideoUrlResponse copy(String str) {
        C5964j.m2153e(str, "httpurl");
        return new XJVideoUrlResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XJVideoUrlResponse) && C5964j.m2157a(this.httpurl, ((XJVideoUrlResponse) obj).httpurl);
    }

    public final String getHttpurl() {
        return this.httpurl;
    }

    public int hashCode() {
        return this.httpurl.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("XJVideoUrlResponse(httpurl="), this.httpurl, ')');
    }
}
