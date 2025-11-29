package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class AnimSection implements oOO0O0O {
    public String avkey;
    public String cover;
    public String duration;
    public String name;
    public String thumb;
    public String title;

    public AnimSection() {
        this(null, null, null, null, null, null, 63, null);
    }

    public AnimSection(String str, String str2, String str3, String str4, String str5, String str6) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "avkey");
        C1907tw.OooO0o0(str3, "name");
        C1907tw.OooO0o0(str4, ScriptTagPayloadReader.KEY_DURATION);
        C1907tw.OooO0o0(str5, "cover");
        C1907tw.OooO0o0(str6, "thumb");
        this.title = str;
        this.avkey = str2;
        this.name = str3;
        this.duration = str4;
        this.cover = str5;
        this.thumb = str6;
    }

    public static /* synthetic */ AnimSection copy$default(AnimSection animSection, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = animSection.title;
        }
        if ((i & 2) != 0) {
            str2 = animSection.avkey;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = animSection.name;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = animSection.duration;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = animSection.cover;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = animSection.thumb;
        }
        return animSection.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.avkey;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.duration;
    }

    public final String component5() {
        return this.cover;
    }

    public final String component6() {
        return this.thumb;
    }

    public final AnimSection copy(String str, String str2, String str3, String str4, String str5, String str6) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "avkey");
        C1907tw.OooO0o0(str3, "name");
        C1907tw.OooO0o0(str4, ScriptTagPayloadReader.KEY_DURATION);
        C1907tw.OooO0o0(str5, "cover");
        C1907tw.OooO0o0(str6, "thumb");
        return new AnimSection(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimSection)) {
            return false;
        }
        AnimSection animSection = (AnimSection) obj;
        return C1907tw.OooO00o(this.title, animSection.title) && C1907tw.OooO00o(this.avkey, animSection.avkey) && C1907tw.OooO00o(this.name, animSection.name) && C1907tw.OooO00o(this.duration, animSection.duration) && C1907tw.OooO00o(this.cover, animSection.cover) && C1907tw.OooO00o(this.thumb, animSection.thumb);
    }

    public final String getAvkey() {
        return this.avkey;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDuration() {
        return this.duration;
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
        String str2 = this.avkey;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.name;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.duration;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.cover;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.thumb;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return hashCode5 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public final void setAvkey(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.avkey = str;
    }

    public final void setCover(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.cover = str;
    }

    public final void setDuration(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.duration = str;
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
        return "AnimSection(title=" + this.title + ", avkey=" + this.avkey + ", name=" + this.name + ", duration=" + this.duration + ", cover=" + this.cover + ", thumb=" + this.thumb + ")";
    }

    public /* synthetic */ AnimSection(String str, String str2, String str3, String str4, String str5, String str6, int i, C1728ow owVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }
}
