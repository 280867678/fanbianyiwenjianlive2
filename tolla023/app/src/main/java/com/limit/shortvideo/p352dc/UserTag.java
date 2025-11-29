package com.limit.shortvideo.p352dc;

import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.shortvideo.dc.UserTag */
/* loaded from: classes.dex */
public final class UserTag {
    private final String tag_ids;

    public UserTag(String str) {
        C7603l.m1980e(str, "tag_ids");
        this.tag_ids = str;
    }

    public static /* synthetic */ UserTag copy$default(UserTag userTag, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userTag.tag_ids;
        }
        return userTag.copy(str);
    }

    public final String component1() {
        return this.tag_ids;
    }

    public final UserTag copy(String str) {
        C7603l.m1980e(str, "tag_ids");
        return new UserTag(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserTag) && C7603l.m1984a(this.tag_ids, ((UserTag) obj).tag_ids);
    }

    public final String getTag_ids() {
        return this.tag_ids;
    }

    public int hashCode() {
        return this.tag_ids.hashCode();
    }

    public String toString() {
        return "UserTag(tag_ids=" + this.tag_ids + ')';
    }
}
