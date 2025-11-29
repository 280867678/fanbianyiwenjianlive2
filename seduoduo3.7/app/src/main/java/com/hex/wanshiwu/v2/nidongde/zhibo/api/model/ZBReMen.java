package com.hex.wanshiwu.v2.nidongde.zhibo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZBReMenResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBReMen */
/* loaded from: classes2.dex */
public final class ZBReMen {
    @NotNull
    public final List<ZBInfo> info;

    public ZBReMen(@NotNull List<ZBInfo> info) {
        Intrinsics.m3923c(info, "info");
        this.info = info;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZBReMen copy$default(ZBReMen zBReMen, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zBReMen.info;
        }
        return zBReMen.copy(list);
    }

    @NotNull
    public final List<ZBInfo> component1() {
        return this.info;
    }

    @NotNull
    public final ZBReMen copy(@NotNull List<ZBInfo> info) {
        Intrinsics.m3923c(info, "info");
        return new ZBReMen(info);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZBReMen) && Intrinsics.m3933a(this.info, ((ZBReMen) obj).info);
    }

    @NotNull
    public final List<ZBInfo> getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZBReMen(info=" + this.info + ')';
    }
}
