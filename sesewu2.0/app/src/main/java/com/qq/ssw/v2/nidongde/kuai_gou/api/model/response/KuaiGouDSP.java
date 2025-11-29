package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import tencent.p470oc.KuaiGouImgUtil;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouDSPResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouDSP */
/* loaded from: classes.dex */
public final class KuaiGouDSP {
    private final String image;
    private final String name;
    private final String rtmp;

    public KuaiGouDSP(String str, String str2, String str3) {
        outline.m3612n0(str, "name", str2, "image", str3, "rtmp");
        this.name = str;
        this.image = str2;
        this.rtmp = str3;
    }

    public static /* synthetic */ KuaiGouDSP copy$default(KuaiGouDSP kuaiGouDSP, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kuaiGouDSP.name;
        }
        if ((i & 2) != 0) {
            str2 = kuaiGouDSP.image;
        }
        if ((i & 4) != 0) {
            str3 = kuaiGouDSP.rtmp;
        }
        return kuaiGouDSP.copy(str, str2, str3);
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

    public final KuaiGouDSP copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "image");
        C5964j.m2153e(str3, "rtmp");
        return new KuaiGouDSP(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuaiGouDSP)) {
            return false;
        }
        KuaiGouDSP kuaiGouDSP = (KuaiGouDSP) obj;
        return C5964j.m2157a(this.name, kuaiGouDSP.name) && C5964j.m2157a(this.image, kuaiGouDSP.image) && C5964j.m2157a(this.rtmp, kuaiGouDSP.rtmp);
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
        StringBuilder T = outline.m3646T("KuaiGouDSP(name=");
        T.append(this.name);
        T.append(", image=");
        T.append(this.image);
        T.append(", rtmp=");
        return outline.m3654L(T, this.rtmp, ')');
    }
}
