package com.basics.frame.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ShortVideoHomeEvent {
    private final int comment;
    private final int is_like;
    private final int likeCount;
    private final String videoId;

    public ShortVideoHomeEvent(String str, int i, int i2, int i3) {
        C7234l.m30617e(str, "videoId");
        this.videoId = str;
        this.likeCount = i;
        this.comment = i2;
        this.is_like = i3;
    }

    public static /* synthetic */ ShortVideoHomeEvent copy$default(ShortVideoHomeEvent shortVideoHomeEvent, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = shortVideoHomeEvent.videoId;
        }
        if ((i4 & 2) != 0) {
            i = shortVideoHomeEvent.likeCount;
        }
        if ((i4 & 4) != 0) {
            i2 = shortVideoHomeEvent.comment;
        }
        if ((i4 & 8) != 0) {
            i3 = shortVideoHomeEvent.is_like;
        }
        return shortVideoHomeEvent.copy(str, i, i2, i3);
    }

    public final String component1() {
        return this.videoId;
    }

    public final int component2() {
        return this.likeCount;
    }

    public final int component3() {
        return this.comment;
    }

    public final int component4() {
        return this.is_like;
    }

    public final ShortVideoHomeEvent copy(String str, int i, int i2, int i3) {
        C7234l.m30617e(str, "videoId");
        return new ShortVideoHomeEvent(str, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortVideoHomeEvent)) {
            return false;
        }
        ShortVideoHomeEvent shortVideoHomeEvent = (ShortVideoHomeEvent) obj;
        return C7234l.m30613a(this.videoId, shortVideoHomeEvent.videoId) && this.likeCount == shortVideoHomeEvent.likeCount && this.comment == shortVideoHomeEvent.comment && this.is_like == shortVideoHomeEvent.is_like;
    }

    public final int getComment() {
        return this.comment;
    }

    public final int getLikeCount() {
        return this.likeCount;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        return (((((this.videoId.hashCode() * 31) + this.likeCount) * 31) + this.comment) * 31) + this.is_like;
    }

    public final int is_like() {
        return this.is_like;
    }

    public String toString() {
        return "ShortVideoHomeEvent(videoId=" + this.videoId + ", likeCount=" + this.likeCount + ", comment=" + this.comment + ", is_like=" + this.is_like + ')';
    }
}
