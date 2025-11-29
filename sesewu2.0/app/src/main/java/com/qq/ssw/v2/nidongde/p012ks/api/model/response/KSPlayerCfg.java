package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KSConfigResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSPlayerCfg */
/* loaded from: classes.dex */
public final class KSPlayerCfg {
    private final String dekey;
    private final String refer;
    private final String x_auth;

    public KSPlayerCfg(String str, String str2, String str3) {
        outline.m3612n0(str, "x_auth", str2, "refer", str3, "dekey");
        this.x_auth = str;
        this.refer = str2;
        this.dekey = str3;
    }

    public static /* synthetic */ KSPlayerCfg copy$default(KSPlayerCfg kSPlayerCfg, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kSPlayerCfg.x_auth;
        }
        if ((i & 2) != 0) {
            str2 = kSPlayerCfg.refer;
        }
        if ((i & 4) != 0) {
            str3 = kSPlayerCfg.dekey;
        }
        return kSPlayerCfg.copy(str, str2, str3);
    }

    public final String component1() {
        return this.x_auth;
    }

    public final String component2() {
        return this.refer;
    }

    public final String component3() {
        return this.dekey;
    }

    public final KSPlayerCfg copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "x_auth");
        C5964j.m2153e(str2, "refer");
        C5964j.m2153e(str3, "dekey");
        return new KSPlayerCfg(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSPlayerCfg)) {
            return false;
        }
        KSPlayerCfg kSPlayerCfg = (KSPlayerCfg) obj;
        return C5964j.m2157a(this.x_auth, kSPlayerCfg.x_auth) && C5964j.m2157a(this.refer, kSPlayerCfg.refer) && C5964j.m2157a(this.dekey, kSPlayerCfg.dekey);
    }

    public final String getDekey() {
        return this.dekey;
    }

    public final String getRefer() {
        return this.refer;
    }

    public final String getX_auth() {
        return this.x_auth;
    }

    public int hashCode() {
        return this.dekey.hashCode() + outline.m3647S(this.refer, this.x_auth.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KSPlayerCfg(x_auth=");
        T.append(this.x_auth);
        T.append(", refer=");
        T.append(this.refer);
        T.append(", dekey=");
        return outline.m3654L(T, this.dekey, ')');
    }
}
