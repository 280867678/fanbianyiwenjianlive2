package com.cxw.hv_bl.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class PlayVideoEntity {
    public final Coverbase64 coverbase64;

    /* renamed from: id */
    public final int f220id;
    public final String tag;
    public final String title;
    public final String url;

    /* loaded from: classes3.dex */
    public static final class Coverbase64 {
        public final String type;
        public final String url;

        public Coverbase64(String str, String str2) {
            C1907tw.OooO0o0(str, "type");
            C1907tw.OooO0o0(str2, "url");
            this.type = str;
            this.url = str2;
        }

        public static /* synthetic */ Coverbase64 copy$default(Coverbase64 coverbase64, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = coverbase64.type;
            }
            if ((i & 2) != 0) {
                str2 = coverbase64.url;
            }
            return coverbase64.copy(str, str2);
        }

        public final String component1() {
            return this.type;
        }

        public final String component2() {
            return this.url;
        }

        public final Coverbase64 copy(String str, String str2) {
            C1907tw.OooO0o0(str, "type");
            C1907tw.OooO0o0(str2, "url");
            return new Coverbase64(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Coverbase64)) {
                return false;
            }
            Coverbase64 coverbase64 = (Coverbase64) obj;
            return C1907tw.OooO00o(this.type, coverbase64.type) && C1907tw.OooO00o(this.url, coverbase64.url);
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.type;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.url;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Coverbase64(type=" + this.type + ", url=" + this.url + ")";
        }
    }

    public PlayVideoEntity(Coverbase64 coverbase64, int i, String str, String str2, String str3) {
        C1907tw.OooO0o0(coverbase64, "coverbase64");
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "tag");
        C1907tw.OooO0o0(str3, "url");
        this.coverbase64 = coverbase64;
        this.f220id = i;
        this.title = str;
        this.tag = str2;
        this.url = str3;
    }

    public static /* synthetic */ PlayVideoEntity copy$default(PlayVideoEntity playVideoEntity, Coverbase64 coverbase64, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coverbase64 = playVideoEntity.coverbase64;
        }
        if ((i2 & 2) != 0) {
            i = playVideoEntity.f220id;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str = playVideoEntity.title;
        }
        String str4 = str;
        if ((i2 & 8) != 0) {
            str2 = playVideoEntity.tag;
        }
        String str5 = str2;
        if ((i2 & 16) != 0) {
            str3 = playVideoEntity.url;
        }
        return playVideoEntity.copy(coverbase64, i3, str4, str5, str3);
    }

    public final Coverbase64 component1() {
        return this.coverbase64;
    }

    public final int component2() {
        return this.f220id;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.tag;
    }

    public final String component5() {
        return this.url;
    }

    public final PlayVideoEntity copy(Coverbase64 coverbase64, int i, String str, String str2, String str3) {
        C1907tw.OooO0o0(coverbase64, "coverbase64");
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "tag");
        C1907tw.OooO0o0(str3, "url");
        return new PlayVideoEntity(coverbase64, i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayVideoEntity)) {
            return false;
        }
        PlayVideoEntity playVideoEntity = (PlayVideoEntity) obj;
        return C1907tw.OooO00o(this.coverbase64, playVideoEntity.coverbase64) && this.f220id == playVideoEntity.f220id && C1907tw.OooO00o(this.title, playVideoEntity.title) && C1907tw.OooO00o(this.tag, playVideoEntity.tag) && C1907tw.OooO00o(this.url, playVideoEntity.url);
    }

    public final Coverbase64 getCoverbase64() {
        return this.coverbase64;
    }

    public final int getId() {
        return this.f220id;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        Coverbase64 coverbase64 = this.coverbase64;
        int i = 0;
        int hashCode = (((coverbase64 != null ? coverbase64.hashCode() : 0) * 31) + this.f220id) * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.tag;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.url;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "PlayVideoEntity(coverbase64=" + this.coverbase64 + ", id=" + this.f220id + ", title=" + this.title + ", tag=" + this.tag + ", url=" + this.url + ")";
    }
}
