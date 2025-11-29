package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDVideoDetail */
/* loaded from: classes2.dex */
public final class ZYDVideoDetail {
    @NotNull
    public final ZYDVideo info;

    public ZYDVideoDetail(@NotNull ZYDVideo info) {
        Intrinsics.m3923c(info, "info");
        this.info = info;
    }

    public static /* synthetic */ ZYDVideoDetail copy$default(ZYDVideoDetail zYDVideoDetail, ZYDVideo zYDVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            zYDVideo = zYDVideoDetail.info;
        }
        return zYDVideoDetail.copy(zYDVideo);
    }

    @NotNull
    public final ZYDVideo component1() {
        return this.info;
    }

    @NotNull
    public final ZYDVideoDetail copy(@NotNull ZYDVideo info) {
        Intrinsics.m3923c(info, "info");
        return new ZYDVideoDetail(info);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDVideoDetail) && Intrinsics.m3933a(this.info, ((ZYDVideoDetail) obj).info);
    }

    @NotNull
    public final ZYDVideo getInfo() {
        return this.info;
    }

    public int hashCode() {
        return this.info.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDVideoDetail(info=" + this.info + ')';
    }
}
