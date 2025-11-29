package com.hex.wanshiwu.v2.nidongde.tom.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TomResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomResponse */
/* loaded from: classes2.dex */
public final class TomResponse<T> {
    public final T data;
    @NotNull
    public final String message;
    public final int status_code;

    public TomResponse(int i, @NotNull String message, T t) {
        Intrinsics.m3923c(message, "message");
        this.status_code = i;
        this.message = message;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TomResponse copy$default(TomResponse tomResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = tomResponse.status_code;
        }
        if ((i2 & 2) != 0) {
            str = tomResponse.message;
        }
        if ((i2 & 4) != 0) {
            obj = tomResponse.data;
        }
        return tomResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.status_code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    public final T component3() {
        return this.data;
    }

    @NotNull
    public final TomResponse<T> copy(int i, @NotNull String message, T t) {
        Intrinsics.m3923c(message, "message");
        return new TomResponse<>(i, message, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomResponse)) {
            return false;
        }
        TomResponse tomResponse = (TomResponse) obj;
        return this.status_code == tomResponse.status_code && Intrinsics.m3933a((Object) this.message, (Object) tomResponse.message) && Intrinsics.m3933a(this.data, tomResponse.data);
    }

    public final T getData() {
        return this.data;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.status_code).hashCode();
        int hashCode2 = ((hashCode * 31) + this.message.hashCode()) * 31;
        T t = this.data;
        return hashCode2 + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "TomResponse(status_code=" + this.status_code + ", message=" + this.message + ", data=" + this.data + ')';
    }
}
