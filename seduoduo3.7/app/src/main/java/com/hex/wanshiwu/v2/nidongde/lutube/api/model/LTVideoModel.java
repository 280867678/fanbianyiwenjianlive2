package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTVideoModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTVideoModel */
/* loaded from: classes2.dex */
public final class LTVideoModel {
    @NotNull
    public final String cover;
    @NotNull
    public final List<String> main_tag;
    @NotNull
    public final String thumb;
    public final long video_duration;
    @NotNull
    public final String video_id;
    @NotNull
    public final String video_title;

    public LTVideoModel(@NotNull String video_id, @NotNull String video_title, @NotNull String thumb, @NotNull String cover, long j, @NotNull List<String> main_tag) {
        Intrinsics.m3923c(video_id, "video_id");
        Intrinsics.m3923c(video_title, "video_title");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(main_tag, "main_tag");
        this.video_id = video_id;
        this.video_title = video_title;
        this.thumb = thumb;
        this.cover = cover;
        this.video_duration = j;
        this.main_tag = main_tag;
    }

    public static /* synthetic */ LTVideoModel copy$default(LTVideoModel lTVideoModel, String str, String str2, String str3, String str4, long j, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lTVideoModel.video_id;
        }
        if ((i & 2) != 0) {
            str2 = lTVideoModel.video_title;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = lTVideoModel.thumb;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = lTVideoModel.cover;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            j = lTVideoModel.video_duration;
        }
        long j2 = j;
        List<String> list2 = list;
        if ((i & 32) != 0) {
            list2 = lTVideoModel.main_tag;
        }
        return lTVideoModel.copy(str, str5, str6, str7, j2, list2);
    }

    @NotNull
    public final String component1() {
        return this.video_id;
    }

    @NotNull
    public final String component2() {
        return this.video_title;
    }

    @NotNull
    public final String component3() {
        return this.thumb;
    }

    @NotNull
    public final String component4() {
        return this.cover;
    }

    public final long component5() {
        return this.video_duration;
    }

    @NotNull
    public final List<String> component6() {
        return this.main_tag;
    }

    @NotNull
    public final LTVideoModel copy(@NotNull String video_id, @NotNull String video_title, @NotNull String thumb, @NotNull String cover, long j, @NotNull List<String> main_tag) {
        Intrinsics.m3923c(video_id, "video_id");
        Intrinsics.m3923c(video_title, "video_title");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(main_tag, "main_tag");
        return new LTVideoModel(video_id, video_title, thumb, cover, j, main_tag);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTVideoModel)) {
            return false;
        }
        LTVideoModel lTVideoModel = (LTVideoModel) obj;
        return Intrinsics.m3933a((Object) this.video_id, (Object) lTVideoModel.video_id) && Intrinsics.m3933a((Object) this.video_title, (Object) lTVideoModel.video_title) && Intrinsics.m3933a((Object) this.thumb, (Object) lTVideoModel.thumb) && Intrinsics.m3933a((Object) this.cover, (Object) lTVideoModel.cover) && this.video_duration == lTVideoModel.video_duration && Intrinsics.m3933a(this.main_tag, lTVideoModel.main_tag);
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @NotNull
    public final List<String> getMain_tag() {
        return this.main_tag;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    public final long getVideo_duration() {
        return this.video_duration;
    }

    @NotNull
    public final String getVideo_id() {
        return this.video_id;
    }

    @NotNull
    public final String getVideo_title() {
        return this.video_title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Long.valueOf(this.video_duration).hashCode();
        return (((((((((this.video_id.hashCode() * 31) + this.video_title.hashCode()) * 31) + this.thumb.hashCode()) * 31) + this.cover.hashCode()) * 31) + hashCode) * 31) + this.main_tag.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTVideoModel(video_id=" + this.video_id + ", video_title=" + this.video_title + ", thumb=" + this.thumb + ", cover=" + this.cover + ", video_duration=" + this.video_duration + ", main_tag=" + this.main_tag + ')';
    }
}
