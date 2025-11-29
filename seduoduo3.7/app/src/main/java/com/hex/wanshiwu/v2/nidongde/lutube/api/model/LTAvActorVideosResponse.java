package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTAvActorVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTAvActorVideosResponse */
/* loaded from: classes2.dex */
public final class LTAvActorVideosResponse {
    @NotNull
    public final String actor_cup;
    @NotNull
    public final String actor_name;
    @NotNull
    public final String actor_url;
    @NotNull
    public final List<LTVideoModel> videos;

    public LTAvActorVideosResponse(@NotNull String actor_name, @NotNull String actor_url, @NotNull String actor_cup, @NotNull List<LTVideoModel> videos) {
        Intrinsics.m3923c(actor_name, "actor_name");
        Intrinsics.m3923c(actor_url, "actor_url");
        Intrinsics.m3923c(actor_cup, "actor_cup");
        Intrinsics.m3923c(videos, "videos");
        this.actor_name = actor_name;
        this.actor_url = actor_url;
        this.actor_cup = actor_cup;
        this.videos = videos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTAvActorVideosResponse copy$default(LTAvActorVideosResponse lTAvActorVideosResponse, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lTAvActorVideosResponse.actor_name;
        }
        if ((i & 2) != 0) {
            str2 = lTAvActorVideosResponse.actor_url;
        }
        if ((i & 4) != 0) {
            str3 = lTAvActorVideosResponse.actor_cup;
        }
        if ((i & 8) != 0) {
            list = lTAvActorVideosResponse.videos;
        }
        return lTAvActorVideosResponse.copy(str, str2, str3, list);
    }

    @NotNull
    public final String component1() {
        return this.actor_name;
    }

    @NotNull
    public final String component2() {
        return this.actor_url;
    }

    @NotNull
    public final String component3() {
        return this.actor_cup;
    }

    @NotNull
    public final List<LTVideoModel> component4() {
        return this.videos;
    }

    @NotNull
    public final LTAvActorVideosResponse copy(@NotNull String actor_name, @NotNull String actor_url, @NotNull String actor_cup, @NotNull List<LTVideoModel> videos) {
        Intrinsics.m3923c(actor_name, "actor_name");
        Intrinsics.m3923c(actor_url, "actor_url");
        Intrinsics.m3923c(actor_cup, "actor_cup");
        Intrinsics.m3923c(videos, "videos");
        return new LTAvActorVideosResponse(actor_name, actor_url, actor_cup, videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTAvActorVideosResponse)) {
            return false;
        }
        LTAvActorVideosResponse lTAvActorVideosResponse = (LTAvActorVideosResponse) obj;
        return Intrinsics.m3933a((Object) this.actor_name, (Object) lTAvActorVideosResponse.actor_name) && Intrinsics.m3933a((Object) this.actor_url, (Object) lTAvActorVideosResponse.actor_url) && Intrinsics.m3933a((Object) this.actor_cup, (Object) lTAvActorVideosResponse.actor_cup) && Intrinsics.m3933a(this.videos, lTAvActorVideosResponse.videos);
    }

    @NotNull
    public final String getActor_cup() {
        return this.actor_cup;
    }

    @NotNull
    public final String getActor_name() {
        return this.actor_name;
    }

    @NotNull
    public final String getActor_url() {
        return this.actor_url;
    }

    @NotNull
    public final List<LTVideoModel> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return (((((this.actor_name.hashCode() * 31) + this.actor_url.hashCode()) * 31) + this.actor_cup.hashCode()) * 31) + this.videos.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTAvActorVideosResponse(actor_name=" + this.actor_name + ", actor_url=" + this.actor_url + ", actor_cup=" + this.actor_cup + ", videos=" + this.videos + ')';
    }
}
