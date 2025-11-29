package com.hex.wanshiwu.v2.nidongde.yumi.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuMiResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiResponse */
/* loaded from: classes2.dex */
public final class YuMiResponse<T> {
    public final T data;
    @NotNull
    public final String errmsg;
    public final int retcode;

    public YuMiResponse(int i, @NotNull String errmsg, T t) {
        Intrinsics.m3923c(errmsg, "errmsg");
        this.retcode = i;
        this.errmsg = errmsg;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YuMiResponse copy$default(YuMiResponse yuMiResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = yuMiResponse.retcode;
        }
        if ((i2 & 2) != 0) {
            str = yuMiResponse.errmsg;
        }
        if ((i2 & 4) != 0) {
            obj = yuMiResponse.data;
        }
        return yuMiResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.retcode;
    }

    @NotNull
    public final String component2() {
        return this.errmsg;
    }

    public final T component3() {
        return this.data;
    }

    @NotNull
    public final YuMiResponse<T> copy(int i, @NotNull String errmsg, T t) {
        Intrinsics.m3923c(errmsg, "errmsg");
        return new YuMiResponse<>(i, errmsg, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YuMiResponse)) {
            return false;
        }
        YuMiResponse yuMiResponse = (YuMiResponse) obj;
        return this.retcode == yuMiResponse.retcode && Intrinsics.m3933a((Object) this.errmsg, (Object) yuMiResponse.errmsg) && Intrinsics.m3933a(this.data, yuMiResponse.data);
    }

    public final T getData() {
        return this.data;
    }

    @NotNull
    public final String getErrmsg() {
        return this.errmsg;
    }

    public final int getRetcode() {
        return this.retcode;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.retcode).hashCode();
        int hashCode2 = ((hashCode * 31) + this.errmsg.hashCode()) * 31;
        T t = this.data;
        return hashCode2 + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "YuMiResponse(retcode=" + this.retcode + ", errmsg=" + this.errmsg + ", data=" + this.data + ')';
    }
}
