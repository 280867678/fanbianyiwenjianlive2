package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuChannelContentResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelContentResponse */
/* loaded from: classes2.dex */
public final class XiaoZhuChannelContentResponse {
    @NotNull
    public final List<XiaoZhuVideo> videos;

    public XiaoZhuChannelContentResponse(@NotNull List<XiaoZhuVideo> videos) {
        Intrinsics.m3923c(videos, "videos");
        this.videos = videos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuChannelContentResponse copy$default(XiaoZhuChannelContentResponse xiaoZhuChannelContentResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiaoZhuChannelContentResponse.videos;
        }
        return xiaoZhuChannelContentResponse.copy(list);
    }

    @NotNull
    public final List<XiaoZhuVideo> component1() {
        return this.videos;
    }

    @NotNull
    public final XiaoZhuChannelContentResponse copy(@NotNull List<XiaoZhuVideo> videos) {
        Intrinsics.m3923c(videos, "videos");
        return new XiaoZhuChannelContentResponse(videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuChannelContentResponse) && Intrinsics.m3933a(this.videos, ((XiaoZhuChannelContentResponse) obj).videos);
    }

    @NotNull
    public final List<XiaoZhuVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiaoZhuChannelContentResponse(videos=" + this.videos + ')';
    }
}
