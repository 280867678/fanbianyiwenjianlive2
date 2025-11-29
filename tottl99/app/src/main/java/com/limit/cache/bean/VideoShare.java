package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class VideoShare {
    private final String share_desc;
    private final String share_title;

    public VideoShare(String str, String str2) {
        C7234l.m30617e(str, "share_title");
        C7234l.m30617e(str2, "share_desc");
        this.share_title = str;
        this.share_desc = str2;
    }

    public static /* synthetic */ VideoShare copy$default(VideoShare videoShare, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoShare.share_title;
        }
        if ((i & 2) != 0) {
            str2 = videoShare.share_desc;
        }
        return videoShare.copy(str, str2);
    }

    public final String component1() {
        return this.share_title;
    }

    public final String component2() {
        return this.share_desc;
    }

    public final VideoShare copy(String str, String str2) {
        C7234l.m30617e(str, "share_title");
        C7234l.m30617e(str2, "share_desc");
        return new VideoShare(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoShare)) {
            return false;
        }
        VideoShare videoShare = (VideoShare) obj;
        return C7234l.m30613a(this.share_title, videoShare.share_title) && C7234l.m30613a(this.share_desc, videoShare.share_desc);
    }

    public final String getShare_desc() {
        return this.share_desc;
    }

    public final String getShare_title() {
        return this.share_title;
    }

    public int hashCode() {
        return (this.share_title.hashCode() * 31) + this.share_desc.hashCode();
    }

    public String toString() {
        return "VideoShare(share_title=" + this.share_title + ", share_desc=" + this.share_desc + ')';
    }
}
