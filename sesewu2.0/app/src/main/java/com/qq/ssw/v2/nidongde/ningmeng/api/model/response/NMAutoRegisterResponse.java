package com.qq.ssw.v2.nidongde.ningmeng.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: NMAutoRegisterResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMAutoRegisterResponse */
/* loaded from: classes.dex */
public final class NMAutoRegisterResponse {
    private final String token;

    public NMAutoRegisterResponse(String str) {
        C5964j.m2153e(str, "token");
        this.token = str;
    }

    public static /* synthetic */ NMAutoRegisterResponse copy$default(NMAutoRegisterResponse nMAutoRegisterResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nMAutoRegisterResponse.token;
        }
        return nMAutoRegisterResponse.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final NMAutoRegisterResponse copy(String str) {
        C5964j.m2153e(str, "token");
        return new NMAutoRegisterResponse(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NMAutoRegisterResponse) && C5964j.m2157a(this.token, ((NMAutoRegisterResponse) obj).token);
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("NMAutoRegisterResponse(token="), this.token, ')');
    }
}
