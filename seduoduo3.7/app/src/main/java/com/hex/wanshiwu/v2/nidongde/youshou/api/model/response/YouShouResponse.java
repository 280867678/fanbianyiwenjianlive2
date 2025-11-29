package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouResponse */
/* loaded from: classes2.dex */
public final class YouShouResponse<T> {
    public final int code;
    public final T data;
    @NotNull
    public final String msg;

    public YouShouResponse(int i, @NotNull String msg, T t) {
        Intrinsics.m3923c(msg, "msg");
        this.code = i;
        this.msg = msg;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouResponse copy$default(YouShouResponse youShouResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = youShouResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = youShouResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = youShouResponse.data;
        }
        return youShouResponse.copy(i, str, obj);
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
    public final YouShouResponse<T> copy(int i, @NotNull String msg, T t) {
        Intrinsics.m3923c(msg, "msg");
        return new YouShouResponse<>(i, msg, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouResponse)) {
            return false;
        }
        YouShouResponse youShouResponse = (YouShouResponse) obj;
        return this.code == youShouResponse.code && Intrinsics.m3933a((Object) this.msg, (Object) youShouResponse.msg) && Intrinsics.m3933a(this.data, youShouResponse.data);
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
        return "YouShouResponse(code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + ')';
    }
}
