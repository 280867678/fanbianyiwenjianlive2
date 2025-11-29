package com.cxw.hv_zy.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes6.dex */
public final class HomeNavInRecSection implements oOO0O0O {
    public String coverImg;
    public String icon;
    public int stationId;
    public String stationName;
    public String title;
    public int videoId;

    public HomeNavInRecSection() {
        this(0, null, null, 0, null, null, 63, null);
    }

    public HomeNavInRecSection(int i, String str, String str2, int i2, String str3, String str4) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "icon");
        C1907tw.OooO0o0(str3, "title");
        C1907tw.OooO0o0(str4, "coverImg");
        this.stationId = i;
        this.stationName = str;
        this.icon = str2;
        this.videoId = i2;
        this.title = str3;
        this.coverImg = str4;
    }

    public static /* synthetic */ HomeNavInRecSection copy$default(HomeNavInRecSection homeNavInRecSection, int i, String str, String str2, int i2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = homeNavInRecSection.stationId;
        }
        if ((i3 & 2) != 0) {
            str = homeNavInRecSection.stationName;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            str2 = homeNavInRecSection.icon;
        }
        String str6 = str2;
        if ((i3 & 8) != 0) {
            i2 = homeNavInRecSection.videoId;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            str3 = homeNavInRecSection.title;
        }
        String str7 = str3;
        if ((i3 & 32) != 0) {
            str4 = homeNavInRecSection.coverImg;
        }
        return homeNavInRecSection.copy(i, str5, str6, i4, str7, str4);
    }

    public final int component1() {
        return this.stationId;
    }

    public final String component2() {
        return this.stationName;
    }

    public final String component3() {
        return this.icon;
    }

    public final int component4() {
        return this.videoId;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.coverImg;
    }

    public final HomeNavInRecSection copy(int i, String str, String str2, int i2, String str3, String str4) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "icon");
        C1907tw.OooO0o0(str3, "title");
        C1907tw.OooO0o0(str4, "coverImg");
        return new HomeNavInRecSection(i, str, str2, i2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeNavInRecSection)) {
            return false;
        }
        HomeNavInRecSection homeNavInRecSection = (HomeNavInRecSection) obj;
        return this.stationId == homeNavInRecSection.stationId && C1907tw.OooO00o(this.stationName, homeNavInRecSection.stationName) && C1907tw.OooO00o(this.icon, homeNavInRecSection.icon) && this.videoId == homeNavInRecSection.videoId && C1907tw.OooO00o(this.title, homeNavInRecSection.title) && C1907tw.OooO00o(this.coverImg, homeNavInRecSection.coverImg);
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    public final String getIcon() {
        return this.icon;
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

    public final int getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int i = this.stationId * 31;
        String str = this.stationName;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.icon;
        int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.videoId) * 31;
        String str3 = this.title;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.coverImg;
        if (str4 != null) {
            i2 = str4.hashCode();
        }
        return hashCode3 + i2;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.stationName);
    }

    public final void setCoverImg(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.coverImg = str;
    }

    public final void setIcon(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.icon = str;
    }

    public final void setStationId(int i) {
        this.stationId = i;
    }

    public final void setStationName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.stationName = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public final void setVideoId(int i) {
        this.videoId = i;
    }

    public String toString() {
        return "HomeNavInRecSection(stationId=" + this.stationId + ", stationName=" + this.stationName + ", icon=" + this.icon + ", videoId=" + this.videoId + ", title=" + this.title + ", coverImg=" + this.coverImg + ")";
    }

    public /* synthetic */ HomeNavInRecSection(int i, String str, String str2, int i2, String str3, String str4, int i3, C1728ow owVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) == 0 ? i2 : 0, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? "" : str4);
    }
}
