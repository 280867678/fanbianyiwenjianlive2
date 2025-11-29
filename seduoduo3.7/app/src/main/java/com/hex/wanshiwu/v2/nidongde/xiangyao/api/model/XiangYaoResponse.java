package com.hex.wanshiwu.v2.nidongde.xiangyao.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiangYaoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoResponse */
/* loaded from: classes2.dex */
public final class XiangYaoResponse<T> {
    public final T data;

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

    @NotNull
    public final XiangYaoResponse<T> copy(T t) {
        return new XiangYaoResponse<>(t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiangYaoResponse) && Intrinsics.m3933a(this.data, ((XiangYaoResponse) obj).data);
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

    @NotNull
    public String toString() {
        return "XiangYaoResponse(data=" + this.data + ')';
    }
}
