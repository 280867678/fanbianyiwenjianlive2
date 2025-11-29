package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse */
/* loaded from: classes2.dex */
public final class RiYeResponse<T> {
    public final int code;
    public final T data;
    @NotNull
    public final String msg;

    public RiYeResponse(int i, @NotNull String msg, T t) {
        Intrinsics.m3923c(msg, "msg");
        this.code = i;
        this.msg = msg;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiYeResponse copy$default(RiYeResponse riYeResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = riYeResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = riYeResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = riYeResponse.data;
        }
        return riYeResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    public final T component3() {
        return this.data;
    }

    @NotNull
    public final RiYeResponse<T> copy(int i, @NotNull String msg, T t) {
        Intrinsics.m3923c(msg, "msg");
        return new RiYeResponse<>(i, msg, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeResponse)) {
            return false;
        }
        RiYeResponse riYeResponse = (RiYeResponse) obj;
        return this.code == riYeResponse.code && Intrinsics.m3933a((Object) this.msg, (Object) riYeResponse.msg) && Intrinsics.m3933a(this.data, riYeResponse.data);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        int hashCode2 = ((hashCode * 31) + this.msg.hashCode()) * 31;
        T t = this.data;
        return hashCode2 + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "RiYeResponse(code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + ')';
    }
}
