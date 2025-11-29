package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes7.dex */
public final class HomeVodListT implements oOO0O0O {
    public int count;
    public int nav_cid;
    public String nav_pic;
    public String title;
    public int vod_id;
    public String vod_length;
    public String vod_name;
    public String vod_pic;

    public HomeVodListT() {
        this(0, null, null, 0, null, null, 0, null, 255, null);
    }

    public HomeVodListT(int i, String str, String str2, int i2, String str3, String str4, int i3, String str5) {
        C1907tw.OooO0o0(str, "nav_pic");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "vod_name");
        C1907tw.OooO0o0(str4, "vod_length");
        C1907tw.OooO0o0(str5, "vod_pic");
        this.nav_cid = i;
        this.nav_pic = str;
        this.title = str2;
        this.count = i2;
        this.vod_name = str3;
        this.vod_length = str4;
        this.vod_id = i3;
        this.vod_pic = str5;
    }

    public final int component1() {
        return this.nav_cid;
    }

    public final String component2() {
        return this.nav_pic;
    }

    public final String component3() {
        return this.title;
    }

    public final int component4() {
        return this.count;
    }

    public final String component5() {
        return this.vod_name;
    }

    public final String component6() {
        return this.vod_length;
    }

    public final int component7() {
        return this.vod_id;
    }

    public final String component8() {
        return this.vod_pic;
    }

    public final HomeVodListT copy(int i, String str, String str2, int i2, String str3, String str4, int i3, String str5) {
        C1907tw.OooO0o0(str, "nav_pic");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "vod_name");
        C1907tw.OooO0o0(str4, "vod_length");
        C1907tw.OooO0o0(str5, "vod_pic");
        return new HomeVodListT(i, str, str2, i2, str3, str4, i3, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeVodListT)) {
            return false;
        }
        HomeVodListT homeVodListT = (HomeVodListT) obj;
        return this.nav_cid == homeVodListT.nav_cid && C1907tw.OooO00o(this.nav_pic, homeVodListT.nav_pic) && C1907tw.OooO00o(this.title, homeVodListT.title) && this.count == homeVodListT.count && C1907tw.OooO00o(this.vod_name, homeVodListT.vod_name) && C1907tw.OooO00o(this.vod_length, homeVodListT.vod_length) && this.vod_id == homeVodListT.vod_id && C1907tw.OooO00o(this.vod_pic, homeVodListT.vod_pic);
    }

    public final int getCount() {
        return this.count;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final int getNav_cid() {
        return this.nav_cid;
    }

    public final String getNav_pic() {
        return this.nav_pic;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVod_id() {
        return this.vod_id;
    }

    public final String getVod_length() {
        return this.vod_length;
    }

    public final String getVod_name() {
        return this.vod_name;
    }

    public final String getVod_pic() {
        return this.vod_pic;
    }

    public int hashCode() {
        int i = this.nav_cid * 31;
        String str = this.nav_pic;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.title;
        int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.count) * 31;
        String str3 = this.vod_name;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.vod_length;
        int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.vod_id) * 31;
        String str5 = this.vod_pic;
        if (str5 != null) {
            i2 = str5.hashCode();
        }
        return hashCode4 + i2;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setNav_cid(int i) {
        this.nav_cid = i;
    }

    public final void setNav_pic(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.nav_pic = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public final void setVod_id(int i) {
        this.vod_id = i;
    }

    public final void setVod_length(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.vod_length = str;
    }

    public final void setVod_name(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.vod_name = str;
    }

    public final void setVod_pic(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.vod_pic = str;
    }

    public String toString() {
        return "HomeVodListT(nav_cid=" + this.nav_cid + ", nav_pic=" + this.nav_pic + ", title=" + this.title + ", count=" + this.count + ", vod_name=" + this.vod_name + ", vod_length=" + this.vod_length + ", vod_id=" + this.vod_id + ", vod_pic=" + this.vod_pic + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ HomeVodListT(int r11, java.lang.String r12, java.lang.String r13, int r14, java.lang.String r15, java.lang.String r16, int r17, java.lang.String r18, int r19, com.google.android.exoplayer2.util.C1728ow r20) {
        /*
            r10 = this;
            r0 = r19
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L9
            r1 = 0
            goto La
        L9:
            r1 = r11
        La:
            r3 = r0 & 2
            java.lang.String r4 = ""
            if (r3 == 0) goto L12
            r3 = r4
            goto L13
        L12:
            r3 = r12
        L13:
            r5 = r0 & 4
            if (r5 == 0) goto L19
            r5 = r4
            goto L1a
        L19:
            r5 = r13
        L1a:
            r6 = r0 & 8
            if (r6 == 0) goto L20
            r6 = 0
            goto L21
        L20:
            r6 = r14
        L21:
            r7 = r0 & 16
            if (r7 == 0) goto L27
            r7 = r4
            goto L28
        L27:
            r7 = r15
        L28:
            r8 = r0 & 32
            if (r8 == 0) goto L2e
            r8 = r4
            goto L30
        L2e:
            r8 = r16
        L30:
            r9 = r0 & 64
            if (r9 == 0) goto L35
            goto L37
        L35:
            r2 = r17
        L37:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L3c
            goto L3e
        L3c:
            r4 = r18
        L3e:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r19 = r4
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_mhsp.bean.HomeVodListT.<init>(int, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, int, java.lang.String, int, com.google.android.exoplayer2.util.ow):void");
    }
}
