package com.qq.ssw.v2.nidongde.migu.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MiGuVideoDetailResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.migu.api.model.MiGuVideoDetail */
/* loaded from: classes.dex */
public final class MiGuVideoDetail {
    private final String face_img;

    /* renamed from: id */
    private final String f2893id;
    private final String m3u8_url;
    private final String title;

    public MiGuVideoDetail(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "id", str2, "title", str3, "face_img", str4, "m3u8_url");
        this.f2893id = str;
        this.title = str2;
        this.face_img = str3;
        this.m3u8_url = str4;
    }

    public static /* synthetic */ MiGuVideoDetail copy$default(MiGuVideoDetail miGuVideoDetail, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = miGuVideoDetail.f2893id;
        }
        if ((i & 2) != 0) {
            str2 = miGuVideoDetail.title;
        }
        if ((i & 4) != 0) {
            str3 = miGuVideoDetail.face_img;
        }
        if ((i & 8) != 0) {
            str4 = miGuVideoDetail.m3u8_url;
        }
        return miGuVideoDetail.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.f2893id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.face_img;
    }

    public final String component4() {
        return this.m3u8_url;
    }

    public final MiGuVideoDetail copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "face_img");
        C5964j.m2153e(str4, "m3u8_url");
        return new MiGuVideoDetail(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiGuVideoDetail)) {
            return false;
        }
        MiGuVideoDetail miGuVideoDetail = (MiGuVideoDetail) obj;
        return C5964j.m2157a(this.f2893id, miGuVideoDetail.f2893id) && C5964j.m2157a(this.title, miGuVideoDetail.title) && C5964j.m2157a(this.face_img, miGuVideoDetail.face_img) && C5964j.m2157a(this.m3u8_url, miGuVideoDetail.m3u8_url);
    }

    public final String getFace_img() {
        return this.face_img;
    }

    public final String getId() {
        return this.f2893id;
    }

    public final String getM3u8_url() {
        return this.m3u8_url;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.m3u8_url.hashCode() + outline.m3647S(this.face_img, outline.m3647S(this.title, this.f2893id.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MiGuVideoDetail(id=");
        T.append(this.f2893id);
        T.append(", title=");
        T.append(this.title);
        T.append(", face_img=");
        T.append(this.face_img);
        T.append(", m3u8_url=");
        return outline.m3654L(T, this.m3u8_url, ')');
    }
}
