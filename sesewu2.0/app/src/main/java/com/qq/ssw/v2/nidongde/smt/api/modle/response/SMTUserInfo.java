package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTUserInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTUserInfo */
/* loaded from: classes.dex */
public final class SMTUserInfo {
    private final String token;
    private final int uid;

    public SMTUserInfo(int i, String str) {
        C5964j.m2153e(str, "token");
        this.uid = i;
        this.token = str;
    }

    public static /* synthetic */ SMTUserInfo copy$default(SMTUserInfo sMTUserInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sMTUserInfo.uid;
        }
        if ((i2 & 2) != 0) {
            str = sMTUserInfo.token;
        }
        return sMTUserInfo.copy(i, str);
    }

    public final int component1() {
        return this.uid;
    }

    public final String component2() {
        return this.token;
    }

    public final SMTUserInfo copy(int i, String str) {
        C5964j.m2153e(str, "token");
        return new SMTUserInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTUserInfo)) {
            return false;
        }
        SMTUserInfo sMTUserInfo = (SMTUserInfo) obj;
        return this.uid == sMTUserInfo.uid && C5964j.m2157a(this.token, sMTUserInfo.token);
    }

    public final String getToken() {
        return this.token;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        return this.token.hashCode() + (Integer.hashCode(this.uid) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTUserInfo(uid=");
        T.append(this.uid);
        T.append(", token=");
        return outline.m3654L(T, this.token, ')');
    }
}
