package com.qq.ssw.v2.nidongde.wqsq.api.model.response;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: WQSQCategory.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCategory */
/* loaded from: classes.dex */
public final class WQSQCategory {

    /* renamed from: id */
    private final int f3017id;
    private final String pic_url;
    private final String title;

    public WQSQCategory(int i, String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "pic_url");
        this.f3017id = i;
        this.title = str;
        this.pic_url = str2;
    }

    public static /* synthetic */ WQSQCategory copy$default(WQSQCategory wQSQCategory, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wQSQCategory.f3017id;
        }
        if ((i2 & 2) != 0) {
            str = wQSQCategory.title;
        }
        if ((i2 & 4) != 0) {
            str2 = wQSQCategory.pic_url;
        }
        return wQSQCategory.copy(i, str, str2);
    }

    public final int component1() {
        return this.f3017id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.pic_url;
    }

    public final WQSQCategory copy(int i, String str, String str2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "pic_url");
        return new WQSQCategory(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQCategory)) {
            return false;
        }
        WQSQCategory wQSQCategory = (WQSQCategory) obj;
        return this.f3017id == wQSQCategory.f3017id && C5964j.m2157a(this.title, wQSQCategory.title) && C5964j.m2157a(this.pic_url, wQSQCategory.pic_url);
    }

    public final int getId() {
        return this.f3017id;
    }

    public final String getPic_url() {
        return this.pic_url;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.pic_url.hashCode() + outline.m3647S(this.title, Integer.hashCode(this.f3017id) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WQSQCategory(id=");
        T.append(this.f3017id);
        T.append(", title=");
        T.append(this.title);
        T.append(", pic_url=");
        return outline.m3654L(T, this.pic_url, ')');
    }
}
