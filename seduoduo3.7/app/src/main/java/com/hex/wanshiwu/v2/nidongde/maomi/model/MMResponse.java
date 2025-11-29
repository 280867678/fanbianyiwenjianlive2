package com.hex.wanshiwu.v2.nidongde.maomi.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.model.MMResponse */
/* loaded from: classes2.dex */
public final class MMResponse<T> {
    public final int code;
    public final T data;
    @NotNull
    public final String message;

    public MMResponse(int i, @NotNull String message, T t) {
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.message = message;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MMResponse copy$default(MMResponse mMResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = mMResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = mMResponse.message;
        }
        if ((i2 & 4) != 0) {
            obj = mMResponse.data;
        }
        return mMResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    public final T component3() {
        return this.data;
    }

    @NotNull
    public final MMResponse<T> copy(int i, @NotNull String message, T t) {
        Intrinsics.m3923c(message, "message");
        return new MMResponse<>(i, message, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMResponse)) {
            return false;
        }
        MMResponse mMResponse = (MMResponse) obj;
        return this.code == mMResponse.code && Intrinsics.m3933a((Object) this.message, (Object) mMResponse.message) && Intrinsics.m3933a(this.data, mMResponse.data);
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
        int hashCode2 = ((hashCode * 31) + this.message.hashCode()) * 31;
        T t = this.data;
        return hashCode2 + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "Response(code=" + this.code + ", msg='" + this.message + "', data=" + this.data + ')';
    }
}
