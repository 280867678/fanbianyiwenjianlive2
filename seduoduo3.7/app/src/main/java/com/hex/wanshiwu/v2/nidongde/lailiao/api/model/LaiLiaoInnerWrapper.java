package com.hex.wanshiwu.v2.nidongde.lailiao.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LaiLiaoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoInnerWrapper */
/* loaded from: classes2.dex */
public final class LaiLiaoInnerWrapper<T> {
    @NotNull
    public final List<T> info;

    /* JADX WARN: Multi-variable type inference failed */
    public LaiLiaoInnerWrapper(@NotNull List<? extends T> info) {
        Intrinsics.m3923c(info, "info");
        this.info = info;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaiLiaoInnerWrapper copy$default(LaiLiaoInnerWrapper laiLiaoInnerWrapper, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = laiLiaoInnerWrapper.info;
        }
        return laiLiaoInnerWrapper.copy(list);
    }

    @NotNull
    public final List<T> component1() {
        return this.info;
    }

    @NotNull
    public final LaiLiaoInnerWrapper<T> copy(@NotNull List<? extends T> info) {
        Intrinsics.m3923c(info, "info");
        return new LaiLiaoInnerWrapper<>(info);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LaiLiaoInnerWrapper) && Intrinsics.m3933a(this.info, ((LaiLiaoInnerWrapper) obj).info);
    }

    @NotNull
    public final List<T> getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    @NotNull
    public String toString() {
        return "LaiLiaoInnerWrapper(info=" + this.info + ')';
    }
}
