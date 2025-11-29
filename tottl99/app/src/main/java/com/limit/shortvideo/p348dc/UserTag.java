package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.UserTag */
/* loaded from: classes.dex */
public final class UserTag {
    private final String tag_ids;

    public UserTag(String str) {
        C7234l.m30617e(str, "tag_ids");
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
        C7234l.m30617e(str, "tag_ids");
        return new UserTag(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserTag) && C7234l.m30613a(this.tag_ids, ((UserTag) obj).tag_ids);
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
