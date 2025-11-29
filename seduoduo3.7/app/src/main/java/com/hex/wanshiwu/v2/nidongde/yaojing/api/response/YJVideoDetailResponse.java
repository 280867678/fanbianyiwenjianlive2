package com.hex.wanshiwu.v2.nidongde.yaojing.api.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YJVideoDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJVideoDetailResponse */
/* loaded from: classes2.dex */
public final class YJVideoDetailResponse {
    @NotNull

    /* renamed from: id */
    public final String f32023id;
    @NotNull
    public final List<YJPlayInfo> playUrls;
    @NotNull
    public final String title;

    public YJVideoDetailResponse(@NotNull String id, @NotNull String title, @NotNull List<YJPlayInfo> playUrls) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(playUrls, "playUrls");
        this.f32023id = id;
        this.title = title;
        this.playUrls = playUrls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YJVideoDetailResponse copy$default(YJVideoDetailResponse yJVideoDetailResponse, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yJVideoDetailResponse.f32023id;
        }
        if ((i & 2) != 0) {
            str2 = yJVideoDetailResponse.title;
        }
        if ((i & 4) != 0) {
            list = yJVideoDetailResponse.playUrls;
        }
        return yJVideoDetailResponse.copy(str, str2, list);
    }

    @NotNull
    public final String component1() {
        return this.f32023id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final List<YJPlayInfo> component3() {
        return this.playUrls;
    }

    @NotNull
    public final YJVideoDetailResponse copy(@NotNull String id, @NotNull String title, @NotNull List<YJPlayInfo> playUrls) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(playUrls, "playUrls");
        return new YJVideoDetailResponse(id, title, playUrls);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJVideoDetailResponse)) {
            return false;
        }
        YJVideoDetailResponse yJVideoDetailResponse = (YJVideoDetailResponse) obj;
        return Intrinsics.m3933a((Object) this.f32023id, (Object) yJVideoDetailResponse.f32023id) && Intrinsics.m3933a((Object) this.title, (Object) yJVideoDetailResponse.title) && Intrinsics.m3933a(this.playUrls, yJVideoDetailResponse.playUrls);
    }

    @NotNull
    public final String getId() {
        return this.f32023id;
    }

    @NotNull
    public final List<YJPlayInfo> getPlayUrls() {
        return this.playUrls;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.f32023id.hashCode() * 31) + this.title.hashCode()) * 31) + this.playUrls.hashCode();
    }

    @NotNull
    public String toString() {
        return "YJVideoDetailResponse(id=" + this.f32023id + ", title=" + this.title + ", playUrls=" + this.playUrls + ')';
    }
}
