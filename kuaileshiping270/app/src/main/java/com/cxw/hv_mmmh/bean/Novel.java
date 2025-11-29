package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class Novel {
    public final String desc;
    public final String filepath;
    public final String filepath_epub;
    public final String filepath_tw;
    public final String filepath_tw_epub;

    /* renamed from: id */
    public final int f759id;
    public final String opened_at;
    public final List<String> tag;
    public final String title;
    public final int type;
    public final String updated_at;
    public final int view_count;

    public Novel(String str, String str2, String str3, String str4, String str5, int i, String str6, List<String> list, String str7, int i2, String str8, int i3) {
        C1907tw.OooO0o0(str, "desc");
        C1907tw.OooO0o0(str2, "filepath");
        C1907tw.OooO0o0(str3, "filepath_tw");
        C1907tw.OooO0o0(str4, "filepath_epub");
        C1907tw.OooO0o0(str5, "filepath_tw_epub");
        C1907tw.OooO0o0(str6, "opened_at");
        C1907tw.OooO0o0(list, "tag");
        C1907tw.OooO0o0(str7, "title");
        C1907tw.OooO0o0(str8, "updated_at");
        this.desc = str;
        this.filepath = str2;
        this.filepath_tw = str3;
        this.filepath_epub = str4;
        this.filepath_tw_epub = str5;
        this.f759id = i;
        this.opened_at = str6;
        this.tag = list;
        this.title = str7;
        this.type = i2;
        this.updated_at = str8;
        this.view_count = i3;
    }

    public final String component1() {
        return this.desc;
    }

    public final int component10() {
        return this.type;
    }

    public final String component11() {
        return this.updated_at;
    }

    public final int component12() {
        return this.view_count;
    }

    public final String component2() {
        return this.filepath;
    }

    public final String component3() {
        return this.filepath_tw;
    }

    public final String component4() {
        return this.filepath_epub;
    }

    public final String component5() {
        return this.filepath_tw_epub;
    }

    public final int component6() {
        return this.f759id;
    }

    public final String component7() {
        return this.opened_at;
    }

    public final List<String> component8() {
        return this.tag;
    }

    public final String component9() {
        return this.title;
    }

    public final Novel copy(String str, String str2, String str3, String str4, String str5, int i, String str6, List<String> list, String str7, int i2, String str8, int i3) {
        C1907tw.OooO0o0(str, "desc");
        C1907tw.OooO0o0(str2, "filepath");
        C1907tw.OooO0o0(str3, "filepath_tw");
        C1907tw.OooO0o0(str4, "filepath_epub");
        C1907tw.OooO0o0(str5, "filepath_tw_epub");
        C1907tw.OooO0o0(str6, "opened_at");
        C1907tw.OooO0o0(list, "tag");
        C1907tw.OooO0o0(str7, "title");
        C1907tw.OooO0o0(str8, "updated_at");
        return new Novel(str, str2, str3, str4, str5, i, str6, list, str7, i2, str8, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Novel)) {
            return false;
        }
        Novel novel = (Novel) obj;
        return C1907tw.OooO00o(this.desc, novel.desc) && C1907tw.OooO00o(this.filepath, novel.filepath) && C1907tw.OooO00o(this.filepath_tw, novel.filepath_tw) && C1907tw.OooO00o(this.filepath_epub, novel.filepath_epub) && C1907tw.OooO00o(this.filepath_tw_epub, novel.filepath_tw_epub) && this.f759id == novel.f759id && C1907tw.OooO00o(this.opened_at, novel.opened_at) && C1907tw.OooO00o(this.tag, novel.tag) && C1907tw.OooO00o(this.title, novel.title) && this.type == novel.type && C1907tw.OooO00o(this.updated_at, novel.updated_at) && this.view_count == novel.view_count;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getFilepath() {
        return this.filepath;
    }

    public final String getFilepath_epub() {
        return this.filepath_epub;
    }

    public final String getFilepath_tw() {
        return this.filepath_tw;
    }

    public final String getFilepath_tw_epub() {
        return this.filepath_tw_epub;
    }

    public final int getId() {
        return this.f759id;
    }

    public final String getOpened_at() {
        return this.opened_at;
    }

    public final List<String> getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final int getView_count() {
        return this.view_count;
    }

    public int hashCode() {
        String str = this.desc;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.filepath;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.filepath_tw;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.filepath_epub;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.filepath_tw_epub;
        int hashCode5 = (((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f759id) * 31;
        String str6 = this.opened_at;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        List<String> list = this.tag;
        int hashCode7 = (hashCode6 + (list != null ? list.hashCode() : 0)) * 31;
        String str7 = this.title;
        int hashCode8 = (((hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.type) * 31;
        String str8 = this.updated_at;
        if (str8 != null) {
            i = str8.hashCode();
        }
        return ((hashCode8 + i) * 31) + this.view_count;
    }

    public String toString() {
        return "Novel(desc=" + this.desc + ", filepath=" + this.filepath + ", filepath_tw=" + this.filepath_tw + ", filepath_epub=" + this.filepath_epub + ", filepath_tw_epub=" + this.filepath_tw_epub + ", id=" + this.f759id + ", opened_at=" + this.opened_at + ", tag=" + this.tag + ", title=" + this.title + ", type=" + this.type + ", updated_at=" + this.updated_at + ", view_count=" + this.view_count + ")";
    }
}
