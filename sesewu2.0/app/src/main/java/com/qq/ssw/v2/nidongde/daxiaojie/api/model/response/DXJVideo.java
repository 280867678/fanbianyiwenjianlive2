package com.qq.ssw.v2.nidongde.daxiaojie.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: DXJVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideo */
/* loaded from: classes.dex */
public final class DXJVideo {
    private final String coverimg;

    /* renamed from: id */
    private final int f2734id;
    private final String title;
    private final String vurl;

    public DXJVideo(int i, String str, String str2, String str3) {
        outline.m3612n0(str, "coverimg", str2, "vurl", str3, "title");
        this.f2734id = i;
        this.coverimg = str;
        this.vurl = str2;
        this.title = str3;
    }

    public static /* synthetic */ DXJVideo copy$default(DXJVideo dXJVideo, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dXJVideo.f2734id;
        }
        if ((i2 & 2) != 0) {
            str = dXJVideo.coverimg;
        }
        if ((i2 & 4) != 0) {
            str2 = dXJVideo.vurl;
        }
        if ((i2 & 8) != 0) {
            str3 = dXJVideo.title;
        }
        return dXJVideo.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f2734id;
    }

    public final String component2() {
        return this.coverimg;
    }

    public final String component3() {
        return this.vurl;
    }

    public final String component4() {
        return this.title;
    }

    public final DXJVideo copy(int i, String str, String str2, String str3) {
        C5964j.m2153e(str, "coverimg");
        C5964j.m2153e(str2, "vurl");
        C5964j.m2153e(str3, "title");
        return new DXJVideo(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DXJVideo)) {
            return false;
        }
        DXJVideo dXJVideo = (DXJVideo) obj;
        return this.f2734id == dXJVideo.f2734id && C5964j.m2157a(this.coverimg, dXJVideo.coverimg) && C5964j.m2157a(this.vurl, dXJVideo.vurl) && C5964j.m2157a(this.title, dXJVideo.title);
    }

    public final String getCoverimg() {
        return this.coverimg;
    }

    public final int getId() {
        return this.f2734id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVurl() {
        return this.vurl;
    }

    public int hashCode() {
        return this.title.hashCode() + outline.m3647S(this.vurl, outline.m3647S(this.coverimg, Integer.hashCode(this.f2734id) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DXJVideo(id=");
        T.append(this.f2734id);
        T.append(", coverimg=");
        T.append(this.coverimg);
        T.append(", vurl=");
        T.append(this.vurl);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
