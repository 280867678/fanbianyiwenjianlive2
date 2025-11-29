package com.qq.ssw.v2.nidongde.yingtao.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: YTActress.kt */
/* renamed from: com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTActress */
/* loaded from: classes.dex */
public final class YTActress {

    /* renamed from: id */
    private final int f3086id;
    private final String title;

    public YTActress(int i, String str) {
        C5964j.m2153e(str, "title");
        this.f3086id = i;
        this.title = str;
    }

    public static /* synthetic */ YTActress copy$default(YTActress yTActress, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yTActress.f3086id;
        }
        if ((i2 & 2) != 0) {
            str = yTActress.title;
        }
        return yTActress.copy(i, str);
    }

    public final int component1() {
        return this.f3086id;
    }

    public final String component2() {
        return this.title;
    }

    public final YTActress copy(int i, String str) {
        C5964j.m2153e(str, "title");
        return new YTActress(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTActress)) {
            return false;
        }
        YTActress yTActress = (YTActress) obj;
        return this.f3086id == yTActress.f3086id && C5964j.m2157a(this.title, yTActress.title);
    }

    public final int getId() {
        return this.f3086id;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + (Integer.hashCode(this.f3086id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("YTActress(id=");
        T.append(this.f3086id);
        T.append(", title=");
        return outline.m3654L(T, this.title, ')');
    }
}
