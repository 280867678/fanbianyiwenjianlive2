package com.cxw.hv_xj.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class BaseSection implements oOO0O0O {
    public String cover;
    public String name;
    public String spid;
    public String time;
    public String title;
    public String vodid;

    public BaseSection() {
        this(null, null, null, null, null, null, 63, null);
    }

    public BaseSection(String str, String str2, String str3, String str4, String str5, String str6) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "spid");
        C1907tw.OooO0o0(str3, "vodid");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "cover");
        C1907tw.OooO0o0(str6, "time");
        this.name = str;
        this.spid = str2;
        this.vodid = str3;
        this.title = str4;
        this.cover = str5;
        this.time = str6;
    }

    public static /* synthetic */ BaseSection copy$default(BaseSection baseSection, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = baseSection.name;
        }
        if ((i & 2) != 0) {
            str2 = baseSection.spid;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = baseSection.vodid;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = baseSection.title;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = baseSection.cover;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = baseSection.time;
        }
        return baseSection.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.spid;
    }

    public final String component3() {
        return this.vodid;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.cover;
    }

    public final String component6() {
        return this.time;
    }

    public final BaseSection copy(String str, String str2, String str3, String str4, String str5, String str6) {
        C1907tw.OooO0o0(str, "name");
        C1907tw.OooO0o0(str2, "spid");
        C1907tw.OooO0o0(str3, "vodid");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "cover");
        C1907tw.OooO0o0(str6, "time");
        return new BaseSection(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseSection)) {
            return false;
        }
        BaseSection baseSection = (BaseSection) obj;
        return C1907tw.OooO00o(this.name, baseSection.name) && C1907tw.OooO00o(this.spid, baseSection.spid) && C1907tw.OooO00o(this.vodid, baseSection.vodid) && C1907tw.OooO00o(this.title, baseSection.title) && C1907tw.OooO00o(this.cover, baseSection.cover) && C1907tw.OooO00o(this.time, baseSection.time);
    }

    public final String getCover() {
        return this.cover;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getName() {
        return this.name;
    }

    public final String getSpid() {
        return this.spid;
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVodid() {
        return this.vodid;
    }

    public int hashCode() {
        String str = this.name;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.spid;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.vodid;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.title;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.cover;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.time;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return hashCode5 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.name);
    }

    public final void setCover(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.cover = str;
    }

    public final void setName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.name = str;
    }

    public final void setSpid(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.spid = str;
    }

    public final void setTime(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.time = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public final void setVodid(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.vodid = str;
    }

    public String toString() {
        return "BaseSection(name=" + this.name + ", spid=" + this.spid + ", vodid=" + this.vodid + ", title=" + this.title + ", cover=" + this.cover + ", time=" + this.time + ")";
    }

    public /* synthetic */ BaseSection(String str, String str2, String str3, String str4, String str5, String str6, int i, C1728ow owVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }
}
