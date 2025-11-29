package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTVideoListModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoListModel */
/* loaded from: classes2.dex */
public final class LTVideoListModel {
    @NotNull
    public final List<LTVideoModel> videos;

    public LTVideoListModel(@NotNull List<LTVideoModel> videos) {
        Intrinsics.m3923c(videos, "videos");
        this.videos = videos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTVideoListModel copy$default(LTVideoListModel lTVideoListModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTVideoListModel.videos;
        }
        return lTVideoListModel.copy(list);
    }

    @NotNull
    public final List<LTVideoModel> component1() {
        return this.videos;
    }

    @NotNull
    public final LTVideoListModel copy(@NotNull List<LTVideoModel> videos) {
        Intrinsics.m3923c(videos, "videos");
        return new LTVideoListModel(videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTVideoListModel) && Intrinsics.m3933a(this.videos, ((LTVideoListModel) obj).videos);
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
        return "LTVideoListModel(videos=" + this.videos + ')';
    }
}
