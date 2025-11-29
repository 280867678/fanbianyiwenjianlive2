package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class Comic {
    public final String cover_path;

    /* renamed from: id */
    public final int f757id;
    public final int max_chapter;
    public final String name;
    public final int pages;
    public final String series_stamp;

    public Comic(int i, String str, String str2, String str3, int i2, int i3) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "series_stamp");
        C1907tw.OooO0o0(str3, "cover_path");
        this.f757id = i;
        this.name = str;
        this.series_stamp = str2;
        this.cover_path = str3;
        this.pages = i2;
        this.max_chapter = i3;
    }

    public static /* synthetic */ Comic copy$default(Comic comic, int i, String str, String str2, String str3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = comic.f757id;
        }
        if ((i4 & 2) != 0) {
            str = comic.name;
        }
        String str4 = str;
        if ((i4 & 4) != 0) {
            str2 = comic.series_stamp;
        }
        String str5 = str2;
        if ((i4 & 8) != 0) {
            str3 = comic.cover_path;
        }
        String str6 = str3;
        if ((i4 & 16) != 0) {
            i2 = comic.pages;
        }
        int i5 = i2;
        if ((i4 & 32) != 0) {
            i3 = comic.max_chapter;
        }
        return comic.copy(i, str4, str5, str6, i5, i3);
    }

    public final int component1() {
        return this.f757id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.series_stamp;
    }

    public final String component4() {
        return this.cover_path;
    }

    public final int component5() {
        return this.pages;
    }

    public final int component6() {
        return this.max_chapter;
    }

    public final Comic copy(int i, String str, String str2, String str3, int i2, int i3) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "series_stamp");
        C1907tw.OooO0o0(str3, "cover_path");
        return new Comic(i, str, str2, str3, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Comic)) {
            return false;
        }
        Comic comic = (Comic) obj;
        return this.f757id == comic.f757id && C1907tw.OooO00o(this.name, comic.name) && C1907tw.OooO00o(this.series_stamp, comic.series_stamp) && C1907tw.OooO00o(this.cover_path, comic.cover_path) && this.pages == comic.pages && this.max_chapter == comic.max_chapter;
    }

    public final String getCover_path() {
        return this.cover_path;
    }

    public final int getId() {
        return this.f757id;
    }

    public final int getMax_chapter() {
        return this.max_chapter;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPages() {
        return this.pages;
    }

    public final String getSeries_stamp() {
        return this.series_stamp;
    }

    public int hashCode() {
        int i = this.f757id * 31;
        String str = this.name;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.series_stamp;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.cover_path;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return ((((hashCode2 + i2) * 31) + this.pages) * 31) + this.max_chapter;
    }

    public String toString() {
        return "Comic(id=" + this.f757id + ", name=" + this.name + ", series_stamp=" + this.series_stamp + ", cover_path=" + this.cover_path + ", pages=" + this.pages + ", max_chapter=" + this.max_chapter + ")";
    }
}
