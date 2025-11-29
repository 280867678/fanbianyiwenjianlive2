package com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DXJResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJResponse */
/* loaded from: classes2.dex */
public final class DXJResponse<T> {
    public final T data;

    public DXJResponse(T t) {
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DXJResponse copy$default(DXJResponse dXJResponse, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = dXJResponse.data;
        }
        return dXJResponse.copy(obj);
    }

    public final T component1() {
        return this.data;
    }

    @NotNull
    public final DXJResponse<T> copy(T t) {
        return new DXJResponse<>(t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DXJResponse) && Intrinsics.m3933a(this.data, ((DXJResponse) obj).data);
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
        return "DXJResponse(data=" + this.data + ')';
    }
}
