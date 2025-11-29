package com.qq.ssw.v2.nidongde.p010kh.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KHToken.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kh.api.model.KHToken */
/* loaded from: classes.dex */
public final class KHToken {
    private final String flag;

    /* renamed from: id */
    private final String f2770id;
    private final String token;

    public KHToken(String str, String str2, String str3) {
        outline.m3612n0(str, "id", str2, "token", str3, "flag");
        this.f2770id = str;
        this.token = str2;
        this.flag = str3;
    }

    public static /* synthetic */ KHToken copy$default(KHToken kHToken, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHToken.f2770id;
        }
        if ((i & 2) != 0) {
            str2 = kHToken.token;
        }
        if ((i & 4) != 0) {
            str3 = kHToken.flag;
        }
        return kHToken.copy(str, str2, str3);
    }

    public final String component1() {
        return this.f2770id;
    }

    public final String component2() {
        return this.token;
    }

    public final String component3() {
        return this.flag;
    }

    public final KHToken copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "token");
        C5964j.m2153e(str3, "flag");
        return new KHToken(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHToken)) {
            return false;
        }
        KHToken kHToken = (KHToken) obj;
        return C5964j.m2157a(this.f2770id, kHToken.f2770id) && C5964j.m2157a(this.token, kHToken.token) && C5964j.m2157a(this.flag, kHToken.flag);
    }

    public final String getFlag() {
        return this.flag;
    }

    public final String getId() {
        return this.f2770id;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        return this.flag.hashCode() + outline.m3647S(this.token, this.f2770id.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KHToken(id=");
        T.append(this.f2770id);
        T.append(", token=");
        T.append(this.token);
        T.append(", flag=");
        return outline.m3654L(T, this.flag, ')');
    }
}
