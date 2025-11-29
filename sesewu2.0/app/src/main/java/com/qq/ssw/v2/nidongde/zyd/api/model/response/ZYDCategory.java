package com.qq.ssw.v2.nidongde.zyd.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ZYDCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCategory */
/* loaded from: classes.dex */
public final class ZYDCategory {

    /* renamed from: id */
    private final int f3096id;
    private final String thumb;
    private final String title;

    public ZYDCategory(int i, String str, String str2) {
        C5964j.m2153e(str, "thumb");
        C5964j.m2153e(str2, "title");
        this.f3096id = i;
        this.thumb = str;
        this.title = str2;
    }

    public static /* synthetic */ ZYDCategory copy$default(ZYDCategory zYDCategory, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = zYDCategory.f3096id;
        }
        if ((i2 & 2) != 0) {
            str = zYDCategory.thumb;
        }
        if ((i2 & 4) != 0) {
            str2 = zYDCategory.title;
        }
        return zYDCategory.copy(i, str, str2);
    }

    public final int component1() {
        return this.f3096id;
    }

    public final String component2() {
        return this.thumb;
    }

    public final String component3() {
        return this.title;
    }

    public final ZYDCategory copy(int i, String str, String str2) {
        C5964j.m2153e(str, "thumb");
        C5964j.m2153e(str2, "title");
        return new ZYDCategory(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZYDCategory)) {
            return false;
        }
        ZYDCategory zYDCategory = (ZYDCategory) obj;
        return this.f3096id == zYDCategory.f3096id && C5964j.m2157a(this.thumb, zYDCategory.thumb) && C5964j.m2157a(this.title, zYDCategory.title);
    }

    public final int getId() {
        return this.f3096id;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + outline.m3647S(this.thumb, Integer.hashCode(this.f3096id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ZYDCategory(id=");
        T.append(this.f3096id);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
