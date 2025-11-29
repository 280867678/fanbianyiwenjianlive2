package com.qq.ssw.v2.nidongde.wowo.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WoWoVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideo */
/* loaded from: classes.dex */
public final class WoWoVideo {

    /* renamed from: id */
    private final int f3015id;
    private final String videoCover;
    private final String videoName;
    private final String videoUrl;

    public WoWoVideo(String str, String str2, String str3, int i) {
        outline.m3612n0(str, "videoUrl", str2, "videoName", str3, "videoCover");
        this.videoUrl = str;
        this.videoName = str2;
        this.videoCover = str3;
        this.f3015id = i;
    }

    public static /* synthetic */ WoWoVideo copy$default(WoWoVideo woWoVideo, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = woWoVideo.videoUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = woWoVideo.videoName;
        }
        if ((i2 & 4) != 0) {
            str3 = woWoVideo.videoCover;
        }
        if ((i2 & 8) != 0) {
            i = woWoVideo.f3015id;
        }
        return woWoVideo.copy(str, str2, str3, i);
    }

    public final String component1() {
        return this.videoUrl;
    }

    public final String component2() {
        return this.videoName;
    }

    public final String component3() {
        return this.videoCover;
    }

    public final int component4() {
        return this.f3015id;
    }

    public final WoWoVideo copy(String str, String str2, String str3, int i) {
        C5964j.m2153e(str, "videoUrl");
        C5964j.m2153e(str2, "videoName");
        C5964j.m2153e(str3, "videoCover");
        return new WoWoVideo(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WoWoVideo)) {
            return false;
        }
        WoWoVideo woWoVideo = (WoWoVideo) obj;
        return C5964j.m2157a(this.videoUrl, woWoVideo.videoUrl) && C5964j.m2157a(this.videoName, woWoVideo.videoName) && C5964j.m2157a(this.videoCover, woWoVideo.videoCover) && this.f3015id == woWoVideo.f3015id;
    }

    public final int getId() {
        return this.f3015id;
    }

    public final String getVideoCover() {
        return this.videoCover;
    }

    public final String getVideoName() {
        return this.videoName;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        return Integer.hashCode(this.f3015id) + outline.m3647S(this.videoCover, outline.m3647S(this.videoName, this.videoUrl.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WoWoVideo(videoUrl='");
        T.append(this.videoUrl);
        T.append("', videoName='");
        T.append(this.videoName);
        T.append("', videoCover='");
        T.append(this.videoCover);
        T.append("', id=");
        return outline.m3658H(T, this.f3015id, ')');
    }
}
