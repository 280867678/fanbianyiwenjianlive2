package com.limit.shortvideo.p347dc;

import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.shortvideo.dc.ShortVideoComment */
/* loaded from: classes.dex */
public final class ShortVideoComment {
    private final List<Comment> comment;
    private final String count;

    public ShortVideoComment(String str, List<Comment> list) {
        C7261l.m1863e(str, "count");
        C7261l.m1863e(list, "comment");
        this.count = str;
        this.comment = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShortVideoComment copy$default(ShortVideoComment shortVideoComment, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shortVideoComment.count;
        }
        if ((i & 2) != 0) {
            list = shortVideoComment.comment;
        }
        return shortVideoComment.copy(str, list);
    }

    public final String component1() {
        return this.count;
    }

    public final List<Comment> component2() {
        return this.comment;
    }

    public final ShortVideoComment copy(String str, List<Comment> list) {
        C7261l.m1863e(str, "count");
        C7261l.m1863e(list, "comment");
        return new ShortVideoComment(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortVideoComment)) {
            return false;
        }
        ShortVideoComment shortVideoComment = (ShortVideoComment) obj;
        return C7261l.m1867a(this.count, shortVideoComment.count) && C7261l.m1867a(this.comment, shortVideoComment.comment);
    }

    public final List<Comment> getComment() {
        return this.comment;
    }

    public final String getCount() {
        return this.count;
    }

    public int hashCode() {
        return (this.count.hashCode() * 31) + this.comment.hashCode();
    }

    public String toString() {
        return "ShortVideoComment(count=" + this.count + ", comment=" + this.comment + ')';
    }
}
