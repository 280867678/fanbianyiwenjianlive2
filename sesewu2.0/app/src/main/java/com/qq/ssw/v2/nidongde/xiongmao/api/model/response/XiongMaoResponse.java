package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse */
/* loaded from: classes.dex */
public final class XiongMaoResponse<T> {
    private final T data;

    public XiongMaoResponse(T t) {
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoResponse copy$default(XiongMaoResponse xiongMaoResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = xiongMaoResponse.data;
        }
        return xiongMaoResponse.copy(obj);
    }

    public final T component1() {
        return this.data;
    }

    public final XiongMaoResponse<T> copy(T t) {
        return new XiongMaoResponse<>(t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoResponse) && C5964j.m2157a(this.data, ((XiongMaoResponse) obj).data);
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
        return outline.m3655K(outline.m3646T("XiongMaoResponse(data="), this.data, ')');
    }
}
