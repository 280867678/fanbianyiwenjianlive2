package com.qq.ssw.v2.nidongde.wqsq.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WQSQResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQResponse */
/* loaded from: classes.dex */
public final class WQSQResponse<T> {
    private final T data;

    public WQSQResponse(T t) {
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQResponse copy$default(WQSQResponse wQSQResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = wQSQResponse.data;
        }
        return wQSQResponse.copy(obj);
    }

    public final T component1() {
        return this.data;
    }

    public final WQSQResponse<T> copy(T t) {
        return new WQSQResponse<>(t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WQSQResponse) && C5964j.m2157a(this.data, ((WQSQResponse) obj).data);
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
        return outline.m3655K(outline.m3646T("WQSQResponse(data="), this.data, ')');
    }
}
