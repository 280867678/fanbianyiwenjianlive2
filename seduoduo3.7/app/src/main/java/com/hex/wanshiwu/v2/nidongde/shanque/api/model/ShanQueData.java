package com.hex.wanshiwu.v2.nidongde.shanque.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShanQueVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueData */
/* loaded from: classes2.dex */
public final class ShanQueData {
    @NotNull
    public final List<ShanQueVideoInfo> info;

    public ShanQueData(@NotNull List<ShanQueVideoInfo> info) {
        Intrinsics.m3923c(info, "info");
        this.info = info;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShanQueData copy$default(ShanQueData shanQueData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = shanQueData.info;
        }
        return shanQueData.copy(list);
    }

    @NotNull
    public final List<ShanQueVideoInfo> component1() {
        return this.info;
    }

    @NotNull
    public final ShanQueData copy(@NotNull List<ShanQueVideoInfo> info) {
        Intrinsics.m3923c(info, "info");
        return new ShanQueData(info);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShanQueData) && Intrinsics.m3933a(this.info, ((ShanQueData) obj).info);
    }

    @NotNull
    public final List<ShanQueVideoInfo> getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShanQueData(info=" + this.info + ')';
    }
}
