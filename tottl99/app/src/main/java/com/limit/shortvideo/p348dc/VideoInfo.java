package com.limit.shortvideo.p348dc;

import com.basics.frame.bean.ShortVideoBean;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.VideoInfo */
/* loaded from: classes.dex */
public final class VideoInfo {
    private final String count;
    private final List<ShortVideoBean> video;

    public VideoInfo(String str, List<ShortVideoBean> list) {
        C7234l.m30617e(str, "count");
        C7234l.m30617e(list, "video");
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
        C7234l.m30617e(str, "count");
        C7234l.m30617e(list, "video");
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
        return C7234l.m30613a(this.count, videoInfo.count) && C7234l.m30613a(this.video, videoInfo.video);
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
