package com.hex.wanshiwu.v2.nidongde.yumi.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YuMiTag.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiTag */
/* loaded from: classes2.dex */
public final class YuMiTag {
    @NotNull
    public final String itemcount;
    @NotNull
    public final String tagid;
    @NotNull
    public final String tagname;
    @NotNull
    public final String tagtype;

    public YuMiTag(@NotNull String itemcount, @NotNull String tagid, @NotNull String tagname, @NotNull String tagtype) {
        Intrinsics.m3923c(itemcount, "itemcount");
        Intrinsics.m3923c(tagid, "tagid");
        Intrinsics.m3923c(tagname, "tagname");
        Intrinsics.m3923c(tagtype, "tagtype");
        this.itemcount = itemcount;
        this.tagid = tagid;
        this.tagname = tagname;
        this.tagtype = tagtype;
    }

    public static /* synthetic */ YuMiTag copy$default(YuMiTag yuMiTag, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yuMiTag.itemcount;
        }
        if ((i & 2) != 0) {
            str2 = yuMiTag.tagid;
        }
        if ((i & 4) != 0) {
            str3 = yuMiTag.tagname;
        }
        if ((i & 8) != 0) {
            str4 = yuMiTag.tagtype;
        }
        return yuMiTag.copy(str, str2, str3, str4);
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
    public final YuMiTag copy(@NotNull String itemcount, @NotNull String tagid, @NotNull String tagname, @NotNull String tagtype) {
        Intrinsics.m3923c(itemcount, "itemcount");
        Intrinsics.m3923c(tagid, "tagid");
        Intrinsics.m3923c(tagname, "tagname");
        Intrinsics.m3923c(tagtype, "tagtype");
        return new YuMiTag(itemcount, tagid, tagname, tagtype);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YuMiTag)) {
            return false;
        }
        YuMiTag yuMiTag = (YuMiTag) obj;
        return Intrinsics.m3933a((Object) this.itemcount, (Object) yuMiTag.itemcount) && Intrinsics.m3933a((Object) this.tagid, (Object) yuMiTag.tagid) && Intrinsics.m3933a((Object) this.tagname, (Object) yuMiTag.tagname) && Intrinsics.m3933a((Object) this.tagtype, (Object) yuMiTag.tagtype);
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
        return "YuMiTag(itemcount=" + this.itemcount + ", tagid=" + this.tagid + ", tagname=" + this.tagname + ", tagtype=" + this.tagtype + ')';
    }
}
