package com.qq.ssw.v2.nidongde.papa51.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaUserInfo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaUserInfo */
/* loaded from: classes.dex */
public final class PaPaUserInfo {
    private final String u_device_code;
    private final int u_id;

    public PaPaUserInfo(int i, String str) {
        C5964j.m2153e(str, "u_device_code");
        this.u_id = i;
        this.u_device_code = str;
    }

    public static /* synthetic */ PaPaUserInfo copy$default(PaPaUserInfo paPaUserInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = paPaUserInfo.u_id;
        }
        if ((i2 & 2) != 0) {
            str = paPaUserInfo.u_device_code;
        }
        return paPaUserInfo.copy(i, str);
    }

    public final int component1() {
        return this.u_id;
    }

    public final String component2() {
        return this.u_device_code;
    }

    public final PaPaUserInfo copy(int i, String str) {
        C5964j.m2153e(str, "u_device_code");
        return new PaPaUserInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaPaUserInfo)) {
            return false;
        }
        PaPaUserInfo paPaUserInfo = (PaPaUserInfo) obj;
        return this.u_id == paPaUserInfo.u_id && C5964j.m2157a(this.u_device_code, paPaUserInfo.u_device_code);
    }

    public final String getU_device_code() {
        return this.u_device_code;
    }

    public final int getU_id() {
        return this.u_id;
    }

    public int hashCode() {
        return this.u_device_code.hashCode() + (Integer.hashCode(this.u_id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PaPaUserInfo(u_id=");
        T.append(this.u_id);
        T.append(", u_device_code=");
        return outline.m3654L(T, this.u_device_code, ')');
    }
}
