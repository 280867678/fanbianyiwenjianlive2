package com.limit.shortvideo.p348dc;

import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.TagData */
/* loaded from: classes.dex */
public final class TagData {
    private final List<TagList> list;
    private final UserTag user_tag;

    public TagData(List<TagList> list, UserTag userTag) {
        C7234l.m30617e(list, "list");
        this.list = list;
        this.user_tag = userTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TagData copy$default(TagData tagData, List list, UserTag userTag, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tagData.list;
        }
        if ((i & 2) != 0) {
            userTag = tagData.user_tag;
        }
        return tagData.copy(list, userTag);
    }

    public final List<TagList> component1() {
        return this.list;
    }

    public final UserTag component2() {
        return this.user_tag;
    }

    public final TagData copy(List<TagList> list, UserTag userTag) {
        C7234l.m30617e(list, "list");
        return new TagData(list, userTag);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagData)) {
            return false;
        }
        TagData tagData = (TagData) obj;
        return C7234l.m30613a(this.list, tagData.list) && C7234l.m30613a(this.user_tag, tagData.user_tag);
    }

    public final List<TagList> getList() {
        return this.list;
    }

    public final UserTag getUser_tag() {
        return this.user_tag;
    }

    public int hashCode() {
        int hashCode = this.list.hashCode() * 31;
        UserTag userTag = this.user_tag;
        return hashCode + (userTag == null ? 0 : userTag.hashCode());
    }

    public String toString() {
        return "TagData(list=" + this.list + ", user_tag=" + this.user_tag + ')';
    }
}
