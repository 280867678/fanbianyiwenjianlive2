package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHResponse */
/* loaded from: classes2.dex */
public final class KHResponse<T> {
    public final int code;
    public final T data;
    @NotNull
    public final String message;

    public KHResponse(int i, T t, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.data = t;
        this.message = message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KHResponse copy$default(KHResponse kHResponse, int i, Object obj, String str, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = kHResponse.code;
        }
        if ((i2 & 2) != 0) {
            obj = kHResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = kHResponse.message;
        }
        return kHResponse.copy(i, obj, str);
    }

    public final int component1() {
        return this.code;
    }

    public final T component2() {
        return this.data;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @NotNull
    public final KHResponse<T> copy(int i, T t, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        return new KHResponse<>(i, t, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHResponse)) {
            return false;
        }
        KHResponse kHResponse = (KHResponse) obj;
        return this.code == kHResponse.code && Intrinsics.m3933a(this.data, kHResponse.data) && Intrinsics.m3933a((Object) this.message, (Object) kHResponse.message);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        int i = hashCode * 31;
        T t = this.data;
        return ((i + (t == null ? 0 : t.hashCode())) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHResponse(code=" + this.code + ", data=" + this.data + ", message=" + this.message + ')';
    }
}
