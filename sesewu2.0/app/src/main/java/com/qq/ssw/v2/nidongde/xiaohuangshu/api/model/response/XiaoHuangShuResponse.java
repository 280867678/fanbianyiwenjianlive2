package com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse */
/* loaded from: classes.dex */
public final class XiaoHuangShuResponse<T> {
    private final T data;

    public XiaoHuangShuResponse(T t) {
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoHuangShuResponse copy$default(XiaoHuangShuResponse xiaoHuangShuResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = xiaoHuangShuResponse.data;
        }
        return xiaoHuangShuResponse.copy(obj);
    }

    public final T component1() {
        return this.data;
    }

    public final XiaoHuangShuResponse<T> copy(T t) {
        return new XiaoHuangShuResponse<>(t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoHuangShuResponse) && C5964j.m2157a(this.data, ((XiaoHuangShuResponse) obj).data);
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
        return outline.m3655K(outline.m3646T("XiaoHuangShuResponse(data="), this.data, ')');
    }
}
