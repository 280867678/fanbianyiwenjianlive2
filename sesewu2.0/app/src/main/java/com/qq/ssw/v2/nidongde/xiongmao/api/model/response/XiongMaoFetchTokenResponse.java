package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoFetchTokenResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoFetchTokenResponse */
/* loaded from: classes.dex */
public final class XiongMaoFetchTokenResponse {
    private final String token;

    public XiongMaoFetchTokenResponse(String str) {
        C5964j.m2153e(str, "token");
        this.token = str;
    }

    public static /* synthetic */ XiongMaoFetchTokenResponse copy$default(XiongMaoFetchTokenResponse xiongMaoFetchTokenResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiongMaoFetchTokenResponse.token;
        }
        return xiongMaoFetchTokenResponse.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final XiongMaoFetchTokenResponse copy(String str) {
        C5964j.m2153e(str, "token");
        return new XiongMaoFetchTokenResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoFetchTokenResponse) && C5964j.m2157a(this.token, ((XiongMaoFetchTokenResponse) obj).token);
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("XiongMaoFetchTokenResponse(token="), this.token, ')');
    }
}
