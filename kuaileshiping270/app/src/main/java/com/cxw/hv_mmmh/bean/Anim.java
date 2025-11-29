package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class Anim {
    public final String avkey;
    public final String coverpath;
    public final String duration;

    /* renamed from: id */
    public final int f754id;
    public final String name;
    public final String thumbpath;
    public final int view_count;

    public Anim(int i, String str, String str2, String str3, String str4, String str5, int i2) {
        C1907tw.OooO0o0(str, "avkey");
        C1907tw.OooO0o0(str2, "thumbpath");
        C1907tw.OooO0o0(str3, "coverpath");
        C1907tw.OooO0o0(str4, ScriptTagPayloadReader.KEY_DURATION);
        C1907tw.OooO0o0(str5, "name");
        this.f754id = i;
        this.avkey = str;
        this.thumbpath = str2;
        this.coverpath = str3;
        this.duration = str4;
        this.name = str5;
        this.view_count = i2;
    }

    public static /* synthetic */ Anim copy$default(Anim anim, int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = anim.f754id;
        }
        if ((i3 & 2) != 0) {
            str = anim.avkey;
        }
        String str6 = str;
        if ((i3 & 4) != 0) {
            str2 = anim.thumbpath;
        }
        String str7 = str2;
        if ((i3 & 8) != 0) {
            str3 = anim.coverpath;
        }
        String str8 = str3;
        if ((i3 & 16) != 0) {
            str4 = anim.duration;
        }
        String str9 = str4;
        if ((i3 & 32) != 0) {
            str5 = anim.name;
        }
        String str10 = str5;
        if ((i3 & 64) != 0) {
            i2 = anim.view_count;
        }
        return anim.copy(i, str6, str7, str8, str9, str10, i2);
    }

    public final int component1() {
        return this.f754id;
    }

    public final String component2() {
        return this.avkey;
    }

    public final String component3() {
        return this.thumbpath;
    }

    public final String component4() {
        return this.coverpath;
    }

    public final String component5() {
        return this.duration;
    }

    public final String component6() {
        return this.name;
    }

    public final int component7() {
        return this.view_count;
    }

    public final Anim copy(int i, String str, String str2, String str3, String str4, String str5, int i2) {
        C1907tw.OooO0o0(str, "avkey");
        C1907tw.OooO0o0(str2, "thumbpath");
        C1907tw.OooO0o0(str3, "coverpath");
        C1907tw.OooO0o0(str4, ScriptTagPayloadReader.KEY_DURATION);
        C1907tw.OooO0o0(str5, "name");
        return new Anim(i, str, str2, str3, str4, str5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Anim)) {
            return false;
        }
        Anim anim = (Anim) obj;
        return this.f754id == anim.f754id && C1907tw.OooO00o(this.avkey, anim.avkey) && C1907tw.OooO00o(this.thumbpath, anim.thumbpath) && C1907tw.OooO00o(this.coverpath, anim.coverpath) && C1907tw.OooO00o(this.duration, anim.duration) && C1907tw.OooO00o(this.name, anim.name) && this.view_count == anim.view_count;
    }

    public final String getAvkey() {
        return this.avkey;
    }

    public final String getCoverpath() {
        return this.coverpath;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final int getId() {
        return this.f754id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getThumbpath() {
        return this.thumbpath;
    }

    public final int getView_count() {
        return this.view_count;
    }

    public int hashCode() {
        int i = this.f754id * 31;
        String str = this.avkey;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.thumbpath;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.coverpath;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.duration;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.name;
        if (str5 != null) {
            i2 = str5.hashCode();
        }
        return ((hashCode4 + i2) * 31) + this.view_count;
    }

    public String toString() {
        return "Anim(id=" + this.f754id + ", avkey=" + this.avkey + ", thumbpath=" + this.thumbpath + ", coverpath=" + this.coverpath + ", duration=" + this.duration + ", name=" + this.name + ", view_count=" + this.view_count + ")";
    }
}
