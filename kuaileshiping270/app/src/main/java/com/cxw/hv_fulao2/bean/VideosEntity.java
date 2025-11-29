package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class VideosEntity {
    public final int page;
    public final int total_results;
    public final List<Video> videos;

    public VideosEntity(int i, int i2, List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        this.page = i;
        this.total_results = i2;
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideosEntity copy$default(VideosEntity videosEntity, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = videosEntity.page;
        }
        if ((i3 & 2) != 0) {
            i2 = videosEntity.total_results;
        }
        if ((i3 & 4) != 0) {
            list = videosEntity.videos;
        }
        return videosEntity.copy(i, i2, list);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.total_results;
    }

    public final List<Video> component3() {
        return this.videos;
    }

    public final VideosEntity copy(int i, int i2, List<Video> list) {
        C1907tw.OooO0o0(list, "videos");
        return new VideosEntity(i, i2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideosEntity)) {
            return false;
        }
        VideosEntity videosEntity = (VideosEntity) obj;
        return this.page == videosEntity.page && this.total_results == videosEntity.total_results && C1907tw.OooO00o(this.videos, videosEntity.videos);
    }

    public final int getPage() {
        return this.page;
    }

    public final int getTotal_results() {
        return this.total_results;
    }

    public final List<Video> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int i = ((this.page * 31) + this.total_results) * 31;
        List<Video> list = this.videos;
        return i + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "VideosEntity(page=" + this.page + ", total_results=" + this.total_results + ", videos=" + this.videos + ")";
    }
}
