package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Tag.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.Tag */
/* loaded from: classes2.dex */
public final class Tag {
    @NotNull
    public final String itemcount;
    @NotNull
    public final String tagid;
    @NotNull
    public final String tagname;
    @NotNull
    public final String tagtype;

    public Tag(@NotNull String itemcount, @NotNull String tagid, @NotNull String tagname, @NotNull String tagtype) {
        Intrinsics.m3923c(itemcount, "itemcount");
        Intrinsics.m3923c(tagid, "tagid");
        Intrinsics.m3923c(tagname, "tagname");
        Intrinsics.m3923c(tagtype, "tagtype");
        this.itemcount = itemcount;
        this.tagid = tagid;
        this.tagname = tagname;
        this.tagtype = tagtype;
    }

    public static /* synthetic */ Tag copy$default(Tag tag, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tag.itemcount;
        }
        if ((i & 2) != 0) {
            str2 = tag.tagid;
        }
        if ((i & 4) != 0) {
            str3 = tag.tagname;
        }
        if ((i & 8) != 0) {
            str4 = tag.tagtype;
        }
        return tag.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.itemcount;
    }

    @NotNull
    public final String component2() {
        return this.tagid;
    }

    @NotNull
    public final String component3() {
        return this.tagname;
    }

    @NotNull
    public final String component4() {
        return this.tagtype;
    }

    @NotNull
    public final Tag copy(@NotNull String itemcount, @NotNull String tagid, @NotNull String tagname, @NotNull String tagtype) {
        Intrinsics.m3923c(itemcount, "itemcount");
        Intrinsics.m3923c(tagid, "tagid");
        Intrinsics.m3923c(tagname, "tagname");
        Intrinsics.m3923c(tagtype, "tagtype");
        return new Tag(itemcount, tagid, tagname, tagtype);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return Intrinsics.m3933a((Object) this.itemcount, (Object) tag.itemcount) && Intrinsics.m3933a((Object) this.tagid, (Object) tag.tagid) && Intrinsics.m3933a((Object) this.tagname, (Object) tag.tagname) && Intrinsics.m3933a((Object) this.tagtype, (Object) tag.tagtype);
    }

    @NotNull
    public final String getItemcount() {
        return this.itemcount;
    }

    @NotNull
    public final String getTagid() {
        return this.tagid;
    }

    @NotNull
    public final String getTagname() {
        return this.tagname;
    }

    @NotNull
    public final String getTagtype() {
        return this.tagtype;
    }

    public int hashCode() {
        return (((((this.itemcount.hashCode() * 31) + this.tagid.hashCode()) * 31) + this.tagname.hashCode()) * 31) + this.tagtype.hashCode();
    }

    @NotNull
    public String toString() {
        return "Tag(itemcount=" + this.itemcount + ", tagid=" + this.tagid + ", tagname=" + this.tagname + ", tagtype=" + this.tagtype + ')';
    }
}
