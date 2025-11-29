package com.hex.wanshiwu.v2.nidongde.zhibo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZBReMenResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBReMenResponse */
/* loaded from: classes2.dex */
public final class ZBReMenResponse {
    @NotNull
    public final ZBReMen data;

    public ZBReMenResponse(@NotNull ZBReMen data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    public static /* synthetic */ ZBReMenResponse copy$default(ZBReMenResponse zBReMenResponse, ZBReMen zBReMen, int i, Object obj) {
        if ((i & 1) != 0) {
            zBReMen = zBReMenResponse.data;
        }
        return zBReMenResponse.copy(zBReMen);
    }

    @NotNull
    public final ZBReMen component1() {
        return this.data;
    }

    @NotNull
    public final ZBReMenResponse copy(@NotNull ZBReMen data) {
        Intrinsics.m3923c(data, "data");
        return new ZBReMenResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZBReMenResponse) && Intrinsics.m3933a(this.data, ((ZBReMenResponse) obj).data);
    }

    @NotNull
    public final ZBReMen getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZBReMenResponse(data=" + this.data + ')';
    }
}
