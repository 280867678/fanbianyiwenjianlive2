package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouZhiBoPlatformResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoPlatform */
/* loaded from: classes.dex */
public final class KuaiGouZhiBoPlatform {
    private final String anchor;
    private final String image;
    private final String name;
    private final String platform;

    public KuaiGouZhiBoPlatform(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "platform", str2, "name", str3, "image", str4, "anchor");
        this.platform = str;
        this.name = str2;
        this.image = str3;
        this.anchor = str4;
    }

    public static /* synthetic */ KuaiGouZhiBoPlatform copy$default(KuaiGouZhiBoPlatform kuaiGouZhiBoPlatform, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kuaiGouZhiBoPlatform.platform;
        }
        if ((i & 2) != 0) {
            str2 = kuaiGouZhiBoPlatform.name;
        }
        if ((i & 4) != 0) {
            str3 = kuaiGouZhiBoPlatform.image;
        }
        if ((i & 8) != 0) {
            str4 = kuaiGouZhiBoPlatform.anchor;
        }
        return kuaiGouZhiBoPlatform.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.platform;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.image;
    }

    public final String component4() {
        return this.anchor;
    }

    public final KuaiGouZhiBoPlatform copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "platform");
        C5964j.m2153e(str2, "name");
        C5964j.m2153e(str3, "image");
        C5964j.m2153e(str4, "anchor");
        return new KuaiGouZhiBoPlatform(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuaiGouZhiBoPlatform)) {
            return false;
        }
        KuaiGouZhiBoPlatform kuaiGouZhiBoPlatform = (KuaiGouZhiBoPlatform) obj;
        return C5964j.m2157a(this.platform, kuaiGouZhiBoPlatform.platform) && C5964j.m2157a(this.name, kuaiGouZhiBoPlatform.name) && C5964j.m2157a(this.image, kuaiGouZhiBoPlatform.image) && C5964j.m2157a(this.anchor, kuaiGouZhiBoPlatform.anchor);
    }

    public final String getAnchor() {
        return this.anchor;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public int hashCode() {
        return this.anchor.hashCode() + outline.m3647S(this.image, outline.m3647S(this.name, this.platform.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KuaiGouZhiBoPlatform(platform=");
        T.append(this.platform);
        T.append(", name=");
        T.append(this.name);
        T.append(", image=");
        T.append(this.image);
        T.append(", anchor=");
        return outline.m3654L(T, this.anchor, ')');
    }
}
