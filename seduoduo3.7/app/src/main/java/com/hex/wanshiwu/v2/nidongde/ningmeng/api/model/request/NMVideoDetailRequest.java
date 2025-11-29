package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMVideoDetailRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMVideoDetailRequest */
/* loaded from: classes2.dex */
public final class NMVideoDetailRequest {
    @NotNull
    public final String videoId;

    public NMVideoDetailRequest(@NotNull String videoId) {
        Intrinsics.m3923c(videoId, "videoId");
        this.videoId = videoId;
    }

    public static /* synthetic */ NMVideoDetailRequest copy$default(NMVideoDetailRequest nMVideoDetailRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nMVideoDetailRequest.videoId;
        }
        return nMVideoDetailRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.videoId;
    }

    @NotNull
    public final NMVideoDetailRequest copy(@NotNull String videoId) {
        Intrinsics.m3923c(videoId, "videoId");
        return new NMVideoDetailRequest(videoId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NMVideoDetailRequest) && Intrinsics.m3933a((Object) this.videoId, (Object) ((NMVideoDetailRequest) obj).videoId);
    }

    @NotNull
    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        return this.videoId.hashCode();
    }

    @NotNull
    public String toString() {
        return "NMVideoDetailRequest(videoId=" + this.videoId + ')';
    }
}
