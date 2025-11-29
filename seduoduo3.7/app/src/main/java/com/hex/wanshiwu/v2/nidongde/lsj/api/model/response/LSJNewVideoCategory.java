package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJNewVideoCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJNewVideoCategory */
/* loaded from: classes2.dex */
public final class LSJNewVideoCategory {
    @NotNull
    public final String recommendDate;
    @NotNull
    public final List<LSJVideo> videos;

    public LSJNewVideoCategory(@NotNull String recommendDate, @NotNull List<LSJVideo> videos) {
        Intrinsics.m3923c(recommendDate, "recommendDate");
        Intrinsics.m3923c(videos, "videos");
        this.recommendDate = recommendDate;
        this.videos = videos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJNewVideoCategory copy$default(LSJNewVideoCategory lSJNewVideoCategory, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJNewVideoCategory.recommendDate;
        }
        if ((i & 2) != 0) {
            list = lSJNewVideoCategory.videos;
        }
        return lSJNewVideoCategory.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.recommendDate;
    }

    @NotNull
    public final List<LSJVideo> component2() {
        return this.videos;
    }

    @NotNull
    public final LSJNewVideoCategory copy(@NotNull String recommendDate, @NotNull List<LSJVideo> videos) {
        Intrinsics.m3923c(recommendDate, "recommendDate");
        Intrinsics.m3923c(videos, "videos");
        return new LSJNewVideoCategory(recommendDate, videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJNewVideoCategory)) {
            return false;
        }
        LSJNewVideoCategory lSJNewVideoCategory = (LSJNewVideoCategory) obj;
        return Intrinsics.m3933a((Object) this.recommendDate, (Object) lSJNewVideoCategory.recommendDate) && Intrinsics.m3933a(this.videos, lSJNewVideoCategory.videos);
    }

    @NotNull
    public final String getRecommendDate() {
        return this.recommendDate;
    }

    @NotNull
    public final List<LSJVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return (this.recommendDate.hashCode() * 31) + this.videos.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJNewVideoCategory(recommendDate=" + this.recommendDate + ", videos=" + this.videos + ')';
    }
}
