package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class Title {

    /* renamed from: id */
    public final int f326id;
    public final boolean showMore;
    public final String title;

    public Title(int i, String str, boolean z) {
        C1907tw.OooO0o0(str, "title");
        this.f326id = i;
        this.title = str;
        this.showMore = z;
    }

    public static /* synthetic */ Title copy$default(Title title, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = title.f326id;
        }
        if ((i2 & 2) != 0) {
            str = title.title;
        }
        if ((i2 & 4) != 0) {
            z = title.showMore;
        }
        return title.copy(i, str, z);
    }

    public final int component1() {
        return this.f326id;
    }

    public final String component2() {
        return this.title;
    }

    public final boolean component3() {
        return this.showMore;
    }

    public final Title copy(int i, String str, boolean z) {
        C1907tw.OooO0o0(str, "title");
        return new Title(i, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Title)) {
            return false;
        }
        Title title = (Title) obj;
        return this.f326id == title.f326id && C1907tw.OooO00o(this.title, title.title) && this.showMore == title.showMore;
    }

    public final int getId() {
        return this.f326id;
    }

    public final boolean getShowMore() {
        return this.showMore;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i = this.f326id * 31;
        String str = this.title;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.showMore;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        return hashCode + i2;
    }

    public String toString() {
        return "Title(id=" + this.f326id + ", title=" + this.title + ", showMore=" + this.showMore + ")";
    }
}
