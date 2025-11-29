package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes4.dex */
public final class TheaterT implements oOO0O0O {
    public String coverImg;
    public int stationId;
    public String stationName;
    public String title;
    public int type;
    public int vodId;

    public TheaterT() {
        this(0, null, 0, 0, null, null, 63, null);
    }

    public TheaterT(int i, String str, int i2, int i3, String str2, String str3) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "coverImg");
        C1907tw.OooO0o0(str3, "title");
        this.stationId = i;
        this.stationName = str;
        this.type = i2;
        this.vodId = i3;
        this.coverImg = str2;
        this.title = str3;
    }

    public static /* synthetic */ TheaterT copy$default(TheaterT theaterT, int i, String str, int i2, int i3, String str2, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = theaterT.stationId;
        }
        if ((i4 & 2) != 0) {
            str = theaterT.stationName;
        }
        String str4 = str;
        if ((i4 & 4) != 0) {
            i2 = theaterT.type;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = theaterT.vodId;
        }
        int i6 = i3;
        if ((i4 & 16) != 0) {
            str2 = theaterT.coverImg;
        }
        String str5 = str2;
        if ((i4 & 32) != 0) {
            str3 = theaterT.title;
        }
        return theaterT.copy(i, str4, i5, i6, str5, str3);
    }

    public final int component1() {
        return this.stationId;
    }

    public final String component2() {
        return this.stationName;
    }

    public final int component3() {
        return this.type;
    }

    public final int component4() {
        return this.vodId;
    }

    public final String component5() {
        return this.coverImg;
    }

    public final String component6() {
        return this.title;
    }

    public final TheaterT copy(int i, String str, int i2, int i3, String str2, String str3) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "coverImg");
        C1907tw.OooO0o0(str3, "title");
        return new TheaterT(i, str, i2, i3, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TheaterT)) {
            return false;
        }
        TheaterT theaterT = (TheaterT) obj;
        return this.stationId == theaterT.stationId && C1907tw.OooO00o(this.stationName, theaterT.stationName) && this.type == theaterT.type && this.vodId == theaterT.vodId && C1907tw.OooO00o(this.coverImg, theaterT.coverImg) && C1907tw.OooO00o(this.title, theaterT.title);
    }

    public final String getCoverImg() {
        return this.coverImg;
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

    public final int getType() {
        return this.type;
    }

    public final int getVodId() {
        return this.vodId;
    }

    public int hashCode() {
        int i = this.stationId * 31;
        String str = this.stationName;
        int i2 = 0;
        int hashCode = (((((i + (str != null ? str.hashCode() : 0)) * 31) + this.type) * 31) + this.vodId) * 31;
        String str2 = this.coverImg;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.title;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return hashCode2 + i2;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.stationName);
    }

    public final void setCoverImg(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.coverImg = str;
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

    public final void setType(int i) {
        this.type = i;
    }

    public final void setVodId(int i) {
        this.vodId = i;
    }

    public String toString() {
        return "TheaterT(stationId=" + this.stationId + ", stationName=" + this.stationName + ", type=" + this.type + ", vodId=" + this.vodId + ", coverImg=" + this.coverImg + ", title=" + this.title + ")";
    }

    public /* synthetic */ TheaterT(int i, String str, int i2, int i3, String str2, String str3, int i4, C1728ow owVar) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) == 0 ? i3 : 0, (i4 & 16) != 0 ? "" : str2, (i4 & 32) != 0 ? "" : str3);
    }
}
