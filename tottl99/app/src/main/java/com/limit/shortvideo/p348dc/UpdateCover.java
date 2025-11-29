package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.UpdateCover */
/* loaded from: classes.dex */
public final class UpdateCover {
    private final String cover_picture;

    public UpdateCover(String str) {
        C7234l.m30617e(str, "cover_picture");
        this.cover_picture = str;
    }

    public static /* synthetic */ UpdateCover copy$default(UpdateCover updateCover, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateCover.cover_picture;
        }
        return updateCover.copy(str);
    }

    public final String component1() {
        return this.cover_picture;
    }

    public final UpdateCover copy(String str) {
        C7234l.m30617e(str, "cover_picture");
        return new UpdateCover(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateCover) && C7234l.m30613a(this.cover_picture, ((UpdateCover) obj).cover_picture);
    }

    public final String getCover_picture() {
        return this.cover_picture;
    }

    public int hashCode() {
        return this.cover_picture.hashCode();
    }

    public String toString() {
        return "UpdateCover(cover_picture=" + this.cover_picture + ')';
    }
}
