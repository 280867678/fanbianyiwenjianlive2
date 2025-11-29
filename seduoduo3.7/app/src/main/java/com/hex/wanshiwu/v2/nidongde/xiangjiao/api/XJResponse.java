package com.hex.wanshiwu.v2.nidongde.xiangjiao.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.api.Response */
/* loaded from: classes2.dex */
public final class XJResponse<T> {
    public final T data;
    @NotNull
    public final String errmsg;
    public final int retcode;

    public XJResponse(int i, @NotNull String errmsg, T t) {
        Intrinsics.m3923c(errmsg, "errmsg");
        this.retcode = i;
        this.errmsg = errmsg;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XJResponse copy$default(XJResponse response, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = response.retcode;
        }
        if ((i2 & 2) != 0) {
            str = response.errmsg;
        }
        if ((i2 & 4) != 0) {
            obj = response.data;
        }
        return response.copy(i, str, obj);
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
    public final XJResponse<T> copy(int i, @NotNull String errmsg, T t) {
        Intrinsics.m3923c(errmsg, "errmsg");
        return new XJResponse<>(i, errmsg, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJResponse)) {
            return false;
        }
        XJResponse response = (XJResponse) obj;
        return this.retcode == response.retcode && Intrinsics.m3933a((Object) this.errmsg, (Object) response.errmsg) && Intrinsics.m3933a(this.data, response.data);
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
        return "Response(retcode=" + this.retcode + ", errmsg=" + this.errmsg + ", data=" + this.data + ')';
    }
}
