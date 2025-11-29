package com.limit.shortvideo.p347dc;

import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.shortvideo.dc.VideoShortAd */
/* loaded from: classes.dex */
public final class VideoShortAd {
    private final List<VideoShortAdItem> list;

    public VideoShortAd(List<VideoShortAdItem> list) {
        C7261l.m1863e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoShortAd copy$default(VideoShortAd videoShortAd, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = videoShortAd.list;
        }
        return videoShortAd.copy(list);
    }

    public final List<VideoShortAdItem> component1() {
        return this.list;
    }

    public final VideoShortAd copy(List<VideoShortAdItem> list) {
        C7261l.m1863e(list, "list");
        return new VideoShortAd(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VideoShortAd) && C7261l.m1867a(this.list, ((VideoShortAd) obj).list);
    }

    public final List<VideoShortAdItem> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return "VideoShortAd(list=" + this.list + ')';
    }
}
