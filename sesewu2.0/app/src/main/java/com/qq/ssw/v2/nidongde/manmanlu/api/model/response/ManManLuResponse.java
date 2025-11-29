package com.qq.ssw.v2.nidongde.manmanlu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ManManLuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse */
/* loaded from: classes.dex */
public final class ManManLuResponse<T> {
    private final T success;

    public ManManLuResponse(T t) {
        this.success = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManManLuResponse copy$default(ManManLuResponse manManLuResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = manManLuResponse.success;
        }
        return manManLuResponse.copy(obj);
    }

    public final T component1() {
        return this.success;
    }

    public final ManManLuResponse<T> copy(T t) {
        return new ManManLuResponse<>(t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ManManLuResponse) && C5964j.m2157a(this.success, ((ManManLuResponse) obj).success);
    }

    public final T getSuccess() {
        return this.success;
    }

    public int hashCode() {
        T t = this.success;
        if (t == null) {
            return 0;
        }
        return t.hashCode();
    }

    public String toString() {
        return outline.m3655K(outline.m3646T("ManManLuResponse(success="), this.success, ')');
    }
}
