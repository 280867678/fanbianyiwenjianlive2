package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: Tag.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.Tag */
/* loaded from: classes.dex */
public final class Tag {
    private final String itemcount;
    private final String tagid;
    private final String tagname;
    private final String tagtype;

    public Tag(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "itemcount", str2, "tagid", str3, "tagname", str4, "tagtype");
        this.itemcount = str;
        this.tagid = str2;
        this.tagname = str3;
        this.tagtype = str4;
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

    public final String component1() {
        return this.itemcount;
    }

    public final String component2() {
        return this.tagid;
    }

    public final String component3() {
        return this.tagname;
    }

    public final String component4() {
        return this.tagtype;
    }

    public final Tag copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "itemcount");
        C5964j.m2153e(str2, "tagid");
        C5964j.m2153e(str3, "tagname");
        C5964j.m2153e(str4, "tagtype");
        return new Tag(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return C5964j.m2157a(this.itemcount, tag.itemcount) && C5964j.m2157a(this.tagid, tag.tagid) && C5964j.m2157a(this.tagname, tag.tagname) && C5964j.m2157a(this.tagtype, tag.tagtype);
    }

    public final String getItemcount() {
        return this.itemcount;
    }

    public final String getTagid() {
        return this.tagid;
    }

    public final String getTagname() {
        return this.tagname;
    }

    public final String getTagtype() {
        return this.tagtype;
    }

    public int hashCode() {
        return this.tagtype.hashCode() + outline.m3647S(this.tagname, outline.m3647S(this.tagid, this.itemcount.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Tag(itemcount=");
        T.append(this.itemcount);
        T.append(", tagid=");
        T.append(this.tagid);
        T.append(", tagname=");
        T.append(this.tagname);
        T.append(", tagtype=");
        return outline.m3654L(T, this.tagtype, ')');
    }
}
