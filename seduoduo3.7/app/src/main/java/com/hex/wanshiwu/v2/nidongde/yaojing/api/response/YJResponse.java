package com.hex.wanshiwu.v2.nidongde.yaojing.api.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YJResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJResponse */
/* loaded from: classes2.dex */
public final class YJResponse<T> {
    public final int err;
    public final T ext;
    @NotNull
    public final String msg;

    public YJResponse(int i, @NotNull String msg, T t) {
        Intrinsics.m3923c(msg, "msg");
        this.err = i;
        this.msg = msg;
        this.ext = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJResponse copy$default(YJResponse yJResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = yJResponse.err;
        }
        if ((i2 & 2) != 0) {
            str = yJResponse.msg;
        }
        if ((i2 & 4) != 0) {
            obj = yJResponse.ext;
        }
        return yJResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.err;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    public final T component3() {
        return this.ext;
    }

    @NotNull
    public final YJResponse<T> copy(int i, @NotNull String msg, T t) {
        Intrinsics.m3923c(msg, "msg");
        return new YJResponse<>(i, msg, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJResponse)) {
            return false;
        }
        YJResponse yJResponse = (YJResponse) obj;
        return this.err == yJResponse.err && Intrinsics.m3933a((Object) this.msg, (Object) yJResponse.msg) && Intrinsics.m3933a(this.ext, yJResponse.ext);
    }

    public final int getErr() {
        return this.err;
    }

    public final T getExt() {
        return this.ext;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.err).hashCode();
        int hashCode2 = ((hashCode * 31) + this.msg.hashCode()) * 31;
        T t = this.ext;
        return hashCode2 + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "YJResponse(err=" + this.err + ", msg=" + this.msg + ", ext=" + this.ext + ')';
    }
}
