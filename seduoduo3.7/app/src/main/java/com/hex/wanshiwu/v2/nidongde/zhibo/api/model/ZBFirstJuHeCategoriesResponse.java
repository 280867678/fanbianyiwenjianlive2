package com.hex.wanshiwu.v2.nidongde.zhibo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZBFirstJuHeCategoriesResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBFirstJuHeCategoriesResponse */
/* loaded from: classes2.dex */
public final class ZBFirstJuHeCategoriesResponse {
    @NotNull
    public final List<ZBFirstJuHeCategory> pingtai;

    public ZBFirstJuHeCategoriesResponse(@NotNull List<ZBFirstJuHeCategory> pingtai) {
        Intrinsics.m3923c(pingtai, "pingtai");
        this.pingtai = pingtai;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZBFirstJuHeCategoriesResponse copy$default(ZBFirstJuHeCategoriesResponse zBFirstJuHeCategoriesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zBFirstJuHeCategoriesResponse.pingtai;
        }
        return zBFirstJuHeCategoriesResponse.copy(list);
    }

    @NotNull
    public final List<ZBFirstJuHeCategory> component1() {
        return this.pingtai;
    }

    @NotNull
    public final ZBFirstJuHeCategoriesResponse copy(@NotNull List<ZBFirstJuHeCategory> pingtai) {
        Intrinsics.m3923c(pingtai, "pingtai");
        return new ZBFirstJuHeCategoriesResponse(pingtai);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZBFirstJuHeCategoriesResponse) && Intrinsics.m3933a(this.pingtai, ((ZBFirstJuHeCategoriesResponse) obj).pingtai);
    }

    @NotNull
    public final List<ZBFirstJuHeCategory> getPingtai() {
        return this.pingtai;
    }

    public int hashCode() {
        return this.pingtai.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZBFirstJuHeCategoriesResponse(pingtai=" + this.pingtai + ')';
    }
}
