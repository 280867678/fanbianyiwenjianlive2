package com.qq.ssw.v2.nidongde.p012ks.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KSResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ks.api.model.response.KSResponse */
/* loaded from: classes.dex */
public final class KSResponse<T> {
    private final T data;

    public KSResponse(T t) {
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KSResponse copy$default(KSResponse kSResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = kSResponse.data;
        }
        return kSResponse.copy(obj);
    }

    public final T component1() {
        return this.data;
    }

    public final KSResponse<T> copy(T t) {
        return new KSResponse<>(t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KSResponse) && C5964j.m2157a(this.data, ((KSResponse) obj).data);
    }

    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        T t = this.data;
        if (t == null) {
            return 0;
        }
        return t.hashCode();
    }

    public String toString() {
        return outline.m3655K(outline.m3646T("KSResponse(data="), this.data, ')');
    }
}
