package com.qq.ssw.v2.nidongde.xfb.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XFBVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xfb.api.model.XFBVideo */
/* loaded from: classes.dex */
public final class XFBVideo {
    private final String biaoti;
    private final String dizhi;

    /* renamed from: id */
    private final String f3024id;
    private final String leixing;
    private final String tupian;

    public XFBVideo(String str, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "tupian");
        C5964j.m2153e(str3, "biaoti");
        C5964j.m2153e(str4, "dizhi");
        C5964j.m2153e(str5, "leixing");
        this.f3024id = str;
        this.tupian = str2;
        this.biaoti = str3;
        this.dizhi = str4;
        this.leixing = str5;
    }

    public static /* synthetic */ XFBVideo copy$default(XFBVideo xFBVideo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xFBVideo.f3024id;
        }
        if ((i & 2) != 0) {
            str2 = xFBVideo.tupian;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = xFBVideo.biaoti;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = xFBVideo.dizhi;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = xFBVideo.leixing;
        }
        return xFBVideo.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.f3024id;
    }

    public final String component2() {
        return this.tupian;
    }

    public final String component3() {
        return this.biaoti;
    }

    public final String component4() {
        return this.dizhi;
    }

    public final String component5() {
        return this.leixing;
    }

    public final XFBVideo copy(String str, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "tupian");
        C5964j.m2153e(str3, "biaoti");
        C5964j.m2153e(str4, "dizhi");
        C5964j.m2153e(str5, "leixing");
        return new XFBVideo(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XFBVideo)) {
            return false;
        }
        XFBVideo xFBVideo = (XFBVideo) obj;
        return C5964j.m2157a(this.f3024id, xFBVideo.f3024id) && C5964j.m2157a(this.tupian, xFBVideo.tupian) && C5964j.m2157a(this.biaoti, xFBVideo.biaoti) && C5964j.m2157a(this.dizhi, xFBVideo.dizhi) && C5964j.m2157a(this.leixing, xFBVideo.leixing);
    }

    public final String getBiaoti() {
        return this.biaoti;
    }

    public final String getDizhi() {
        return this.dizhi;
    }

    public final String getId() {
        return this.f3024id;
    }

    public final String getLeixing() {
        return this.leixing;
    }

    public final String getTupian() {
        return this.tupian;
    }

    public int hashCode() {
        return this.leixing.hashCode() + outline.m3647S(this.dizhi, outline.m3647S(this.biaoti, outline.m3647S(this.tupian, this.f3024id.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XFBVideo(id=");
        T.append(this.f3024id);
        T.append(", tupian=");
        T.append(this.tupian);
        T.append(", biaoti=");
        T.append(this.biaoti);
        T.append(", dizhi=");
        T.append(this.dizhi);
        T.append(", leixing=");
        return outline.m3654L(T, this.leixing, ')');
    }
}
