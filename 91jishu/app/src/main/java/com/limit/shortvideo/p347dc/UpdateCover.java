package com.limit.shortvideo.p347dc;

import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.shortvideo.dc.UpdateCover */
/* loaded from: classes.dex */
public final class UpdateCover {
    private final String cover_picture;

    public UpdateCover(String str) {
        C7261l.m1863e(str, "cover_picture");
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
        C7261l.m1863e(str, "cover_picture");
        return new UpdateCover(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UpdateCover) && C7261l.m1867a(this.cover_picture, ((UpdateCover) obj).cover_picture);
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
