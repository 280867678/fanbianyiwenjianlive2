package com.hex.wanshiwu.v2.nidongde.engine.lutube.home;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Response.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.home.Response */
/* loaded from: classes2.dex */
public final class Response {
    public final int page;
    public final int total_results;
    @NotNull
    public final List<Video> videos;

    public Response(int i, int i2, @NotNull List<Video> videos) {
        Intrinsics.m3923c(videos, "videos");
        this.page = i;
        this.total_results = i2;
        this.videos = videos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Response copy$default(Response response, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = response.page;
        }
        if ((i3 & 2) != 0) {
            i2 = response.total_results;
        }
        if ((i3 & 4) != 0) {
            list = response.videos;
        }
        return response.copy(i, i2, list);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.total_results;
    }

    @NotNull
    public final List<Video> component3() {
        return this.videos;
    }

    @NotNull
    public final Response copy(int i, int i2, @NotNull List<Video> videos) {
        Intrinsics.m3923c(videos, "videos");
        return new Response(i, i2, videos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Response)) {
            return false;
        }
        Response response = (Response) obj;
        return this.page == response.page && this.total_results == response.total_results && Intrinsics.m3933a(this.videos, response.videos);
    }

    public final int getPage() {
        return this.page;
    }

    public final int getTotal_results() {
        return this.total_results;
    }

    @NotNull
    public final List<Video> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.page).hashCode();
        hashCode2 = Integer.valueOf(this.total_results).hashCode();
        return (((hashCode * 31) + hashCode2) * 31) + this.videos.hashCode();
    }

    @NotNull
    public String toString() {
        return "Response(page=" + this.page + ", total_results=" + this.total_results + ", videos=" + this.videos + ')';
    }
}
