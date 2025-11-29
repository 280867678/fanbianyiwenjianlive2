package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes6.dex */
public final class HotRankAlbumSection implements oOO0O0O {
    public String coverImg;

    /* renamed from: id */
    public int f1100id;
    public String title;
    public String vodName;
    public String vodUuid;

    public HotRankAlbumSection() {
        this(0, null, null, null, null, 31, null);
    }

    public HotRankAlbumSection(int i, String str, String str2, String str3, String str4) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "vodName");
        C1907tw.OooO0o0(str3, "vodUuid");
        C1907tw.OooO0o0(str4, "coverImg");
        this.f1100id = i;
        this.title = str;
        this.vodName = str2;
        this.vodUuid = str3;
        this.coverImg = str4;
    }

    public static /* synthetic */ HotRankAlbumSection copy$default(HotRankAlbumSection hotRankAlbumSection, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hotRankAlbumSection.f1100id;
        }
        if ((i2 & 2) != 0) {
            str = hotRankAlbumSection.title;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = hotRankAlbumSection.vodName;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = hotRankAlbumSection.vodUuid;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = hotRankAlbumSection.coverImg;
        }
        return hotRankAlbumSection.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.f1100id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.vodName;
    }

    public final String component4() {
        return this.vodUuid;
    }

    public final String component5() {
        return this.coverImg;
    }

    public final HotRankAlbumSection copy(int i, String str, String str2, String str3, String str4) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "vodName");
        C1907tw.OooO0o0(str3, "vodUuid");
        C1907tw.OooO0o0(str4, "coverImg");
        return new HotRankAlbumSection(i, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotRankAlbumSection)) {
            return false;
        }
        HotRankAlbumSection hotRankAlbumSection = (HotRankAlbumSection) obj;
        return this.f1100id == hotRankAlbumSection.f1100id && C1907tw.OooO00o(this.title, hotRankAlbumSection.title) && C1907tw.OooO00o(this.vodName, hotRankAlbumSection.vodName) && C1907tw.OooO00o(this.vodUuid, hotRankAlbumSection.vodUuid) && C1907tw.OooO00o(this.coverImg, hotRankAlbumSection.coverImg);
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    public final int getId() {
        return this.f1100id;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVodName() {
        return this.vodName;
    }

    public final String getVodUuid() {
        return this.vodUuid;
    }

    public int hashCode() {
        int i = this.f1100id * 31;
        String str = this.title;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.vodName;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.vodUuid;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.coverImg;
        if (str4 != null) {
            i2 = str4.hashCode();
        }
        return hashCode3 + i2;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public final void setCoverImg(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.coverImg = str;
    }

    public final void setId(int i) {
        this.f1100id = i;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public final void setVodName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.vodName = str;
    }

    public final void setVodUuid(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.vodUuid = str;
    }

    public String toString() {
        return "HotRankAlbumSection(id=" + this.f1100id + ", title=" + this.title + ", vodName=" + this.vodName + ", vodUuid=" + this.vodUuid + ", coverImg=" + this.coverImg + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ HotRankAlbumSection(int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9, com.google.android.exoplayer2.util.C1728ow r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L5
            r4 = 0
        L5:
            r10 = r9 & 2
            java.lang.String r0 = ""
            if (r10 == 0) goto Ld
            r10 = r0
            goto Le
        Ld:
            r10 = r5
        Le:
            r5 = r9 & 4
            if (r5 == 0) goto L14
            r1 = r0
            goto L15
        L14:
            r1 = r6
        L15:
            r5 = r9 & 8
            if (r5 == 0) goto L1b
            r2 = r0
            goto L1c
        L1b:
            r2 = r7
        L1c:
            r5 = r9 & 16
            if (r5 == 0) goto L21
            goto L22
        L21:
            r0 = r8
        L22:
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r1
            r9 = r2
            r10 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_zlt.bean.HotRankAlbumSection.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, com.google.android.exoplayer2.util.ow):void");
    }
}
