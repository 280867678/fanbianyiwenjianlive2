package com.qq.ssw.v2.nidongde.lutube.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTStatus */
/* loaded from: classes.dex */
public final class LTStatus {
    private final int code;
    private final String message;

    public LTStatus(int i, String str) {
        C5964j.m2153e(str, "message");
        this.code = i;
        this.message = str;
    }

    public static /* synthetic */ LTStatus copy$default(LTStatus lTStatus, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lTStatus.code;
        }
        if ((i2 & 2) != 0) {
            str = lTStatus.message;
        }
        return lTStatus.copy(i, str);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final LTStatus copy(int i, String str) {
        C5964j.m2153e(str, "message");
        return new LTStatus(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTStatus)) {
            return false;
        }
        LTStatus lTStatus = (LTStatus) obj;
        return this.code == lTStatus.code && C5964j.m2157a(this.message, lTStatus.message);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return this.message.hashCode() + (Integer.hashCode(this.code) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTStatus(code=");
        T.append(this.code);
        T.append(", message=");
        return outline.m3654L(T, this.message, ')');
    }
}
