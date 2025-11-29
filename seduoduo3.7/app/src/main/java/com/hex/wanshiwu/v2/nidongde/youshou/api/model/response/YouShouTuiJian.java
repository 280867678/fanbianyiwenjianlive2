package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouTuiJian.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouTuiJian */
/* loaded from: classes2.dex */
public final class YouShouTuiJian {
    @NotNull
    public final List<YouShouTuiJianTagsBlock> tags;
    @NotNull
    public final YouShouTuiJianVideoBlock video;

    public YouShouTuiJian(@NotNull YouShouTuiJianVideoBlock video, @NotNull List<YouShouTuiJianTagsBlock> tags) {
        Intrinsics.m3923c(video, "video");
        Intrinsics.m3923c(tags, "tags");
        this.video = video;
        this.tags = tags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YouShouTuiJian copy$default(YouShouTuiJian youShouTuiJian, YouShouTuiJianVideoBlock youShouTuiJianVideoBlock, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            youShouTuiJianVideoBlock = youShouTuiJian.video;
        }
        if ((i & 2) != 0) {
            list = youShouTuiJian.tags;
        }
        return youShouTuiJian.copy(youShouTuiJianVideoBlock, list);
    }

    @NotNull
    public final YouShouTuiJianVideoBlock component1() {
        return this.video;
    }

    @NotNull
    public final List<YouShouTuiJianTagsBlock> component2() {
        return this.tags;
    }

    @NotNull
    public final YouShouTuiJian copy(@NotNull YouShouTuiJianVideoBlock video, @NotNull List<YouShouTuiJianTagsBlock> tags) {
        Intrinsics.m3923c(video, "video");
        Intrinsics.m3923c(tags, "tags");
        return new YouShouTuiJian(video, tags);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouTuiJian)) {
            return false;
        }
        YouShouTuiJian youShouTuiJian = (YouShouTuiJian) obj;
        return Intrinsics.m3933a(this.video, youShouTuiJian.video) && Intrinsics.m3933a(this.tags, youShouTuiJian.tags);
    }

    @NotNull
    public final List<YouShouTuiJianTagsBlock> getTags() {
        return this.tags;
    }

    @NotNull
    public final YouShouTuiJianVideoBlock getVideo() {
        return this.video;
    }

    public int hashCode() {
        return (this.video.hashCode() * 31) + this.tags.hashCode();
    }

    @NotNull
    public String toString() {
        return "YouShouTuiJian(video=" + this.video + ", tags=" + this.tags + ')';
    }
}
