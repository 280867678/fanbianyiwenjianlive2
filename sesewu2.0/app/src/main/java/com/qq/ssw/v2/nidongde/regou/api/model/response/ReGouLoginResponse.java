package com.qq.ssw.v2.nidongde.regou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ReGouLoginResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouLoginResponse */
/* loaded from: classes.dex */
public final class ReGouLoginResponse {
    private final String jwt;
    private final int uid;

    public ReGouLoginResponse(int i, String str) {
        C5964j.m2153e(str, "jwt");
        this.uid = i;
        this.jwt = str;
    }

    public static /* synthetic */ ReGouLoginResponse copy$default(ReGouLoginResponse reGouLoginResponse, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = reGouLoginResponse.uid;
        }
        if ((i2 & 2) != 0) {
            str = reGouLoginResponse.jwt;
        }
        return reGouLoginResponse.copy(i, str);
    }

    public final int component1() {
        return this.uid;
    }

    public final String component2() {
        return this.jwt;
    }

    public final ReGouLoginResponse copy(int i, String str) {
        C5964j.m2153e(str, "jwt");
        return new ReGouLoginResponse(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReGouLoginResponse)) {
            return false;
        }
        ReGouLoginResponse reGouLoginResponse = (ReGouLoginResponse) obj;
        return this.uid == reGouLoginResponse.uid && C5964j.m2157a(this.jwt, reGouLoginResponse.jwt);
    }

    public final String getJwt() {
        return this.jwt;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        return this.jwt.hashCode() + (Integer.hashCode(this.uid) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ReGouLoginResponse(uid=");
        T.append(this.uid);
        T.append(", jwt=");
        return outline.m3654L(T, this.jwt, ')');
    }
}
