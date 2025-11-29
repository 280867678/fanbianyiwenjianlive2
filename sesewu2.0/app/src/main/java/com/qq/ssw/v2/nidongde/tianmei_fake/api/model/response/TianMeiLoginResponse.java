package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiLoginResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiLoginResponse */
/* loaded from: classes.dex */
public final class TianMeiLoginResponse {
    private final String token;

    public TianMeiLoginResponse(String str) {
        C5964j.m2153e(str, "token");
        this.token = str;
    }

    public static /* synthetic */ TianMeiLoginResponse copy$default(TianMeiLoginResponse tianMeiLoginResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tianMeiLoginResponse.token;
        }
        return tianMeiLoginResponse.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final TianMeiLoginResponse copy(String str) {
        C5964j.m2153e(str, "token");
        return new TianMeiLoginResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiLoginResponse) && C5964j.m2157a(this.token, ((TianMeiLoginResponse) obj).token);
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("TianMeiLoginResponse(token="), this.token, ')');
    }
}
