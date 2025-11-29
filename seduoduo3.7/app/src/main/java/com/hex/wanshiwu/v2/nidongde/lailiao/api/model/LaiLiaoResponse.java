package com.hex.wanshiwu.v2.nidongde.lailiao.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LaiLiaoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoResponse */
/* loaded from: classes2.dex */
public final class LaiLiaoResponse<T> {
    @NotNull
    public final LaiLiaoInnerWrapper<T> data;

    public LaiLiaoResponse(@NotNull LaiLiaoInnerWrapper<T> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaiLiaoResponse copy$default(LaiLiaoResponse laiLiaoResponse, LaiLiaoInnerWrapper laiLiaoInnerWrapper, int i, Object obj) {
        if ((i & 1) != 0) {
            laiLiaoInnerWrapper = laiLiaoResponse.data;
        }
        return laiLiaoResponse.copy(laiLiaoInnerWrapper);
    }

    @NotNull
    public final LaiLiaoInnerWrapper<T> component1() {
        return this.data;
    }

    @NotNull
    public final LaiLiaoResponse<T> copy(@NotNull LaiLiaoInnerWrapper<T> data) {
        Intrinsics.m3923c(data, "data");
        return new LaiLiaoResponse<>(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LaiLiaoResponse) && Intrinsics.m3933a(this.data, ((LaiLiaoResponse) obj).data);
    }

    @NotNull
    public final LaiLiaoInnerWrapper<T> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "LaiLiaoResponse(data=" + this.data + ')';
    }
}
