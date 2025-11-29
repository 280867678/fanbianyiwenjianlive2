package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes4.dex */
public final class ImageT implements oOO0O0O {
    public String coverImg;
    public int imgNums;
    public int portrayId;
    public int stationId;
    public String stationName;
    public String title;

    public ImageT() {
        this(0, null, 0, null, 0, null, 63, null);
    }

    public ImageT(int i, String str, int i2, String str2, int i3, String str3) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "coverImg");
        this.stationId = i;
        this.stationName = str;
        this.portrayId = i2;
        this.title = str2;
        this.imgNums = i3;
        this.coverImg = str3;
    }

    public static /* synthetic */ ImageT copy$default(ImageT imageT, int i, String str, int i2, String str2, int i3, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = imageT.stationId;
        }
        if ((i4 & 2) != 0) {
            str = imageT.stationName;
        }
        String str4 = str;
        if ((i4 & 4) != 0) {
            i2 = imageT.portrayId;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            str2 = imageT.title;
        }
        String str5 = str2;
        if ((i4 & 16) != 0) {
            i3 = imageT.imgNums;
        }
        int i6 = i3;
        if ((i4 & 32) != 0) {
            str3 = imageT.coverImg;
        }
        return imageT.copy(i, str4, i5, str5, i6, str3);
    }

    public final int component1() {
        return this.stationId;
    }

    public final String component2() {
        return this.stationName;
    }

    public final int component3() {
        return this.portrayId;
    }

    public final String component4() {
        return this.title;
    }

    public final int component5() {
        return this.imgNums;
    }

    public final String component6() {
        return this.coverImg;
    }

    public final ImageT copy(int i, String str, int i2, String str2, int i3, String str3) {
        C1907tw.OooO0o0(str, "stationName");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "coverImg");
        return new ImageT(i, str, i2, str2, i3, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageT)) {
            return false;
        }
        ImageT imageT = (ImageT) obj;
        return this.stationId == imageT.stationId && C1907tw.OooO00o(this.stationName, imageT.stationName) && this.portrayId == imageT.portrayId && C1907tw.OooO00o(this.title, imageT.title) && this.imgNums == imageT.imgNums && C1907tw.OooO00o(this.coverImg, imageT.coverImg);
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    public final int getImgNums() {
        return this.imgNums;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final int getPortrayId() {
        return this.portrayId;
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

    public int hashCode() {
        int i = this.stationId * 31;
        String str = this.stationName;
        int i2 = 0;
        int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.portrayId) * 31;
        String str2 = this.title;
        int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.imgNums) * 31;
        String str3 = this.coverImg;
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

    public final void setImgNums(int i) {
        this.imgNums = i;
    }

    public final void setPortrayId(int i) {
        this.portrayId = i;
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

    public String toString() {
        return "ImageT(stationId=" + this.stationId + ", stationName=" + this.stationName + ", portrayId=" + this.portrayId + ", title=" + this.title + ", imgNums=" + this.imgNums + ", coverImg=" + this.coverImg + ")";
    }

    public /* synthetic */ ImageT(int i, String str, int i2, String str2, int i3, String str3, int i4, C1728ow owVar) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? "" : str2, (i4 & 16) == 0 ? i3 : 0, (i4 & 32) != 0 ? "" : str3);
    }
}
