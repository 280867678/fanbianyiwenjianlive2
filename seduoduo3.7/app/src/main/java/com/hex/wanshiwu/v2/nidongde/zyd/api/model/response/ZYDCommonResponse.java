package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDCommonResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCommonResponse */
/* loaded from: classes2.dex */
public final class ZYDCommonResponse {
    @NotNull
    public final List<ZYDVideo> videoList;

    public ZYDCommonResponse(@NotNull List<ZYDVideo> videoList) {
        Intrinsics.m3923c(videoList, "videoList");
        this.videoList = videoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZYDCommonResponse copy$default(ZYDCommonResponse zYDCommonResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zYDCommonResponse.videoList;
        }
        return zYDCommonResponse.copy(list);
    }

    @NotNull
    public final List<ZYDVideo> component1() {
        return this.videoList;
    }

    @NotNull
    public final ZYDCommonResponse copy(@NotNull List<ZYDVideo> videoList) {
        Intrinsics.m3923c(videoList, "videoList");
        return new ZYDCommonResponse(videoList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDCommonResponse) && Intrinsics.m3933a(this.videoList, ((ZYDCommonResponse) obj).videoList);
    }

    @NotNull
    public final List<ZYDVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        return this.videoList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDCommonResponse(videoList=" + this.videoList + ')';
    }
}
