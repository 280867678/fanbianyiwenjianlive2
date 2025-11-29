package com.limit.shortvideo.p348dc;

/* renamed from: com.limit.shortvideo.dc.ShortVideoIsPlay */
/* loaded from: classes.dex */
public final class ShortVideoIsPlay {
    private final int isUser;
    private final int is_comment;
    private final int is_update;
    private final int videoNum;

    public ShortVideoIsPlay(int i, int i2, int i3, int i4) {
        this.videoNum = i;
        this.isUser = i2;
        this.is_update = i3;
        this.is_comment = i4;
    }

    public static /* synthetic */ ShortVideoIsPlay copy$default(ShortVideoIsPlay shortVideoIsPlay, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = shortVideoIsPlay.videoNum;
        }
        if ((i5 & 2) != 0) {
            i2 = shortVideoIsPlay.isUser;
        }
        if ((i5 & 4) != 0) {
            i3 = shortVideoIsPlay.is_update;
        }
        if ((i5 & 8) != 0) {
            i4 = shortVideoIsPlay.is_comment;
        }
        return shortVideoIsPlay.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.videoNum;
    }

    public final int component2() {
        return this.isUser;
    }

    public final int component3() {
        return this.is_update;
    }

    public final int component4() {
        return this.is_comment;
    }

    public final ShortVideoIsPlay copy(int i, int i2, int i3, int i4) {
        return new ShortVideoIsPlay(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortVideoIsPlay)) {
            return false;
        }
        ShortVideoIsPlay shortVideoIsPlay = (ShortVideoIsPlay) obj;
        return this.videoNum == shortVideoIsPlay.videoNum && this.isUser == shortVideoIsPlay.isUser && this.is_update == shortVideoIsPlay.is_update && this.is_comment == shortVideoIsPlay.is_comment;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        return (((((this.videoNum * 31) + this.isUser) * 31) + this.is_update) * 31) + this.is_comment;
    }

    public final int isUser() {
        return this.isUser;
    }

    public final int is_comment() {
        return this.is_comment;
    }

    public final int is_update() {
        return this.is_update;
    }

    public String toString() {
        return "ShortVideoIsPlay(videoNum=" + this.videoNum + ", isUser=" + this.isUser + ", is_update=" + this.is_update + ", is_comment=" + this.is_comment + ')';
    }
}
