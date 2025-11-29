package com.qq.ssw.v2.nidongde.hongxing.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HXLiveResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveModel */
/* loaded from: classes.dex */
public final class HXLiveModel {

    /* renamed from: id */
    private final int f2765id;
    private final int online_num;
    private final String thumb;
    private final String title;

    public HXLiveModel(int i, String str, String str2, int i2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "thumb");
        this.f2765id = i;
        this.title = str;
        this.thumb = str2;
        this.online_num = i2;
    }

    public static /* synthetic */ HXLiveModel copy$default(HXLiveModel hXLiveModel, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = hXLiveModel.f2765id;
        }
        if ((i3 & 2) != 0) {
            str = hXLiveModel.title;
        }
        if ((i3 & 4) != 0) {
            str2 = hXLiveModel.thumb;
        }
        if ((i3 & 8) != 0) {
            i2 = hXLiveModel.online_num;
        }
        return hXLiveModel.copy(i, str, str2, i2);
    }

    public final int component1() {
        return this.f2765id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.thumb;
    }

    public final int component4() {
        return this.online_num;
    }

    public final HXLiveModel copy(int i, String str, String str2, int i2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "thumb");
        return new HXLiveModel(i, str, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXLiveModel)) {
            return false;
        }
        HXLiveModel hXLiveModel = (HXLiveModel) obj;
        return this.f2765id == hXLiveModel.f2765id && C5964j.m2157a(this.title, hXLiveModel.title) && C5964j.m2157a(this.thumb, hXLiveModel.thumb) && this.online_num == hXLiveModel.online_num;
    }

    public final int getId() {
        return this.f2765id;
    }

    public final int getOnline_num() {
        return this.online_num;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Integer.hashCode(this.online_num) + outline.m3647S(this.thumb, outline.m3647S(this.title, Integer.hashCode(this.f2765id) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HXLiveModel(id=");
        T.append(this.f2765id);
        T.append(", title=");
        T.append(this.title);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", online_num=");
        return outline.m3658H(T, this.online_num, ')');
    }
}
