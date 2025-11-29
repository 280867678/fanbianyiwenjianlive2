package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class HomeRecSection implements oOO0O0O {
    public int stationId;
    public String stationName;
    public String thumb;
    public String title;
    public int videoId;

    public HomeRecSection() {
        this(0, null, null, null, 0, 31, null);
    }

    public HomeRecSection(int i, String str, String str2, String str3, int i2) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "thumb");
        C1907tw.OooO0o0(str3, "title");
        this.stationId = i;
        this.stationName = str;
        this.thumb = str2;
        this.title = str3;
        this.videoId = i2;
    }

    public static /* synthetic */ HomeRecSection copy$default(HomeRecSection homeRecSection, int i, String str, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = homeRecSection.stationId;
        }
        if ((i3 & 2) != 0) {
            str = homeRecSection.stationName;
        }
        String str4 = str;
        if ((i3 & 4) != 0) {
            str2 = homeRecSection.thumb;
        }
        String str5 = str2;
        if ((i3 & 8) != 0) {
            str3 = homeRecSection.title;
        }
        String str6 = str3;
        if ((i3 & 16) != 0) {
            i2 = homeRecSection.videoId;
        }
        return homeRecSection.copy(i, str4, str5, str6, i2);
    }

    public final int component1() {
        return this.stationId;
    }

    public final String component2() {
        return this.stationName;
    }

    public final String component3() {
        return this.thumb;
    }

    public final String component4() {
        return this.title;
    }

    public final int component5() {
        return this.videoId;
    }

    public final HomeRecSection copy(int i, String str, String str2, String str3, int i2) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "thumb");
        C1907tw.OooO0o0(str3, "title");
        return new HomeRecSection(i, str, str2, str3, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeRecSection)) {
            return false;
        }
        HomeRecSection homeRecSection = (HomeRecSection) obj;
        return this.stationId == homeRecSection.stationId && C1907tw.OooO00o(this.stationName, homeRecSection.stationName) && C1907tw.OooO00o(this.thumb, homeRecSection.thumb) && C1907tw.OooO00o(this.title, homeRecSection.title) && this.videoId == homeRecSection.videoId;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final int getStationId() {
        return this.stationId;
    }

    public final String getStationName() {
        return this.stationName;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int i = this.stationId * 31;
        String str = this.stationName;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.thumb;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.title;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return ((hashCode2 + i2) * 31) + this.videoId;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.stationName);
    }

    public final void setStationId(int i) {
        this.stationId = i;
    }

    public final void setStationName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.stationName = str;
    }

    public final void setThumb(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.thumb = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public final void setVideoId(int i) {
        this.videoId = i;
    }

    public String toString() {
        return "HomeRecSection(stationId=" + this.stationId + ", stationName=" + this.stationName + ", thumb=" + this.thumb + ", title=" + this.title + ", videoId=" + this.videoId + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ HomeRecSection(int r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9, int r10, com.google.android.exoplayer2.util.C1728ow r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L7
            r11 = 0
            goto L8
        L7:
            r11 = r5
        L8:
            r5 = r10 & 2
            java.lang.String r1 = ""
            if (r5 == 0) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r6
        L11:
            r5 = r10 & 4
            if (r5 == 0) goto L17
            r3 = r1
            goto L18
        L17:
            r3 = r7
        L18:
            r5 = r10 & 8
            if (r5 == 0) goto L1d
            goto L1e
        L1d:
            r1 = r8
        L1e:
            r5 = r10 & 16
            if (r5 == 0) goto L24
            r10 = 0
            goto L25
        L24:
            r10 = r9
        L25:
            r5 = r4
            r6 = r11
            r7 = r2
            r8 = r3
            r9 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_mt.bean.HomeRecSection.<init>(int, java.lang.String, java.lang.String, java.lang.String, int, int, com.google.android.exoplayer2.util.ow):void");
    }
}
