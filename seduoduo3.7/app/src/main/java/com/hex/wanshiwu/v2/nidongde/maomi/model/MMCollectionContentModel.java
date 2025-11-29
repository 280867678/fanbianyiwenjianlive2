package com.hex.wanshiwu.v2.nidongde.maomi.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMCollectionContentModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionContentModel */
/* loaded from: classes2.dex */
public final class MMCollectionContentModel {
    @SerializedName("data")
    @NotNull
    public final List<MMVideoCollectionItem> videos;

    public MMCollectionContentModel(@NotNull List<MMVideoCollectionItem> videos) {
        Intrinsics.m3923c(videos, "videos");
        this.videos = videos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MMCollectionContentModel copy$default(MMCollectionContentModel mMCollectionContentModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mMCollectionContentModel.videos;
        }
        return mMCollectionContentModel.copy(list);
    }

    @NotNull
    public final List<MMVideoCollectionItem> component1() {
        return this.videos;
    }

    @NotNull
    public final MMCollectionContentModel copy(@NotNull List<MMVideoCollectionItem> videos) {
        Intrinsics.m3923c(videos, "videos");
        return new MMCollectionContentModel(videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MMCollectionContentModel) && Intrinsics.m3933a(this.videos, ((MMCollectionContentModel) obj).videos);
    }

    @NotNull
    public final List<MMVideoCollectionItem> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    @NotNull
    public String toString() {
        return "MMCollectionContentModel(videos=" + this.videos + ')';
    }
}
