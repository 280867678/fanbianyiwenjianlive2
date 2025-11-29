package com.cxw.hv_mmsh.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class AvRecSection implements oOO0O0O {
    public final int stationId;
    public final String stationName;
    public final String title;
    public final String videoCover;
    public final int videoId;
    public final String videoUrl;

    public AvRecSection() {
        this(0, null, 0, null, null, null, 63, null);
    }

    public AvRecSection(int i, String str, int i2, String str2, String str3, String str4) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "videoUrl");
        C1907tw.OooO0o0(str4, "videoCover");
        this.stationId = i;
        this.stationName = str;
        this.videoId = i2;
        this.title = str2;
        this.videoUrl = str3;
        this.videoCover = str4;
    }

    public static /* synthetic */ AvRecSection copy$default(AvRecSection avRecSection, int i, String str, int i2, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = avRecSection.stationId;
        }
        if ((i3 & 2) != 0) {
            str = avRecSection.stationName;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            i2 = avRecSection.videoId;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            str2 = avRecSection.title;
        }
        String str6 = str2;
        if ((i3 & 16) != 0) {
            str3 = avRecSection.videoUrl;
        }
        String str7 = str3;
        if ((i3 & 32) != 0) {
            str4 = avRecSection.videoCover;
        }
        return avRecSection.copy(i, str5, i4, str6, str7, str4);
    }

    public final int component1() {
        return this.stationId;
    }

    public final String component2() {
        return this.stationName;
    }

    public final int component3() {
        return this.videoId;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.videoUrl;
    }

    public final String component6() {
        return this.videoCover;
    }

    public final AvRecSection copy(int i, String str, int i2, String str2, String str3, String str4) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "videoUrl");
        C1907tw.OooO0o0(str4, "videoCover");
        return new AvRecSection(i, str, i2, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvRecSection)) {
            return false;
        }
        AvRecSection avRecSection = (AvRecSection) obj;
        return this.stationId == avRecSection.stationId && C1907tw.OooO00o(this.stationName, avRecSection.stationName) && this.videoId == avRecSection.videoId && C1907tw.OooO00o(this.title, avRecSection.title) && C1907tw.OooO00o(this.videoUrl, avRecSection.videoUrl) && C1907tw.OooO00o(this.videoCover, avRecSection.videoCover);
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

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoCover() {
        return this.videoCover;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int i = this.stationId * 31;
        String str = this.stationName;
        int i2 = 0;
        int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.videoId) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.videoUrl;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.videoCover;
        if (str4 != null) {
            i2 = str4.hashCode();
        }
        return hashCode3 + i2;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.stationName);
    }

    public String toString() {
        return "AvRecSection(stationId=" + this.stationId + ", stationName=" + this.stationName + ", videoId=" + this.videoId + ", title=" + this.title + ", videoUrl=" + this.videoUrl + ", videoCover=" + this.videoCover + ")";
    }

    public /* synthetic */ AvRecSection(int i, String str, int i2, String str2, String str3, String str4, int i3, C1728ow owVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) == 0 ? i2 : 0, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? "" : str4);
    }
}
