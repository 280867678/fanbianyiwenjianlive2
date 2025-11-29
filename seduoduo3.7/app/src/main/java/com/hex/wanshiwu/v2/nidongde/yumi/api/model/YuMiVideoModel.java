package com.hex.wanshiwu.v2.nidongde.yumi.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuMiVideoModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiVideoModel */
/* loaded from: classes2.dex */
public final class YuMiVideoModel {
    @NotNull
    public final String coverpic;
    @NotNull
    public final String definition;
    @NotNull
    public final String duration;
    @NotNull
    public final String islimit;
    @NotNull
    public final String islimitv3;
    @NotNull
    public final String isvip;
    @NotNull
    public final String play_url;
    @NotNull
    public final String scorenum;
    @NotNull
    public final List<YuMiTag> tags;
    @NotNull
    public final String title;
    @NotNull
    public final String vodid;

    public YuMiVideoModel(@NotNull String coverpic, @NotNull String duration, @NotNull String isvip, @NotNull String play_url, @NotNull String scorenum, @NotNull List<YuMiTag> tags, @NotNull String title, @NotNull String vodid, @NotNull String islimitv3, @NotNull String islimit, @NotNull String definition) {
        Intrinsics.m3923c(coverpic, "coverpic");
        Intrinsics.m3923c(duration, "duration");
        Intrinsics.m3923c(isvip, "isvip");
        Intrinsics.m3923c(play_url, "play_url");
        Intrinsics.m3923c(scorenum, "scorenum");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(vodid, "vodid");
        Intrinsics.m3923c(islimitv3, "islimitv3");
        Intrinsics.m3923c(islimit, "islimit");
        Intrinsics.m3923c(definition, "definition");
        this.coverpic = coverpic;
        this.duration = duration;
        this.isvip = isvip;
        this.play_url = play_url;
        this.scorenum = scorenum;
        this.tags = tags;
        this.title = title;
        this.vodid = vodid;
        this.islimitv3 = islimitv3;
        this.islimit = islimit;
        this.definition = definition;
    }

    @NotNull
    public final String component1() {
        return this.coverpic;
    }

    @NotNull
    public final String component10() {
        return this.islimit;
    }

    @NotNull
    public final String component11() {
        return this.definition;
    }

    @NotNull
    public final String component2() {
        return this.duration;
    }

    @NotNull
    public final String component3() {
        return this.isvip;
    }

    @NotNull
    public final String component4() {
        return this.play_url;
    }

    @NotNull
    public final String component5() {
        return this.scorenum;
    }

    @NotNull
    public final List<YuMiTag> component6() {
        return this.tags;
    }

    @NotNull
    public final String component7() {
        return this.title;
    }

    @NotNull
    public final String component8() {
        return this.vodid;
    }

    @NotNull
    public final String component9() {
        return this.islimitv3;
    }

    @NotNull
    public final YuMiVideoModel copy(@NotNull String coverpic, @NotNull String duration, @NotNull String isvip, @NotNull String play_url, @NotNull String scorenum, @NotNull List<YuMiTag> tags, @NotNull String title, @NotNull String vodid, @NotNull String islimitv3, @NotNull String islimit, @NotNull String definition) {
        Intrinsics.m3923c(coverpic, "coverpic");
        Intrinsics.m3923c(duration, "duration");
        Intrinsics.m3923c(isvip, "isvip");
        Intrinsics.m3923c(play_url, "play_url");
        Intrinsics.m3923c(scorenum, "scorenum");
        Intrinsics.m3923c(tags, "tags");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(vodid, "vodid");
        Intrinsics.m3923c(islimitv3, "islimitv3");
        Intrinsics.m3923c(islimit, "islimit");
        Intrinsics.m3923c(definition, "definition");
        return new YuMiVideoModel(coverpic, duration, isvip, play_url, scorenum, tags, title, vodid, islimitv3, islimit, definition);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YuMiVideoModel)) {
            return false;
        }
        YuMiVideoModel yuMiVideoModel = (YuMiVideoModel) obj;
        return Intrinsics.m3933a((Object) this.coverpic, (Object) yuMiVideoModel.coverpic) && Intrinsics.m3933a((Object) this.duration, (Object) yuMiVideoModel.duration) && Intrinsics.m3933a((Object) this.isvip, (Object) yuMiVideoModel.isvip) && Intrinsics.m3933a((Object) this.play_url, (Object) yuMiVideoModel.play_url) && Intrinsics.m3933a((Object) this.scorenum, (Object) yuMiVideoModel.scorenum) && Intrinsics.m3933a(this.tags, yuMiVideoModel.tags) && Intrinsics.m3933a((Object) this.title, (Object) yuMiVideoModel.title) && Intrinsics.m3933a((Object) this.vodid, (Object) yuMiVideoModel.vodid) && Intrinsics.m3933a((Object) this.islimitv3, (Object) yuMiVideoModel.islimitv3) && Intrinsics.m3933a((Object) this.islimit, (Object) yuMiVideoModel.islimit) && Intrinsics.m3933a((Object) this.definition, (Object) yuMiVideoModel.definition);
    }

    @NotNull
    public final String getCoverpic() {
        return this.coverpic;
    }

    @NotNull
    public final String getDefinition() {
        return this.definition;
    }

    @NotNull
    public final String getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getIslimit() {
        return this.islimit;
    }

    @NotNull
    public final String getIslimitv3() {
        return this.islimitv3;
    }

    @NotNull
    public final String getIsvip() {
        return this.isvip;
    }

    @NotNull
    public final String getPlay_url() {
        return this.play_url;
    }

    @NotNull
    public final String getScorenum() {
        return this.scorenum;
    }

    @NotNull
    public final List<YuMiTag> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getVodid() {
        return this.vodid;
    }

    public int hashCode() {
        return (((((((((((((((((((this.coverpic.hashCode() * 31) + this.duration.hashCode()) * 31) + this.isvip.hashCode()) * 31) + this.play_url.hashCode()) * 31) + this.scorenum.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.title.hashCode()) * 31) + this.vodid.hashCode()) * 31) + this.islimitv3.hashCode()) * 31) + this.islimit.hashCode()) * 31) + this.definition.hashCode();
    }

    @NotNull
    public String toString() {
        return "YuMiVideoModel(coverpic=" + this.coverpic + ", duration=" + this.duration + ", isvip=" + this.isvip + ", play_url=" + this.play_url + ", scorenum=" + this.scorenum + ", tags=" + this.tags + ", title=" + this.title + ", vodid=" + this.vodid + ", islimitv3=" + this.islimitv3 + ", islimit=" + this.islimit + ", definition=" + this.definition + ')';
    }
}
