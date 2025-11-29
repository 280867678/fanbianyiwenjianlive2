package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes3.dex */
public final class HomeSectionT implements oOO0O0O {

    /* renamed from: id */
    public final int f175id;
    public final String title;
    public final String video_name;
    public final String video_thumb;
    public final String video_url;

    public HomeSectionT() {
        this(0, null, null, null, null, 31, null);
    }

    public HomeSectionT(int i, String str, String str2, String str3, String str4) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "video_url");
        C1907tw.OooO0o0(str3, "video_thumb");
        C1907tw.OooO0o0(str4, "video_name");
        this.f175id = i;
        this.title = str;
        this.video_url = str2;
        this.video_thumb = str3;
        this.video_name = str4;
    }

    public static /* synthetic */ HomeSectionT copy$default(HomeSectionT homeSectionT, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = homeSectionT.f175id;
        }
        if ((i2 & 2) != 0) {
            str = homeSectionT.title;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = homeSectionT.video_url;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = homeSectionT.video_thumb;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = homeSectionT.video_name;
        }
        return homeSectionT.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.f175id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.video_url;
    }

    public final String component4() {
        return this.video_thumb;
    }

    public final String component5() {
        return this.video_name;
    }

    public final HomeSectionT copy(int i, String str, String str2, String str3, String str4) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "video_url");
        C1907tw.OooO0o0(str3, "video_thumb");
        C1907tw.OooO0o0(str4, "video_name");
        return new HomeSectionT(i, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeSectionT)) {
            return false;
        }
        HomeSectionT homeSectionT = (HomeSectionT) obj;
        return this.f175id == homeSectionT.f175id && C1907tw.OooO00o(this.title, homeSectionT.title) && C1907tw.OooO00o(this.video_url, homeSectionT.video_url) && C1907tw.OooO00o(this.video_thumb, homeSectionT.video_thumb) && C1907tw.OooO00o(this.video_name, homeSectionT.video_name);
    }

    public final int getId() {
        return this.f175id;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideo_name() {
        return this.video_name;
    }

    public final String getVideo_thumb() {
        return this.video_thumb;
    }

    public final String getVideo_url() {
        return this.video_url;
    }

    public int hashCode() {
        int i = this.f175id * 31;
        String str = this.title;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.video_url;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.video_thumb;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.video_name;
        if (str4 != null) {
            i2 = str4.hashCode();
        }
        return hashCode3 + i2;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public String toString() {
        return "HomeSectionT(id=" + this.f175id + ", title=" + this.title + ", video_url=" + this.video_url + ", video_thumb=" + this.video_thumb + ", video_name=" + this.video_name + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ HomeSectionT(int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9, com.google.android.exoplayer2.util.C1728ow r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_aq.bean.HomeSectionT.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, com.google.android.exoplayer2.util.ow):void");
    }
}
