package com.qq.ssw.v2.nidongde.regou.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: ReGouDSPPlayUrlRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.request.ReGouDSPPlayUrlRequest */
/* loaded from: classes.dex */
public final class ReGouDSPPlayUrlRequest {
    private final String code;
    private final int duration;
    private final int totalDuration;

    public ReGouDSPPlayUrlRequest(String str, int i, int i2) {
        C5964j.m2153e(str, "code");
        this.code = str;
        this.duration = i;
        this.totalDuration = i2;
    }

    public static /* synthetic */ ReGouDSPPlayUrlRequest copy$default(ReGouDSPPlayUrlRequest reGouDSPPlayUrlRequest, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = reGouDSPPlayUrlRequest.code;
        }
        if ((i3 & 2) != 0) {
            i = reGouDSPPlayUrlRequest.duration;
        }
        if ((i3 & 4) != 0) {
            i2 = reGouDSPPlayUrlRequest.totalDuration;
        }
        return reGouDSPPlayUrlRequest.copy(str, i, i2);
    }

    public final String component1() {
        return this.code;
    }

    public final int component2() {
        return this.duration;
    }

    public final int component3() {
        return this.totalDuration;
    }

    public final ReGouDSPPlayUrlRequest copy(String str, int i, int i2) {
        C5964j.m2153e(str, "code");
        return new ReGouDSPPlayUrlRequest(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReGouDSPPlayUrlRequest)) {
            return false;
        }
        ReGouDSPPlayUrlRequest reGouDSPPlayUrlRequest = (ReGouDSPPlayUrlRequest) obj;
        return C5964j.m2157a(this.code, reGouDSPPlayUrlRequest.code) && this.duration == reGouDSPPlayUrlRequest.duration && this.totalDuration == reGouDSPPlayUrlRequest.totalDuration;
    }

    public final String getCode() {
        return this.code;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getTotalDuration() {
        return this.totalDuration;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalDuration) + outline.m3637b(this.duration, this.code.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ReGouDSPPlayUrlRequest(code=");
        T.append(this.code);
        T.append(", duration=");
        T.append(this.duration);
        T.append(", totalDuration=");
        return outline.m3658H(T, this.totalDuration, ')');
    }

    public /* synthetic */ ReGouDSPPlayUrlRequest(String str, int i, int i2, int i3, DefaultConstructorMarker fVar) {
        this(str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
