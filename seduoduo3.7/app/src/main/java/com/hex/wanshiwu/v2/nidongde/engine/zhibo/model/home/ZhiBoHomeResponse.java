package com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZhiBoHomeResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home.ZhiBoHomeResponse */
/* loaded from: classes2.dex */
public final class ZhiBoHomeResponse {
    @NotNull
    public final Data data;
    @NotNull
    public final String msg;
    public final int ret;

    public ZhiBoHomeResponse(@NotNull Data data, @NotNull String msg, int i) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(msg, "msg");
        this.data = data;
        this.msg = msg;
        this.ret = i;
    }

    public static /* synthetic */ ZhiBoHomeResponse copy$default(ZhiBoHomeResponse zhiBoHomeResponse, Data data, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            data = zhiBoHomeResponse.data;
        }
        if ((i2 & 2) != 0) {
            str = zhiBoHomeResponse.msg;
        }
        if ((i2 & 4) != 0) {
            i = zhiBoHomeResponse.ret;
        }
        return zhiBoHomeResponse.copy(data, str, i);
    }

    @NotNull
    public final Data component1() {
        return this.data;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    public final int component3() {
        return this.ret;
    }

    @NotNull
    public final ZhiBoHomeResponse copy(@NotNull Data data, @NotNull String msg, int i) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(msg, "msg");
        return new ZhiBoHomeResponse(data, msg, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZhiBoHomeResponse)) {
            return false;
        }
        ZhiBoHomeResponse zhiBoHomeResponse = (ZhiBoHomeResponse) obj;
        return Intrinsics.m3933a(this.data, zhiBoHomeResponse.data) && Intrinsics.m3933a((Object) this.msg, (Object) zhiBoHomeResponse.msg) && this.ret == zhiBoHomeResponse.ret;
    }

    @NotNull
    public final Data getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final int getRet() {
        return this.ret;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.ret).hashCode();
        return (((this.data.hashCode() * 31) + this.msg.hashCode()) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "ZhiBoHomeResponse(data=" + this.data + ", msg=" + this.msg + ", ret=" + this.ret + ')';
    }
}
