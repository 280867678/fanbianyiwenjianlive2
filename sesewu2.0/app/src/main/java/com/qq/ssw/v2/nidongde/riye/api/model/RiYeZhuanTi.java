package com.qq.ssw.v2.nidongde.riye.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeZhuanTiResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeZhuanTi */
/* loaded from: classes.dex */
public final class RiYeZhuanTi {

    /* renamed from: id */
    private final int f2941id;
    private final String pic;
    private final String title;

    public RiYeZhuanTi(int i, String str, String str2) {
        C5964j.m2153e(str, "pic");
        C5964j.m2153e(str2, "title");
        this.f2941id = i;
        this.pic = str;
        this.title = str2;
    }

    public static /* synthetic */ RiYeZhuanTi copy$default(RiYeZhuanTi riYeZhuanTi, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = riYeZhuanTi.f2941id;
        }
        if ((i2 & 2) != 0) {
            str = riYeZhuanTi.pic;
        }
        if ((i2 & 4) != 0) {
            str2 = riYeZhuanTi.title;
        }
        return riYeZhuanTi.copy(i, str, str2);
    }

    public final int component1() {
        return this.f2941id;
    }

    public final String component2() {
        return this.pic;
    }

    public final String component3() {
        return this.title;
    }

    public final RiYeZhuanTi copy(int i, String str, String str2) {
        C5964j.m2153e(str, "pic");
        C5964j.m2153e(str2, "title");
        return new RiYeZhuanTi(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeZhuanTi)) {
            return false;
        }
        RiYeZhuanTi riYeZhuanTi = (RiYeZhuanTi) obj;
        return this.f2941id == riYeZhuanTi.f2941id && C5964j.m2157a(this.pic, riYeZhuanTi.pic) && C5964j.m2157a(this.title, riYeZhuanTi.title);
    }

    public final int getId() {
        return this.f2941id;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + outline.m3647S(this.pic, Integer.hashCode(this.f2941id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("RiYeZhuanTi(id=");
        T.append(this.f2941id);
        T.append(", pic=");
        T.append(this.pic);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
