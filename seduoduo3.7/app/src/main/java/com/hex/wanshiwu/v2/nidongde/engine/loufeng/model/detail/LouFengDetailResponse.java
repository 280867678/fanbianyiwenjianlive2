package com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail.LouFengDetailResponse */
/* loaded from: classes2.dex */
public final class LouFengDetailResponse {
    @NotNull
    public final Data data;
    public final int is_collect;
    @NotNull
    public final String msg;
    public final int status;

    public LouFengDetailResponse(@NotNull Data data, int i, @NotNull String msg, int i2) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(msg, "msg");
        this.data = data;
        this.is_collect = i;
        this.msg = msg;
        this.status = i2;
    }

    public static /* synthetic */ LouFengDetailResponse copy$default(LouFengDetailResponse louFengDetailResponse, Data data, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            data = louFengDetailResponse.data;
        }
        if ((i3 & 2) != 0) {
            i = louFengDetailResponse.is_collect;
        }
        if ((i3 & 4) != 0) {
            str = louFengDetailResponse.msg;
        }
        if ((i3 & 8) != 0) {
            i2 = louFengDetailResponse.status;
        }
        return louFengDetailResponse.copy(data, i, str, i2);
    }

    @NotNull
    public final Data component1() {
        return this.data;
    }

    public final int component2() {
        return this.is_collect;
    }

    @NotNull
    public final String component3() {
        return this.msg;
    }

    public final int component4() {
        return this.status;
    }

    @NotNull
    public final LouFengDetailResponse copy(@NotNull Data data, int i, @NotNull String msg, int i2) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(msg, "msg");
        return new LouFengDetailResponse(data, i, msg, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LouFengDetailResponse)) {
            return false;
        }
        LouFengDetailResponse louFengDetailResponse = (LouFengDetailResponse) obj;
        return Intrinsics.m3933a(this.data, louFengDetailResponse.data) && this.is_collect == louFengDetailResponse.is_collect && Intrinsics.m3933a((Object) this.msg, (Object) louFengDetailResponse.msg) && this.status == louFengDetailResponse.status;
    }

    @NotNull
    public final Data getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.is_collect).hashCode();
        hashCode2 = Integer.valueOf(this.status).hashCode();
        return (((((this.data.hashCode() * 31) + hashCode) * 31) + this.msg.hashCode()) * 31) + hashCode2;
    }

    public final int is_collect() {
        return this.is_collect;
    }

    @NotNull
    public String toString() {
        return "LouFengDetailResponse(data=" + this.data + ", is_collect=" + this.is_collect + ", msg=" + this.msg + ", status=" + this.status + ')';
    }
}
