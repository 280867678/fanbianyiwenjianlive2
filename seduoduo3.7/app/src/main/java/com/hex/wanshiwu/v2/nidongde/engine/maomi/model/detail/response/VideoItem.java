package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoItem.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response.VideoItem */
/* loaded from: classes2.dex */
public final class VideoItem {
    @NotNull
    public final String down;
    @NotNull
    public final String file;

    public VideoItem(@NotNull String down, @NotNull String file) {
        Intrinsics.m3923c(down, "down");
        Intrinsics.m3923c(file, "file");
        this.down = down;
        this.file = file;
    }

    public static /* synthetic */ VideoItem copy$default(VideoItem videoItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoItem.down;
        }
        if ((i & 2) != 0) {
            str2 = videoItem.file;
        }
        return videoItem.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.down;
    }

    @NotNull
    public final String component2() {
        return this.file;
    }

    @NotNull
    public final VideoItem copy(@NotNull String down, @NotNull String file) {
        Intrinsics.m3923c(down, "down");
        Intrinsics.m3923c(file, "file");
        return new VideoItem(down, file);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoItem)) {
            return false;
        }
        VideoItem videoItem = (VideoItem) obj;
        return Intrinsics.m3933a((Object) this.down, (Object) videoItem.down) && Intrinsics.m3933a((Object) this.file, (Object) videoItem.file);
    }

    @NotNull
    public final String getDown() {
        return this.down;
    }

    @NotNull
    public final String getFile() {
        return this.file;
    }

    public int hashCode() {
        return (this.down.hashCode() * 31) + this.file.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoItem(down=" + this.down + ", file=" + this.file + ')';
    }
}
