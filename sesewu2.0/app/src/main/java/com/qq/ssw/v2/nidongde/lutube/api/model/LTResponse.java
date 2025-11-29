package com.qq.ssw.v2.nidongde.lutube.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse */
/* loaded from: classes.dex */
public final class LTResponse<T> {
    private final T response;
    private final LTStatus status;

    public LTResponse(LTStatus lTStatus, T t) {
        C5964j.m2153e(lTStatus, "status");
        this.status = lTStatus;
        this.response = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTResponse copy$default(LTResponse lTResponse, LTStatus lTStatus, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            lTStatus = lTResponse.status;
        }
        if ((i & 2) != 0) {
            obj = lTResponse.response;
        }
        return lTResponse.copy(lTStatus, obj);
    }

    public final LTStatus component1() {
        return this.status;
    }

    public final T component2() {
        return this.response;
    }

    public final LTResponse<T> copy(LTStatus lTStatus, T t) {
        C5964j.m2153e(lTStatus, "status");
        return new LTResponse<>(lTStatus, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTResponse)) {
            return false;
        }
        LTResponse lTResponse = (LTResponse) obj;
        return C5964j.m2157a(this.status, lTResponse.status) && C5964j.m2157a(this.response, lTResponse.response);
    }

    public final T getResponse() {
        return this.response;
    }

    public final LTStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        T t = this.response;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTResponse(status=");
        T.append(this.status);
        T.append(", response=");
        return outline.m3655K(T, this.response, ')');
    }
}
