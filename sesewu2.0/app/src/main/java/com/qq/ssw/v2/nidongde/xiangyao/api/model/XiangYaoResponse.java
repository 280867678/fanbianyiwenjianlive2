package com.qq.ssw.v2.nidongde.xiangyao.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiangYaoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoResponse */
/* loaded from: classes.dex */
public final class XiangYaoResponse<T> {
    private final T data;

    public XiangYaoResponse(T t) {
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiangYaoResponse copy$default(XiangYaoResponse xiangYaoResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = xiangYaoResponse.data;
        }
        return xiangYaoResponse.copy(obj);
    }

    public final T component1() {
        return this.data;
    }

    public final XiangYaoResponse<T> copy(T t) {
        return new XiangYaoResponse<>(t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiangYaoResponse) && C5964j.m2157a(this.data, ((XiangYaoResponse) obj).data);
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
        return outline.m3655K(outline.m3646T("XiangYaoResponse(data="), this.data, ')');
    }
}
