package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDResponse */
/* loaded from: classes2.dex */
public final class MDResponse<T> {
    public final int code;
    public final T data;

    public MDResponse(int i, T t) {
        this.code = i;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDResponse copy$default(MDResponse mDResponse, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = mDResponse.code;
        }
        if ((i2 & 2) != 0) {
            obj = mDResponse.data;
        }
        return mDResponse.copy(i, obj);
    }

    public final int component1() {
        return this.code;
    }

    public final T component2() {
        return this.data;
    }

    @NotNull
    public final MDResponse<T> copy(int i, T t) {
        return new MDResponse<>(i, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDResponse)) {
            return false;
        }
        MDResponse mDResponse = (MDResponse) obj;
        return this.code == mDResponse.code && Intrinsics.m3933a(this.data, mDResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        int i = hashCode * 31;
        T t = this.data;
        return i + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "MDResponse(code=" + this.code + ", data=" + this.data + ')';
    }
}
