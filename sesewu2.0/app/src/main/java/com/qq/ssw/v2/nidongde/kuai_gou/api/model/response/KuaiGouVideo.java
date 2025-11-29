package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import tencent.p470oc.KuaiGouImgUtil;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouVideo */
/* loaded from: classes.dex */
public final class KuaiGouVideo {
    private final String image;
    private final String name;
    private final String rtmp;

    public KuaiGouVideo(String str, String str2, String str3) {
        outline.m3612n0(str, "name", str2, "image", str3, "rtmp");
        this.name = str;
        this.image = str2;
        this.rtmp = str3;
    }

    public static /* synthetic */ KuaiGouVideo copy$default(KuaiGouVideo kuaiGouVideo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kuaiGouVideo.name;
        }
        if ((i & 2) != 0) {
            str2 = kuaiGouVideo.image;
        }
        if ((i & 4) != 0) {
            str3 = kuaiGouVideo.rtmp;
        }
        return kuaiGouVideo.copy(str, str2, str3);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.image;
    }

    public final String component3() {
        return this.rtmp;
    }

    public final KuaiGouVideo copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "image");
        C5964j.m2153e(str3, "rtmp");
        return new KuaiGouVideo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuaiGouVideo)) {
            return false;
        }
        KuaiGouVideo kuaiGouVideo = (KuaiGouVideo) obj;
        return C5964j.m2157a(this.name, kuaiGouVideo.name) && C5964j.m2157a(this.image, kuaiGouVideo.image) && C5964j.m2157a(this.rtmp, kuaiGouVideo.rtmp);
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPicUrl() {
        String a = KuaiGouImgUtil.m5348a(this.image);
        C5964j.m2154d(a, "pack(image)");
        return a;
    }

    public final String getRtmp() {
        return this.rtmp;
    }

    public int hashCode() {
        return this.rtmp.hashCode() + outline.m3647S(this.image, this.name.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KuaiGouVideo(name=");
        T.append(this.name);
        T.append(", image=");
        T.append(this.image);
        T.append(", rtmp=");
        return outline.m3654L(T, this.rtmp, ')');
    }
}
