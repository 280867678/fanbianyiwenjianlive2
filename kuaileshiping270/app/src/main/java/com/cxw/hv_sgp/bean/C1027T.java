package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* renamed from: com.cxw.hv_sgp.bean.T */
/* loaded from: classes5.dex */
public final class C1027T {
    public final int date_number;
    public final String img_url;
    public final int library_id;
    public final String show_time;
    public final String subtitle;
    public final List<Tag> tags;
    public final String title;

    /* renamed from: com.cxw.hv_sgp.bean.T$Tag */
    /* loaded from: classes5.dex */
    public static final class Tag {
        public final int tag_id;
        public final String tag_title;

        public Tag(int i, String str) {
            C1907tw.OooO0o0(str, "tag_title");
            this.tag_id = i;
            this.tag_title = str;
        }

        public static /* synthetic */ Tag copy$default(Tag tag, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tag.tag_id;
            }
            if ((i2 & 2) != 0) {
                str = tag.tag_title;
            }
            return tag.copy(i, str);
        }

        public final int component1() {
            return this.tag_id;
        }

        public final String component2() {
            return this.tag_title;
        }

        public final Tag copy(int i, String str) {
            C1907tw.OooO0o0(str, "tag_title");
            return new Tag(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) obj;
            return this.tag_id == tag.tag_id && C1907tw.OooO00o(this.tag_title, tag.tag_title);
        }

        public final int getTag_id() {
            return this.tag_id;
        }

        public final String getTag_title() {
            return this.tag_title;
        }

        public int hashCode() {
            int i = this.tag_id * 31;
            String str = this.tag_title;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Tag(tag_id=" + this.tag_id + ", tag_title=" + this.tag_title + ")";
        }
    }

    public C1027T(int i, String str, int i2, String str2, String str3, List<Tag> list, String str4) {
        C1907tw.OooO0o0(str, "img_url");
        C1907tw.OooO0o0(str2, "show_time");
        C1907tw.OooO0o0(str3, "subtitle");
        C1907tw.OooO0o0(list, "tags");
        C1907tw.OooO0o0(str4, "title");
        this.date_number = i;
        this.img_url = str;
        this.library_id = i2;
        this.show_time = str2;
        this.subtitle = str3;
        this.tags = list;
        this.title = str4;
    }

    public static /* synthetic */ C1027T copy$default(C1027T t, int i, String str, int i2, String str2, String str3, List list, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = t.date_number;
        }
        if ((i3 & 2) != 0) {
            str = t.img_url;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            i2 = t.library_id;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            str2 = t.show_time;
        }
        String str6 = str2;
        if ((i3 & 16) != 0) {
            str3 = t.subtitle;
        }
        String str7 = str3;
        List<Tag> list2 = list;
        if ((i3 & 32) != 0) {
            list2 = t.tags;
        }
        List list3 = list2;
        if ((i3 & 64) != 0) {
            str4 = t.title;
        }
        return t.copy(i, str5, i4, str6, str7, list3, str4);
    }

    public final int component1() {
        return this.date_number;
    }

    public final String component2() {
        return this.img_url;
    }

    public final int component3() {
        return this.library_id;
    }

    public final String component4() {
        return this.show_time;
    }

    public final String component5() {
        return this.subtitle;
    }

    public final List<Tag> component6() {
        return this.tags;
    }

    public final String component7() {
        return this.title;
    }

    public final C1027T copy(int i, String str, int i2, String str2, String str3, List<Tag> list, String str4) {
        C1907tw.OooO0o0(str, "img_url");
        C1907tw.OooO0o0(str2, "show_time");
        C1907tw.OooO0o0(str3, "subtitle");
        C1907tw.OooO0o0(list, "tags");
        C1907tw.OooO0o0(str4, "title");
        return new C1027T(i, str, i2, str2, str3, list, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1027T)) {
            return false;
        }
        C1027T t = (C1027T) obj;
        return this.date_number == t.date_number && C1907tw.OooO00o(this.img_url, t.img_url) && this.library_id == t.library_id && C1907tw.OooO00o(this.show_time, t.show_time) && C1907tw.OooO00o(this.subtitle, t.subtitle) && C1907tw.OooO00o(this.tags, t.tags) && C1907tw.OooO00o(this.title, t.title);
    }

    public final int getDate_number() {
        return this.date_number;
    }

    public final String getImg_url() {
        return this.img_url;
    }

    public final int getLibrary_id() {
        return this.library_id;
    }

    public final String getShow_time() {
        return this.show_time;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i = this.date_number * 31;
        String str = this.img_url;
        int i2 = 0;
        int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.library_id) * 31;
        String str2 = this.show_time;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.subtitle;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<Tag> list = this.tags;
        int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        String str4 = this.title;
        if (str4 != null) {
            i2 = str4.hashCode();
        }
        return hashCode4 + i2;
    }

    public String toString() {
        return "T(date_number=" + this.date_number + ", img_url=" + this.img_url + ", library_id=" + this.library_id + ", show_time=" + this.show_time + ", subtitle=" + this.subtitle + ", tags=" + this.tags + ", title=" + this.title + ")";
    }
}
