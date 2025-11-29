package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes4.dex */
public final class NewVideoT implements oOO0O0O {
    public String coverImg;
    public String time;
    public String title;
    public int vodId;

    public NewVideoT() {
        this(null, 0, null, null, 15, null);
    }

    public NewVideoT(String str, int i, String str2, String str3) {
        C1907tw.OooO0o0(str, "time");
        C1907tw.OooO0o0(str2, "coverImg");
        C1907tw.OooO0o0(str3, "title");
        this.time = str;
        this.vodId = i;
        this.coverImg = str2;
        this.title = str3;
    }

    public static /* synthetic */ NewVideoT copy$default(NewVideoT newVideoT, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = newVideoT.time;
        }
        if ((i2 & 2) != 0) {
            i = newVideoT.vodId;
        }
        if ((i2 & 4) != 0) {
            str2 = newVideoT.coverImg;
        }
        if ((i2 & 8) != 0) {
            str3 = newVideoT.title;
        }
        return newVideoT.copy(str, i, str2, str3);
    }

    public final String component1() {
        return this.time;
    }

    public final int component2() {
        return this.vodId;
    }

    public final String component3() {
        return this.coverImg;
    }

    public final String component4() {
        return this.title;
    }

    public final NewVideoT copy(String str, int i, String str2, String str3) {
        C1907tw.OooO0o0(str, "time");
        C1907tw.OooO0o0(str2, "coverImg");
        C1907tw.OooO0o0(str3, "title");
        return new NewVideoT(str, i, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewVideoT)) {
            return false;
        }
        NewVideoT newVideoT = (NewVideoT) obj;
        return C1907tw.OooO00o(this.time, newVideoT.time) && this.vodId == newVideoT.vodId && C1907tw.OooO00o(this.coverImg, newVideoT.coverImg) && C1907tw.OooO00o(this.title, newVideoT.title);
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getTime() {
        return this.time;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVodId() {
        return this.vodId;
    }

    public int hashCode() {
        String str = this.time;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.vodId) * 31;
        String str2 = this.coverImg;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.title;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.time);
    }

    public final void setCoverImg(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.coverImg = str;
    }

    public final void setTime(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.time = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public final void setVodId(int i) {
        this.vodId = i;
    }

    public String toString() {
        return "NewVideoT(time=" + this.time + ", vodId=" + this.vodId + ", coverImg=" + this.coverImg + ", title=" + this.title + ")";
    }

    public /* synthetic */ NewVideoT(String str, int i, String str2, String str3, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3);
    }
}
