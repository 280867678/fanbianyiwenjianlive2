package com.qq.ssw.v2.nidongde.papa51.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaToken.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaToken */
/* loaded from: classes.dex */
public final class PaPaToken {
    private final String token;

    public PaPaToken(String str) {
        C5964j.m2153e(str, "token");
        this.token = str;
    }

    public static /* synthetic */ PaPaToken copy$default(PaPaToken paPaToken, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paPaToken.token;
        }
        return paPaToken.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final PaPaToken copy(String str) {
        C5964j.m2153e(str, "token");
        return new PaPaToken(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PaPaToken) && C5964j.m2157a(this.token, ((PaPaToken) obj).token);
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.token.hashCode();
    }

    public String toString() {
        return outline.m3654L(outline.m3646T("PaPaToken(token="), this.token, ')');
    }
}
