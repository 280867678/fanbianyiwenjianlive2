package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDSearchHotResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDSearchHotResponse */
/* loaded from: classes2.dex */
public final class ZYDSearchHotResponse {
    @NotNull
    public final List<ZYDHotWord> hot;
    @NotNull
    public final List<ZYDVideo> videoList;

    public ZYDSearchHotResponse(@NotNull List<ZYDHotWord> hot, @NotNull List<ZYDVideo> videoList) {
        Intrinsics.m3923c(hot, "hot");
        Intrinsics.m3923c(videoList, "videoList");
        this.hot = hot;
        this.videoList = videoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZYDSearchHotResponse copy$default(ZYDSearchHotResponse zYDSearchHotResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zYDSearchHotResponse.hot;
        }
        if ((i & 2) != 0) {
            list2 = zYDSearchHotResponse.videoList;
        }
        return zYDSearchHotResponse.copy(list, list2);
    }

    @NotNull
    public final List<ZYDHotWord> component1() {
        return this.hot;
    }

    @NotNull
    public final List<ZYDVideo> component2() {
        return this.videoList;
    }

    @NotNull
    public final ZYDSearchHotResponse copy(@NotNull List<ZYDHotWord> hot, @NotNull List<ZYDVideo> videoList) {
        Intrinsics.m3923c(hot, "hot");
        Intrinsics.m3923c(videoList, "videoList");
        return new ZYDSearchHotResponse(hot, videoList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDSearchHotResponse)) {
            return false;
        }
        ZYDSearchHotResponse zYDSearchHotResponse = (ZYDSearchHotResponse) obj;
        return Intrinsics.m3933a(this.hot, zYDSearchHotResponse.hot) && Intrinsics.m3933a(this.videoList, zYDSearchHotResponse.videoList);
    }

    @NotNull
    public final List<ZYDHotWord> getHot() {
        return this.hot;
    }

    @NotNull
    public final List<ZYDVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        return (this.hot.hashCode() * 31) + this.videoList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDSearchHotResponse(hot=" + this.hot + ", videoList=" + this.videoList + ')';
    }
}
