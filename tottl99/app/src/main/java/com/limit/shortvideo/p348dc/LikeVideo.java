package com.limit.shortvideo.p348dc;

/* renamed from: com.limit.shortvideo.dc.LikeVideo */
/* loaded from: classes.dex */
public final class LikeVideo {
    private final int status;

    public LikeVideo(int i) {
        this.status = i;
    }

    public static /* synthetic */ LikeVideo copy$default(LikeVideo likeVideo, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = likeVideo.status;
        }
        return likeVideo.copy(i);
    }

    public final int component1() {
        return this.status;
    }

    public final LikeVideo copy(int i) {
        return new LikeVideo(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LikeVideo) && this.status == ((LikeVideo) obj).status;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status;
    }

    public String toString() {
        return "LikeVideo(status=" + this.status + ')';
    }
}
