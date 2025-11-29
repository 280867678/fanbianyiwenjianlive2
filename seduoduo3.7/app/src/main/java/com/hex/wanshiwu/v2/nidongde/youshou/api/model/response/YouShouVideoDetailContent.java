package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideoDetailContent */
/* loaded from: classes2.dex */
public final class YouShouVideoDetailContent {
    @NotNull
    public final List<YouShouVideo> actor;
    @NotNull

    /* renamed from: id */
    public final String f32082id;
    @NotNull
    public final String pic;
    @NotNull
    public final YouShouVideoPlayInfo quality_m;
    @NotNull
    public final String title;

    public YouShouVideoDetailContent(@NotNull String id, @NotNull String title, @NotNull String pic, @NotNull List<YouShouVideo> actor, @NotNull YouShouVideoPlayInfo quality_m) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(actor, "actor");
        Intrinsics.m3923c(quality_m, "quality_m");
        this.f32082id = id;
        this.title = title;
        this.pic = pic;
        this.actor = actor;
        this.quality_m = quality_m;
    }

    public static /* synthetic */ YouShouVideoDetailContent copy$default(YouShouVideoDetailContent youShouVideoDetailContent, String str, String str2, String str3, List list, YouShouVideoPlayInfo youShouVideoPlayInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = youShouVideoDetailContent.f32082id;
        }
        if ((i & 2) != 0) {
            str2 = youShouVideoDetailContent.title;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = youShouVideoDetailContent.pic;
        }
        String str5 = str3;
        List<YouShouVideo> list2 = list;
        if ((i & 8) != 0) {
            list2 = youShouVideoDetailContent.actor;
        }
        List list3 = list2;
        if ((i & 16) != 0) {
            youShouVideoPlayInfo = youShouVideoDetailContent.quality_m;
        }
        return youShouVideoDetailContent.copy(str, str4, str5, list3, youShouVideoPlayInfo);
    }

    @NotNull
    public final String component1() {
        return this.f32082id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.pic;
    }

    @NotNull
    public final List<YouShouVideo> component4() {
        return this.actor;
    }

    @NotNull
    public final YouShouVideoPlayInfo component5() {
        return this.quality_m;
    }

    @NotNull
    public final YouShouVideoDetailContent copy(@NotNull String id, @NotNull String title, @NotNull String pic, @NotNull List<YouShouVideo> actor, @NotNull YouShouVideoPlayInfo quality_m) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(actor, "actor");
        Intrinsics.m3923c(quality_m, "quality_m");
        return new YouShouVideoDetailContent(id, title, pic, actor, quality_m);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouVideoDetailContent)) {
            return false;
        }
        YouShouVideoDetailContent youShouVideoDetailContent = (YouShouVideoDetailContent) obj;
        return Intrinsics.m3933a((Object) this.f32082id, (Object) youShouVideoDetailContent.f32082id) && Intrinsics.m3933a((Object) this.title, (Object) youShouVideoDetailContent.title) && Intrinsics.m3933a((Object) this.pic, (Object) youShouVideoDetailContent.pic) && Intrinsics.m3933a(this.actor, youShouVideoDetailContent.actor) && Intrinsics.m3933a(this.quality_m, youShouVideoDetailContent.quality_m);
    }

    @NotNull
    public final List<YouShouVideo> getActor() {
        return this.actor;
    }

    @NotNull
    public final String getId() {
        return this.f32082id;
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    public final YouShouVideoPlayInfo getQuality_m() {
        return this.quality_m;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((this.f32082id.hashCode() * 31) + this.title.hashCode()) * 31) + this.pic.hashCode()) * 31) + this.actor.hashCode()) * 31) + this.quality_m.hashCode();
    }

    @NotNull
    public String toString() {
        return "YouShouVideoDetailContent(id=" + this.f32082id + ", title=" + this.title + ", pic=" + this.pic + ", actor=" + this.actor + ", quality_m=" + this.quality_m + ')';
    }
}
