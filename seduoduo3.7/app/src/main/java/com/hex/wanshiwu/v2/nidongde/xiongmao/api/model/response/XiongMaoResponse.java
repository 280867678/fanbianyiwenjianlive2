package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse */
/* loaded from: classes2.dex */
public final class XiongMaoResponse<T> {
    public final T data;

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

    @NotNull
    public final XiongMaoResponse<T> copy(T t) {
        return new XiongMaoResponse<>(t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoResponse) && Intrinsics.m3933a(this.data, ((XiongMaoResponse) obj).data);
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
        return "XiongMaoResponse(data=" + this.data + ')';
    }
}
