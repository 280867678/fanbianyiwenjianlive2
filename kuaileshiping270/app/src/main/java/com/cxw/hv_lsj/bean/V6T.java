package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes4.dex */
public final class V6T implements oOO0O0O {
    public String coverImg;
    public int stationId;
    public String stationName;
    public String title;
    public int vodId;

    public V6T() {
        this(0, null, 0, null, null, 31, null);
    }

    public V6T(int i, String str, int i2, String str2, String str3) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "coverImg");
        C1907tw.OooO0o0(str3, "title");
        this.stationId = i;
        this.stationName = str;
        this.vodId = i2;
        this.coverImg = str2;
        this.title = str3;
    }

    public static /* synthetic */ V6T copy$default(V6T v6t, int i, String str, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = v6t.stationId;
        }
        if ((i3 & 2) != 0) {
            str = v6t.stationName;
        }
        String str4 = str;
        if ((i3 & 4) != 0) {
            i2 = v6t.vodId;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            str2 = v6t.coverImg;
        }
        String str5 = str2;
        if ((i3 & 16) != 0) {
            str3 = v6t.title;
        }
        return v6t.copy(i, str4, i4, str5, str3);
    }

    public final int component1() {
        return this.stationId;
    }

    public final String component2() {
        return this.stationName;
    }

    public final int component3() {
        return this.vodId;
    }

    public final String component4() {
        return this.coverImg;
    }

    public final String component5() {
        return this.title;
    }

    public final V6T copy(int i, String str, int i2, String str2, String str3) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "coverImg");
        C1907tw.OooO0o0(str3, "title");
        return new V6T(i, str, i2, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V6T)) {
            return false;
        }
        V6T v6t = (V6T) obj;
        return this.stationId == v6t.stationId && C1907tw.OooO00o(this.stationName, v6t.stationName) && this.vodId == v6t.vodId && C1907tw.OooO00o(this.coverImg, v6t.coverImg) && C1907tw.OooO00o(this.title, v6t.title);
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

    public final int getVodId() {
        return this.vodId;
    }

    public int hashCode() {
        int i = this.stationId * 31;
        String str = this.stationName;
        int i2 = 0;
        int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.vodId) * 31;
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

    public final void setVodId(int i) {
        this.vodId = i;
    }

    public String toString() {
        return "V6T(stationId=" + this.stationId + ", stationName=" + this.stationName + ", vodId=" + this.vodId + ", coverImg=" + this.coverImg + ", title=" + this.title + ")";
    }

    public /* synthetic */ V6T(int i, String str, int i2, String str2, String str3, int i3, C1728ow owVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) == 0 ? i2 : 0, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3);
    }
}
