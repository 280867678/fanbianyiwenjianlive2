package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class FindSection implements oOO0O0O {

    /* renamed from: id */
    public int f930id;
    public String name;
    public String thumb;
    public String title;

    public FindSection() {
        this(null, null, null, 0, 15, null);
    }

    public FindSection(String str, String str2, String str3, int i) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "name");
        C1907tw.OooO0o0(str3, "thumb");
        this.title = str;
        this.name = str2;
        this.thumb = str3;
        this.f930id = i;
    }

    public static /* synthetic */ FindSection copy$default(FindSection findSection, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = findSection.title;
        }
        if ((i2 & 2) != 0) {
            str2 = findSection.name;
        }
        if ((i2 & 4) != 0) {
            str3 = findSection.thumb;
        }
        if ((i2 & 8) != 0) {
            i = findSection.f930id;
        }
        return findSection.copy(str, str2, str3, i);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.thumb;
    }

    public final int component4() {
        return this.f930id;
    }

    public final FindSection copy(String str, String str2, String str3, int i) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "name");
        C1907tw.OooO0o0(str3, "thumb");
        return new FindSection(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FindSection)) {
            return false;
        }
        FindSection findSection = (FindSection) obj;
        return C1907tw.OooO00o(this.title, findSection.title) && C1907tw.OooO00o(this.name, findSection.name) && C1907tw.OooO00o(this.thumb, findSection.thumb) && this.f930id == findSection.f930id;
    }

    public final int getId() {
        return this.f930id;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getName() {
        return this.name;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.name;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.thumb;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode2 + i) * 31) + this.f930id;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public final void setId(int i) {
        this.f930id = i;
    }

    public final void setName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.name = str;
    }

    public final void setThumb(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.thumb = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "FindSection(title=" + this.title + ", name=" + this.name + ", thumb=" + this.thumb + ", id=" + this.f930id + ")";
    }

    public /* synthetic */ FindSection(String str, String str2, String str3, int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0 : i);
    }
}
