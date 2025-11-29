package com.hex.wanshiwu.v2.nidongde.zhibo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZBFirstJuHeCategoryContentResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeCategoryContentResponse */
/* loaded from: classes2.dex */
public final class ZBFirstJuHeCategoryContentResponse {
    @NotNull
    public final List<ZBFirstJuHeContent> zhubo;

    public ZBFirstJuHeCategoryContentResponse(@NotNull List<ZBFirstJuHeContent> zhubo) {
        Intrinsics.m3923c(zhubo, "zhubo");
        this.zhubo = zhubo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZBFirstJuHeCategoryContentResponse copy$default(ZBFirstJuHeCategoryContentResponse zBFirstJuHeCategoryContentResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zBFirstJuHeCategoryContentResponse.zhubo;
        }
        return zBFirstJuHeCategoryContentResponse.copy(list);
    }

    @NotNull
    public final List<ZBFirstJuHeContent> component1() {
        return this.zhubo;
    }

    @NotNull
    public final ZBFirstJuHeCategoryContentResponse copy(@NotNull List<ZBFirstJuHeContent> zhubo) {
        Intrinsics.m3923c(zhubo, "zhubo");
        return new ZBFirstJuHeCategoryContentResponse(zhubo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZBFirstJuHeCategoryContentResponse) && Intrinsics.m3933a(this.zhubo, ((ZBFirstJuHeCategoryContentResponse) obj).zhubo);
    }

    @NotNull
    public final List<ZBFirstJuHeContent> getZhubo() {
        return this.zhubo;
    }

    public int hashCode() {
        return this.zhubo.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZBFirstJuHeCategoryContentResponse(zhubo=" + this.zhubo + ')';
    }
}
