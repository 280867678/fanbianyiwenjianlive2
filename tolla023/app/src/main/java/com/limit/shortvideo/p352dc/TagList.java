package com.limit.shortvideo.p352dc;

import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.shortvideo.dc.TagList */
/* loaded from: classes.dex */
public final class TagList {

    /* renamed from: id */
    private final String f25387id;
    private boolean isSelect;
    private final String title;

    public TagList(String str, String str2, boolean z) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "title");
        this.f25387id = str;
        this.title = str2;
        this.isSelect = z;
    }

    public static /* synthetic */ TagList copy$default(TagList tagList, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tagList.f25387id;
        }
        if ((i & 2) != 0) {
            str2 = tagList.title;
        }
        if ((i & 4) != 0) {
            z = tagList.isSelect;
        }
        return tagList.copy(str, str2, z);
    }

    public final String component1() {
        return this.f25387id;
    }

    public final String component2() {
        return this.title;
    }

    public final boolean component3() {
        return this.isSelect;
    }

    public final TagList copy(String str, String str2, boolean z) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "title");
        return new TagList(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagList)) {
            return false;
        }
        TagList tagList = (TagList) obj;
        return C7603l.m1984a(this.f25387id, tagList.f25387id) && C7603l.m1984a(this.title, tagList.title) && this.isSelect == tagList.isSelect;
    }

    public final String getId() {
        return this.f25387id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode = ((this.f25387id.hashCode() * 31) + this.title.hashCode()) * 31;
        boolean z = this.isSelect;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return hashCode + i;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public String toString() {
        return "TagList(id=" + this.f25387id + ", title=" + this.title + ", isSelect=" + this.isSelect + ')';
    }
}
