package com.qq.ssw.v2.nidongde.xiongmao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoVideoClassifyResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassify */
/* loaded from: classes.dex */
public final class XiongMaoVideoClassify {

    /* renamed from: id */
    private final int f3062id;
    private final String images;
    private final String name;

    public XiongMaoVideoClassify(int i, String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "images");
        this.f3062id = i;
        this.name = str;
        this.images = str2;
    }

    public static /* synthetic */ XiongMaoVideoClassify copy$default(XiongMaoVideoClassify xiongMaoVideoClassify, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiongMaoVideoClassify.f3062id;
        }
        if ((i2 & 2) != 0) {
            str = xiongMaoVideoClassify.name;
        }
        if ((i2 & 4) != 0) {
            str2 = xiongMaoVideoClassify.images;
        }
        return xiongMaoVideoClassify.copy(i, str, str2);
    }

    public final int component1() {
        return this.f3062id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.images;
    }

    public final XiongMaoVideoClassify copy(int i, String str, String str2) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "images");
        return new XiongMaoVideoClassify(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoVideoClassify)) {
            return false;
        }
        XiongMaoVideoClassify xiongMaoVideoClassify = (XiongMaoVideoClassify) obj;
        return this.f3062id == xiongMaoVideoClassify.f3062id && C5964j.m2157a(this.name, xiongMaoVideoClassify.name) && C5964j.m2157a(this.images, xiongMaoVideoClassify.images);
    }

    public final int getId() {
        return this.f3062id;
    }

    public final String getImages() {
        return this.images;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.images.hashCode() + outline.m3647S(this.name, Integer.hashCode(this.f3062id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XiongMaoVideoClassify(id=");
        T.append(this.f3062id);
        T.append(", name=");
        T.append(this.name);
        T.append(", images=");
        return outline.m3654L(T, this.images, ')');
    }
}
