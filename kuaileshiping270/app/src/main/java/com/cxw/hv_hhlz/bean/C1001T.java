package com.cxw.hv_hhlz.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* renamed from: com.cxw.hv_hhlz.bean.T */
/* loaded from: classes4.dex */
public final class C1001T implements oOO0O0O {
    public String author;
    public String cover;
    public String description;

    /* renamed from: id */
    public int f358id;
    public String name;
    public String recommend_id;
    public String tag;
    public String title;

    public C1001T() {
        this(null, null, null, 0, null, null, null, null, 255, null);
    }

    public C1001T(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "recommend_id");
        C1907tw.OooO0o0(str3, "name");
        C1907tw.OooO0o0(str4, "cover");
        C1907tw.OooO0o0(str5, NotificationCompat.CarExtender.KEY_AUTHOR);
        C1907tw.OooO0o0(str6, "tag");
        C1907tw.OooO0o0(str7, "description");
        this.title = str;
        this.recommend_id = str2;
        this.name = str3;
        this.f358id = i;
        this.cover = str4;
        this.author = str5;
        this.tag = str6;
        this.description = str7;
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.recommend_id;
    }

    public final String component3() {
        return this.name;
    }

    public final int component4() {
        return this.f358id;
    }

    public final String component5() {
        return this.cover;
    }

    public final String component6() {
        return this.author;
    }

    public final String component7() {
        return this.tag;
    }

    public final String component8() {
        return this.description;
    }

    public final C1001T copy(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7) {
        C1907tw.OooO0o0(str, "title");
        C1907tw.OooO0o0(str2, "recommend_id");
        C1907tw.OooO0o0(str3, "name");
        C1907tw.OooO0o0(str4, "cover");
        C1907tw.OooO0o0(str5, NotificationCompat.CarExtender.KEY_AUTHOR);
        C1907tw.OooO0o0(str6, "tag");
        C1907tw.OooO0o0(str7, "description");
        return new C1001T(str, str2, str3, i, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1001T)) {
            return false;
        }
        C1001T t = (C1001T) obj;
        return C1907tw.OooO00o(this.title, t.title) && C1907tw.OooO00o(this.recommend_id, t.recommend_id) && C1907tw.OooO00o(this.name, t.name) && this.f358id == t.f358id && C1907tw.OooO00o(this.cover, t.cover) && C1907tw.OooO00o(this.author, t.author) && C1907tw.OooO00o(this.tag, t.tag) && C1907tw.OooO00o(this.description, t.description);
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.f358id;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getName() {
        return this.name;
    }

    public final String getRecommend_id() {
        return this.recommend_id;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.recommend_id;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.name;
        int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f358id) * 31;
        String str4 = this.cover;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.author;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.tag;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.description;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return hashCode6 + i;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.title);
    }

    public final void setAuthor(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.author = str;
    }

    public final void setCover(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.cover = str;
    }

    public final void setDescription(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.description = str;
    }

    public final void setId(int i) {
        this.f358id = i;
    }

    public final void setName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.name = str;
    }

    public final void setRecommend_id(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.recommend_id = str;
    }

    public final void setTag(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.tag = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "T(title=" + this.title + ", recommend_id=" + this.recommend_id + ", name=" + this.name + ", id=" + this.f358id + ", cover=" + this.cover + ", author=" + this.author + ", tag=" + this.tag + ", description=" + this.description + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ C1001T(java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, com.google.android.exoplayer2.util.C1728ow r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto La
            r1 = r2
            goto Lb
        La:
            r1 = r10
        Lb:
            r3 = r0 & 2
            if (r3 == 0) goto L11
            r3 = r2
            goto L12
        L11:
            r3 = r11
        L12:
            r4 = r0 & 4
            if (r4 == 0) goto L18
            r4 = r2
            goto L19
        L18:
            r4 = r12
        L19:
            r5 = r0 & 8
            if (r5 == 0) goto L1f
            r5 = 0
            goto L20
        L1f:
            r5 = r13
        L20:
            r6 = r0 & 16
            if (r6 == 0) goto L26
            r6 = r2
            goto L27
        L26:
            r6 = r14
        L27:
            r7 = r0 & 32
            if (r7 == 0) goto L2d
            r7 = r2
            goto L2e
        L2d:
            r7 = r15
        L2e:
            r8 = r0 & 64
            if (r8 == 0) goto L34
            r8 = r2
            goto L36
        L34:
            r8 = r16
        L36:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L3b
            goto L3d
        L3b:
            r2 = r17
        L3d:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_hhlz.bean.C1001T.<init>(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, com.google.android.exoplayer2.util.ow):void");
    }
}
