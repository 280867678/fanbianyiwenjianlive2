package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeZhuanTiResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTi */
/* loaded from: classes.dex */
public final class TianMeiFakeZhuanTi {
    private final String h_image;

    /* renamed from: id */
    private final int f2971id;
    private final String name;

    public TianMeiFakeZhuanTi(int i, String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "h_image");
        this.f2971id = i;
        this.name = str;
        this.h_image = str2;
    }

    public static /* synthetic */ TianMeiFakeZhuanTi copy$default(TianMeiFakeZhuanTi tianMeiFakeZhuanTi, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tianMeiFakeZhuanTi.f2971id;
        }
        if ((i2 & 2) != 0) {
            str = tianMeiFakeZhuanTi.name;
        }
        if ((i2 & 4) != 0) {
            str2 = tianMeiFakeZhuanTi.h_image;
        }
        return tianMeiFakeZhuanTi.copy(i, str, str2);
    }

    public final int component1() {
        return this.f2971id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.h_image;
    }

    public final TianMeiFakeZhuanTi copy(int i, String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "h_image");
        return new TianMeiFakeZhuanTi(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TianMeiFakeZhuanTi)) {
            return false;
        }
        TianMeiFakeZhuanTi tianMeiFakeZhuanTi = (TianMeiFakeZhuanTi) obj;
        return this.f2971id == tianMeiFakeZhuanTi.f2971id && C5964j.m2157a(this.name, tianMeiFakeZhuanTi.name) && C5964j.m2157a(this.h_image, tianMeiFakeZhuanTi.h_image);
    }

    public final String getH_image() {
        return this.h_image;
    }

    public final int getId() {
        return this.f2971id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.h_image.hashCode() + outline.m3647S(this.name, Integer.hashCode(this.f2971id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TianMeiFakeZhuanTi(id=");
        T.append(this.f2971id);
        T.append(", name=");
        T.append(this.name);
        T.append(", h_image=");
        return outline.m3654L(T, this.h_image, ')');
    }
}
