package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class NovelSection implements oOO0O0O {
    public String desc;
    public String filepath;
    public String name;
    public String title;

    public NovelSection() {
        this(null, null, null, null, 15, null);
    }

    public NovelSection(String str, String str2, String str3, String str4) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "desc");
        C1907tw.OooO0o0(str4, "filepath");
        this.name = str;
        this.title = str2;
        this.desc = str3;
        this.filepath = str4;
    }

    public static /* synthetic */ NovelSection copy$default(NovelSection novelSection, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = novelSection.name;
        }
        if ((i & 2) != 0) {
            str2 = novelSection.title;
        }
        if ((i & 4) != 0) {
            str3 = novelSection.desc;
        }
        if ((i & 8) != 0) {
            str4 = novelSection.filepath;
        }
        return novelSection.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.filepath;
    }

    public final NovelSection copy(String str, String str2, String str3, String str4) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "desc");
        C1907tw.OooO0o0(str4, "filepath");
        return new NovelSection(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelSection)) {
            return false;
        }
        NovelSection novelSection = (NovelSection) obj;
        return C1907tw.OooO00o(this.name, novelSection.name) && C1907tw.OooO00o(this.title, novelSection.title) && C1907tw.OooO00o(this.desc, novelSection.desc) && C1907tw.OooO00o(this.filepath, novelSection.filepath);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getFilepath() {
        return this.filepath;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.name;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.desc;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.filepath;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.name);
    }

    public final void setDesc(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.desc = str;
    }

    public final void setFilepath(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.filepath = str;
    }

    public final void setName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.name = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "NovelSection(name=" + this.name + ", title=" + this.title + ", desc=" + this.desc + ", filepath=" + this.filepath + ")";
    }

    public /* synthetic */ NovelSection(String str, String str2, String str3, String str4, int i, C1728ow owVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }
}
