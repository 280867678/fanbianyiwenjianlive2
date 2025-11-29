package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HeiKeJiAppModel.kt */
/* renamed from: com.qq.ssw.v2.api.model.HeiKeJiAppModel */
/* loaded from: classes.dex */
public final class HeiKeJiAppModel {
    private String apkHash;
    private String apkUrl;
    private String appPkg;
    private int appRight;
    private String appTitle;
    private String href;
    private String iconUrl;

    /* renamed from: id */
    private int f2669id;
    private boolean isHot;
    private int kind;
    private String versionCode;

    public HeiKeJiAppModel() {
        this(0, null, null, 0, null, false, 0, null, null, null, null, 2047, null);
    }

    public HeiKeJiAppModel(int i, String str, String str2, int i2, String str3, boolean z, int i3, String str4, String str5, String str6, String str7) {
        C5964j.m2153e(str, "appTitle");
        C5964j.m2153e(str2, "href");
        C5964j.m2153e(str3, "iconUrl");
        C5964j.m2153e(str4, "versionCode");
        C5964j.m2153e(str5, "appPkg");
        C5964j.m2153e(str6, "apkUrl");
        C5964j.m2153e(str7, "apkHash");
        this.f2669id = i;
        this.appTitle = str;
        this.href = str2;
        this.kind = i2;
        this.iconUrl = str3;
        this.isHot = z;
        this.appRight = i3;
        this.versionCode = str4;
        this.appPkg = str5;
        this.apkUrl = str6;
        this.apkHash = str7;
    }

    public final int component1() {
        return this.f2669id;
    }

    public final String component10() {
        return this.apkUrl;
    }

    public final String component11() {
        return this.apkHash;
    }

    public final String component2() {
        return this.appTitle;
    }

    public final String component3() {
        return this.href;
    }

    public final int component4() {
        return this.kind;
    }

    public final String component5() {
        return this.iconUrl;
    }

    public final boolean component6() {
        return this.isHot;
    }

    public final int component7() {
        return this.appRight;
    }

    public final String component8() {
        return this.versionCode;
    }

    public final String component9() {
        return this.appPkg;
    }

    public final HeiKeJiAppModel copy(int i, String str, String str2, int i2, String str3, boolean z, int i3, String str4, String str5, String str6, String str7) {
        C5964j.m2153e(str, "appTitle");
        C5964j.m2153e(str2, "href");
        C5964j.m2153e(str3, "iconUrl");
        C5964j.m2153e(str4, "versionCode");
        C5964j.m2153e(str5, "appPkg");
        C5964j.m2153e(str6, "apkUrl");
        C5964j.m2153e(str7, "apkHash");
        return new HeiKeJiAppModel(i, str, str2, i2, str3, z, i3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeiKeJiAppModel)) {
            return false;
        }
        HeiKeJiAppModel heiKeJiAppModel = (HeiKeJiAppModel) obj;
        return this.f2669id == heiKeJiAppModel.f2669id && C5964j.m2157a(this.appTitle, heiKeJiAppModel.appTitle) && C5964j.m2157a(this.href, heiKeJiAppModel.href) && this.kind == heiKeJiAppModel.kind && C5964j.m2157a(this.iconUrl, heiKeJiAppModel.iconUrl) && this.isHot == heiKeJiAppModel.isHot && this.appRight == heiKeJiAppModel.appRight && C5964j.m2157a(this.versionCode, heiKeJiAppModel.versionCode) && C5964j.m2157a(this.appPkg, heiKeJiAppModel.appPkg) && C5964j.m2157a(this.apkUrl, heiKeJiAppModel.apkUrl) && C5964j.m2157a(this.apkHash, heiKeJiAppModel.apkHash);
    }

    public final String getApkHash() {
        return this.apkHash;
    }

    public final String getApkUrl() {
        return this.apkUrl;
    }

    public final String getAppPkg() {
        return this.appPkg;
    }

    public final int getAppRight() {
        return this.appRight;
    }

    public final String getAppTitle() {
        return this.appTitle;
    }

    public final String getHref() {
        return this.href;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getId() {
        return this.f2669id;
    }

    public final int getKind() {
        return this.kind;
    }

    public final String getVersionCode() {
        return this.versionCode;
    }

    public int hashCode() {
        int S = outline.m3647S(this.iconUrl, outline.m3637b(this.kind, outline.m3647S(this.href, outline.m3647S(this.appTitle, Integer.hashCode(this.f2669id) * 31, 31), 31), 31), 31);
        boolean z = this.isHot;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return this.apkHash.hashCode() + outline.m3647S(this.apkUrl, outline.m3647S(this.appPkg, outline.m3647S(this.versionCode, outline.m3637b(this.appRight, (S + i) * 31, 31), 31), 31), 31);
    }

    public final boolean isHot() {
        return this.isHot;
    }

    public final void setApkHash(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.apkHash = str;
    }

    public final void setApkUrl(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.apkUrl = str;
    }

    public final void setAppPkg(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.appPkg = str;
    }

    public final void setAppRight(int i) {
        this.appRight = i;
    }

    public final void setAppTitle(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.appTitle = str;
    }

    public final void setHot(boolean z) {
        this.isHot = z;
    }

    public final void setHref(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.href = str;
    }

    public final void setIconUrl(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setId(int i) {
        this.f2669id = i;
    }

    public final void setKind(int i) {
        this.kind = i;
    }

    public final void setVersionCode(String str) {
        C5964j.m2153e(str, "<set-?>");
        this.versionCode = str;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HeiKeJiAppModel(id=");
        T.append(this.f2669id);
        T.append(", appTitle=");
        T.append(this.appTitle);
        T.append(", href=");
        T.append(this.href);
        T.append(", kind=");
        T.append(this.kind);
        T.append(", iconUrl=");
        T.append(this.iconUrl);
        T.append(", isHot=");
        T.append(this.isHot);
        T.append(", appRight=");
        T.append(this.appRight);
        T.append(", versionCode=");
        T.append(this.versionCode);
        T.append(", appPkg=");
        T.append(this.appPkg);
        T.append(", apkUrl=");
        T.append(this.apkUrl);
        T.append(", apkHash=");
        return outline.m3654L(T, this.apkHash, ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ HeiKeJiAppModel(int r13, java.lang.String r14, java.lang.String r15, int r16, java.lang.String r17, boolean r18, int r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, tencent.p703vs.DefaultConstructorMarker r25) {
        /*
            r12 = this;
            r0 = r24
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L9
            r1 = r2
            goto La
        L9:
            r1 = r13
        La:
            r3 = r0 & 2
            java.lang.String r4 = ""
            if (r3 == 0) goto L12
            r3 = r4
            goto L13
        L12:
            r3 = r14
        L13:
            r5 = r0 & 4
            if (r5 == 0) goto L19
            r5 = r4
            goto L1a
        L19:
            r5 = r15
        L1a:
            r6 = r0 & 8
            if (r6 == 0) goto L20
            r6 = r2
            goto L22
        L20:
            r6 = r16
        L22:
            r7 = r0 & 16
            if (r7 == 0) goto L28
            r7 = r4
            goto L2a
        L28:
            r7 = r17
        L2a:
            r8 = r0 & 32
            if (r8 == 0) goto L30
            r8 = r2
            goto L32
        L30:
            r8 = r18
        L32:
            r9 = r0 & 64
            if (r9 == 0) goto L37
            goto L39
        L37:
            r2 = r19
        L39:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L40
            java.lang.String r9 = "0"
            goto L42
        L40:
            r9 = r20
        L42:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L48
            r10 = r4
            goto L4a
        L48:
            r10 = r21
        L4a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L50
            r11 = r4
            goto L52
        L50:
            r11 = r22
        L52:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L57
            goto L59
        L57:
            r4 = r23
        L59:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r5
            r17 = r6
            r18 = r7
            r19 = r8
            r20 = r2
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r4
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p003qq.ssw.p004v2.api.model.HeiKeJiAppModel.<init>(int, java.lang.String, java.lang.String, int, java.lang.String, boolean, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, tencent.vs.f):void");
    }
}
