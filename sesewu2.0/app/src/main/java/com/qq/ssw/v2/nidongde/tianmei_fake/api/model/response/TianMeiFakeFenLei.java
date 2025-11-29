package com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TianMeiFakeFenLeiResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLei */
/* loaded from: classes.dex */
public final class TianMeiFakeFenLei {

    /* renamed from: id */
    private final int f2969id;
    private final String image;
    private final String name;

    public TianMeiFakeFenLei(int i, String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "image");
        this.f2969id = i;
        this.name = str;
        this.image = str2;
    }

    public static /* synthetic */ TianMeiFakeFenLei copy$default(TianMeiFakeFenLei tianMeiFakeFenLei, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tianMeiFakeFenLei.f2969id;
        }
        if ((i2 & 2) != 0) {
            str = tianMeiFakeFenLei.name;
        }
        if ((i2 & 4) != 0) {
            str2 = tianMeiFakeFenLei.image;
        }
        return tianMeiFakeFenLei.copy(i, str, str2);
    }

    public final int component1() {
        return this.f2969id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.image;
    }

    public final TianMeiFakeFenLei copy(int i, String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "image");
        return new TianMeiFakeFenLei(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TianMeiFakeFenLei)) {
            return false;
        }
        TianMeiFakeFenLei tianMeiFakeFenLei = (TianMeiFakeFenLei) obj;
        return this.f2969id == tianMeiFakeFenLei.f2969id && C5964j.m2157a(this.name, tianMeiFakeFenLei.name) && C5964j.m2157a(this.image, tianMeiFakeFenLei.image);
    }

    public final int getId() {
        return this.f2969id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.image.hashCode() + outline.m3647S(this.name, Integer.hashCode(this.f2969id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TianMeiFakeFenLei(id=");
        T.append(this.f2969id);
        T.append(", name=");
        T.append(this.name);
        T.append(", image=");
        return outline.m3654L(T, this.image, ')');
    }
}
