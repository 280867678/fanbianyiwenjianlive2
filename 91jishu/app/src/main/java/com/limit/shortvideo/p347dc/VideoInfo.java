package com.limit.shortvideo.p347dc;

import com.basics.frame.bean.ShortVideoBean;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.shortvideo.dc.VideoInfo */
/* loaded from: classes.dex */
public final class VideoInfo {
    private final String count;
    private final List<ShortVideoBean> video;

    public VideoInfo(String str, List<ShortVideoBean> list) {
        C7261l.m1863e(str, "count");
        C7261l.m1863e(list, "video");
        this.count = str;
        this.video = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoInfo copy$default(VideoInfo videoInfo, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoInfo.count;
        }
        if ((i & 2) != 0) {
            list = videoInfo.video;
        }
        return videoInfo.copy(str, list);
    }

    public final String component1() {
        return this.count;
    }

    public final List<ShortVideoBean> component2() {
        return this.video;
    }

    public final VideoInfo copy(String str, List<ShortVideoBean> list) {
        C7261l.m1863e(str, "count");
        C7261l.m1863e(list, "video");
        return new VideoInfo(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoInfo)) {
            return false;
        }
        VideoInfo videoInfo = (VideoInfo) obj;
        return C7261l.m1867a(this.count, videoInfo.count) && C7261l.m1867a(this.video, videoInfo.video);
    }

    public final String getCount() {
        return this.count;
    }

    public final List<ShortVideoBean> getVideo() {
        return this.video;
    }

    public int hashCode() {
        return (this.count.hashCode() * 31) + this.video.hashCode();
    }

    public String toString() {
        return "VideoInfo(count=" + this.count + ", video=" + this.video + ')';
    }
}
