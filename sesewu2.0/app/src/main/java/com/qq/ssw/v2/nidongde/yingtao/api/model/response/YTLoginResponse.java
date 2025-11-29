package com.qq.ssw.v2.nidongde.yingtao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YTLoginResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTLoginResponse */
/* loaded from: classes.dex */
public final class YTLoginResponse {
    private final String token;

    public YTLoginResponse(String str) {
        C5964j.m2153e(str, "token");
        this.token = str;
    }

    public static /* synthetic */ YTLoginResponse copy$default(YTLoginResponse yTLoginResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yTLoginResponse.token;
        }
        return yTLoginResponse.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final YTLoginResponse copy(String str) {
        C5964j.m2153e(str, "token");
        return new YTLoginResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YTLoginResponse) && C5964j.m2157a(this.token, ((YTLoginResponse) obj).token);
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("YTLoginResponse(token="), this.token, ')');
    }
}
