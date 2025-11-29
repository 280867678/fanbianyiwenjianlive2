package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTCommonVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTCommonVideosResponse */
/* loaded from: classes2.dex */
public final class LTCommonVideosResponse {
    @NotNull
    public final List<LTVideoModel> videos;

    public LTCommonVideosResponse(@NotNull List<LTVideoModel> videos) {
        Intrinsics.m3923c(videos, "videos");
        this.videos = videos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTCommonVideosResponse copy$default(LTCommonVideosResponse lTCommonVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTCommonVideosResponse.videos;
        }
        return lTCommonVideosResponse.copy(list);
    }

    @NotNull
    public final List<LTVideoModel> component1() {
        return this.videos;
    }

    @NotNull
    public final LTCommonVideosResponse copy(@NotNull List<LTVideoModel> videos) {
        Intrinsics.m3923c(videos, "videos");
        return new LTCommonVideosResponse(videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTCommonVideosResponse) && Intrinsics.m3933a(this.videos, ((LTCommonVideosResponse) obj).videos);
    }

    @NotNull
    public final List<LTVideoModel> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTCommonVideosResponse(videos=" + this.videos + ')';
    }
}
