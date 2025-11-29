package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class ComicSection implements oOO0O0O {
    public String cover;
    public String end;

    /* renamed from: id */
    public int f758id;
    public String name;
    public int num;
    public int pages;
    public String title;

    public ComicSection() {
        this(null, 0, null, null, 0, 0, null, 127, null);
    }

    public ComicSection(String str, int i, String str2, String str3, int i2, int i3, String str4) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "name");
        C1907tw.OooO0o0(str3, "end");
        C1907tw.OooO0o0(str4, "cover");
        this.title = str;
        this.f758id = i;
        this.name = str2;
        this.end = str3;
        this.pages = i2;
        this.num = i3;
        this.cover = str4;
    }

    public static /* synthetic */ ComicSection copy$default(ComicSection comicSection, String str, int i, String str2, String str3, int i2, int i3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = comicSection.title;
        }
        if ((i4 & 2) != 0) {
            i = comicSection.f758id;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            str2 = comicSection.name;
        }
        String str5 = str2;
        if ((i4 & 8) != 0) {
            str3 = comicSection.end;
        }
        String str6 = str3;
        if ((i4 & 16) != 0) {
            i2 = comicSection.pages;
        }
        int i6 = i2;
        if ((i4 & 32) != 0) {
            i3 = comicSection.num;
        }
        int i7 = i3;
        if ((i4 & 64) != 0) {
            str4 = comicSection.cover;
        }
        return comicSection.copy(str, i5, str5, str6, i6, i7, str4);
    }

    public final String component1() {
        return this.title;
    }

    public final int component2() {
        return this.f758id;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.end;
    }

    public final int component5() {
        return this.pages;
    }

    public final int component6() {
        return this.num;
    }

    public final String component7() {
        return this.cover;
    }

    public final ComicSection copy(String str, int i, String str2, String str3, int i2, int i3, String str4) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "name");
        C1907tw.OooO0o0(str3, "end");
        C1907tw.OooO0o0(str4, "cover");
        return new ComicSection(str, i, str2, str3, i2, i3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComicSection)) {
            return false;
        }
        ComicSection comicSection = (ComicSection) obj;
        return C1907tw.OooO00o(this.title, comicSection.title) && this.f758id == comicSection.f758id && C1907tw.OooO00o(this.name, comicSection.name) && C1907tw.OooO00o(this.end, comicSection.end) && this.pages == comicSection.pages && this.num == comicSection.num && C1907tw.OooO00o(this.cover, comicSection.cover);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getEnd() {
        return this.end;
    }

    public final int getId() {
        return this.f758id;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getName() {
        return this.name;
    }

    public final int getNum() {
        return this.num;
    }

    public final int getPages() {
        return this.pages;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f758id) * 31;
        String str2 = this.name;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.end;
        int hashCode3 = (((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.pages) * 31) + this.num) * 31;
        String str4 = this.cover;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public final void setCover(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.cover = str;
    }

    public final void setEnd(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.end = str;
    }

    public final void setId(int i) {
        this.f758id = i;
    }

    public final void setName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.name = str;
    }

    public final void setNum(int i) {
        this.num = i;
    }

    public final void setPages(int i) {
        this.pages = i;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "ComicSection(title=" + this.title + ", id=" + this.f758id + ", name=" + this.name + ", end=" + this.end + ", pages=" + this.pages + ", num=" + this.num + ", cover=" + this.cover + ")";
    }

    public /* synthetic */ ComicSection(String str, int i, String str2, String str3, int i2, int i3, String str4, int i4, C1728ow owVar) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? "Y" : str3, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) == 0 ? i3 : 0, (i4 & 64) != 0 ? "" : str4);
    }
}
