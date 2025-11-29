package com.qq.ssw.v2.nidongde.kuai_gou.api.model.response;

import tencent.p470oc.KuaiGouImgUtil;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: KuaiGouSearchResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouSearchItem */
/* loaded from: classes.dex */
public final class KuaiGouSearchItem {

    /* renamed from: id */
    private final String f2803id;
    private final String name;
    private final String pic;
    private final String video_url;

    public KuaiGouSearchItem(String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "id", str2, "name", str3, "pic", str4, "video_url");
        this.f2803id = str;
        this.name = str2;
        this.pic = str3;
        this.video_url = str4;
    }

    public static /* synthetic */ KuaiGouSearchItem copy$default(KuaiGouSearchItem kuaiGouSearchItem, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kuaiGouSearchItem.f2803id;
        }
        if ((i & 2) != 0) {
            str2 = kuaiGouSearchItem.name;
        }
        if ((i & 4) != 0) {
            str3 = kuaiGouSearchItem.pic;
        }
        if ((i & 8) != 0) {
            str4 = kuaiGouSearchItem.video_url;
        }
        return kuaiGouSearchItem.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.f2803id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.pic;
    }

    public final String component4() {
        return this.video_url;
    }

    public final KuaiGouSearchItem copy(String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "name");
        C5964j.m2153e(str3, "pic");
        C5964j.m2153e(str4, "video_url");
        return new KuaiGouSearchItem(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KuaiGouSearchItem)) {
            return false;
        }
        KuaiGouSearchItem kuaiGouSearchItem = (KuaiGouSearchItem) obj;
        return C5964j.m2157a(this.f2803id, kuaiGouSearchItem.f2803id) && C5964j.m2157a(this.name, kuaiGouSearchItem.name) && C5964j.m2157a(this.pic, kuaiGouSearchItem.pic) && C5964j.m2157a(this.video_url, kuaiGouSearchItem.video_url);
    }

    public final String getId() {
        return this.f2803id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getPicUrl() {
        String a = KuaiGouImgUtil.m5348a(this.pic);
        C5964j.m2154d(a, "pack(pic)");
        return a;
    }

    public final String getVideo_url() {
        return this.video_url;
    }

    public int hashCode() {
        return this.video_url.hashCode() + outline.m3647S(this.pic, outline.m3647S(this.name, this.f2803id.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("KuaiGouSearchItem(id=");
        T.append(this.f2803id);
        T.append(", name=");
        T.append(this.name);
        T.append(", pic=");
        T.append(this.pic);
        T.append(", video_url=");
        return outline.m3654L(T, this.video_url, ')');
    }
}
