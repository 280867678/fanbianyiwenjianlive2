package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDLoginResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDLoginResponse */
/* loaded from: classes.dex */
public final class ZYDLoginResponse {
    private final String token;

    public ZYDLoginResponse(String str) {
        C5964j.m2153e(str, "token");
        this.token = str;
    }

    public static /* synthetic */ ZYDLoginResponse copy$default(ZYDLoginResponse zYDLoginResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zYDLoginResponse.token;
        }
        return zYDLoginResponse.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final ZYDLoginResponse copy(String str) {
        C5964j.m2153e(str, "token");
        return new ZYDLoginResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDLoginResponse) && C5964j.m2157a(this.token, ((ZYDLoginResponse) obj).token);
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("ZYDLoginResponse(token="), this.token, ')');
    }
}
