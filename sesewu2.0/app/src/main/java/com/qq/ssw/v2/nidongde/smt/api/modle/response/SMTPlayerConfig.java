package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTPlayerConfigResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTPlayerConfig */
/* loaded from: classes.dex */
public final class SMTPlayerConfig {
    private final String dekey;
    private final String refer;
    private final String x_auth;

    public SMTPlayerConfig(String str, String str2, String str3) {
        outline.m3612n0(str, "x_auth", str2, "refer", str3, "dekey");
        this.x_auth = str;
        this.refer = str2;
        this.dekey = str3;
    }

    public static /* synthetic */ SMTPlayerConfig copy$default(SMTPlayerConfig sMTPlayerConfig, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sMTPlayerConfig.x_auth;
        }
        if ((i & 2) != 0) {
            str2 = sMTPlayerConfig.refer;
        }
        if ((i & 4) != 0) {
            str3 = sMTPlayerConfig.dekey;
        }
        return sMTPlayerConfig.copy(str, str2, str3);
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

    public final SMTPlayerConfig copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "x_auth");
        C5964j.m2153e(str2, "refer");
        C5964j.m2153e(str3, "dekey");
        return new SMTPlayerConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTPlayerConfig)) {
            return false;
        }
        SMTPlayerConfig sMTPlayerConfig = (SMTPlayerConfig) obj;
        return C5964j.m2157a(this.x_auth, sMTPlayerConfig.x_auth) && C5964j.m2157a(this.refer, sMTPlayerConfig.refer) && C5964j.m2157a(this.dekey, sMTPlayerConfig.dekey);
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
        StringBuilder T = outline.m3646T("SMTPlayerConfig(x_auth=");
        T.append(this.x_auth);
        T.append(", refer=");
        T.append(this.refer);
        T.append(", dekey=");
        return outline.m3654L(T, this.dekey, ')');
    }
}
