package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQResponse */
/* loaded from: classes2.dex */
public final class WQSQResponse<T> {
    public final T data;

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

    @NotNull
    public final WQSQResponse<T> copy(T t) {
        return new WQSQResponse<>(t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WQSQResponse) && Intrinsics.m3933a(this.data, ((WQSQResponse) obj).data);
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
        return "WQSQResponse(data=" + this.data + ')';
    }
}
