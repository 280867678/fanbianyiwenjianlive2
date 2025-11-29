package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class VideoInfoEntity {
    public final Vod video;

    public VideoInfoEntity(Vod vod) {
        C1907tw.OooO0o0(vod, "video");
        this.video = vod;
    }

    public static /* synthetic */ VideoInfoEntity copy$default(VideoInfoEntity videoInfoEntity, Vod vod, int i, Object obj) {
        if ((i & 1) != 0) {
            vod = videoInfoEntity.video;
        }
        return videoInfoEntity.copy(vod);
    }

    public final Vod component1() {
        return this.video;
    }

    public final VideoInfoEntity copy(Vod vod) {
        C1907tw.OooO0o0(vod, "video");
        return new VideoInfoEntity(vod);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof VideoInfoEntity) && C1907tw.OooO00o(this.video, ((VideoInfoEntity) obj).video);
        }
        return true;
    }

    public final Vod getVideo() {
        return this.video;
    }

    public int hashCode() {
        Vod vod = this.video;
        if (vod != null) {
            return vod.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "VideoInfoEntity(video=" + this.video + ")";
    }
}
