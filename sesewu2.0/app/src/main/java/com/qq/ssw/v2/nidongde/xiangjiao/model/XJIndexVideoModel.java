package com.qq.ssw.v2.nidongde.xiangjiao.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJIndexVideoModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJIndexVideoModel */
/* loaded from: classes.dex */
public final class XJIndexVideoModel {
    private final List<XJVideoModel> a_vodrows;
    private final List<XJVideoModel> b_vodrows;
    private final List<XJVideoModel> c_vodrows;
    private final List<XJVideoModel> d_vodrows;
    private final List<XJVideoModel> dayrows;
    private final List<XJVideoModel> hotrows;
    private final List<XJVideoModel> latestrows;
    private final List<XJVideoModel> likerows;
    private final List<XJVideoModel> tagvodrows;

    public XJIndexVideoModel(List<XJVideoModel> list, List<XJVideoModel> list2, List<XJVideoModel> list3, List<XJVideoModel> list4, List<XJVideoModel> list5, List<XJVideoModel> list6, List<XJVideoModel> list7, List<XJVideoModel> list8, List<XJVideoModel> list9) {
        C5964j.m2153e(list, "dayrows");
        C5964j.m2153e(list2, "latestrows");
        C5964j.m2153e(list3, "likerows");
        C5964j.m2153e(list4, "a_vodrows");
        C5964j.m2153e(list5, "b_vodrows");
        C5964j.m2153e(list6, "c_vodrows");
        C5964j.m2153e(list7, "d_vodrows");
        C5964j.m2153e(list8, "tagvodrows");
        C5964j.m2153e(list9, "hotrows");
        this.dayrows = list;
        this.latestrows = list2;
        this.likerows = list3;
        this.a_vodrows = list4;
        this.b_vodrows = list5;
        this.c_vodrows = list6;
        this.d_vodrows = list7;
        this.tagvodrows = list8;
        this.hotrows = list9;
    }

    public final List<XJVideoModel> component1() {
        return this.dayrows;
    }

    public final List<XJVideoModel> component2() {
        return this.latestrows;
    }

    public final List<XJVideoModel> component3() {
        return this.likerows;
    }

    public final List<XJVideoModel> component4() {
        return this.a_vodrows;
    }

    public final List<XJVideoModel> component5() {
        return this.b_vodrows;
    }

    public final List<XJVideoModel> component6() {
        return this.c_vodrows;
    }

    public final List<XJVideoModel> component7() {
        return this.d_vodrows;
    }

    public final List<XJVideoModel> component8() {
        return this.tagvodrows;
    }

    public final List<XJVideoModel> component9() {
        return this.hotrows;
    }

    public final XJIndexVideoModel copy(List<XJVideoModel> list, List<XJVideoModel> list2, List<XJVideoModel> list3, List<XJVideoModel> list4, List<XJVideoModel> list5, List<XJVideoModel> list6, List<XJVideoModel> list7, List<XJVideoModel> list8, List<XJVideoModel> list9) {
        C5964j.m2153e(list, "dayrows");
        C5964j.m2153e(list2, "latestrows");
        C5964j.m2153e(list3, "likerows");
        C5964j.m2153e(list4, "a_vodrows");
        C5964j.m2153e(list5, "b_vodrows");
        C5964j.m2153e(list6, "c_vodrows");
        C5964j.m2153e(list7, "d_vodrows");
        C5964j.m2153e(list8, "tagvodrows");
        C5964j.m2153e(list9, "hotrows");
        return new XJIndexVideoModel(list, list2, list3, list4, list5, list6, list7, list8, list9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJIndexVideoModel)) {
            return false;
        }
        XJIndexVideoModel xJIndexVideoModel = (XJIndexVideoModel) obj;
        return C5964j.m2157a(this.dayrows, xJIndexVideoModel.dayrows) && C5964j.m2157a(this.latestrows, xJIndexVideoModel.latestrows) && C5964j.m2157a(this.likerows, xJIndexVideoModel.likerows) && C5964j.m2157a(this.a_vodrows, xJIndexVideoModel.a_vodrows) && C5964j.m2157a(this.b_vodrows, xJIndexVideoModel.b_vodrows) && C5964j.m2157a(this.c_vodrows, xJIndexVideoModel.c_vodrows) && C5964j.m2157a(this.d_vodrows, xJIndexVideoModel.d_vodrows) && C5964j.m2157a(this.tagvodrows, xJIndexVideoModel.tagvodrows) && C5964j.m2157a(this.hotrows, xJIndexVideoModel.hotrows);
    }

    public final List<XJVideoModel> getA_vodrows() {
        return this.a_vodrows;
    }

    public final List<XJVideoModel> getB_vodrows() {
        return this.b_vodrows;
    }

    public final List<XJVideoModel> getC_vodrows() {
        return this.c_vodrows;
    }

    public final List<XJVideoModel> getD_vodrows() {
        return this.d_vodrows;
    }

    public final List<XJVideoModel> getDayrows() {
        return this.dayrows;
    }

    public final List<XJVideoModel> getHotrows() {
        return this.hotrows;
    }

    public final List<XJVideoModel> getLatestrows() {
        return this.latestrows;
    }

    public final List<XJVideoModel> getLikerows() {
        return this.likerows;
    }

    public final List<XJVideoModel> getTagvodrows() {
        return this.tagvodrows;
    }

    public int hashCode() {
        return this.hotrows.hashCode() + outline.m3632d0(this.tagvodrows, outline.m3632d0(this.d_vodrows, outline.m3632d0(this.c_vodrows, outline.m3632d0(this.b_vodrows, outline.m3632d0(this.a_vodrows, outline.m3632d0(this.likerows, outline.m3632d0(this.latestrows, this.dayrows.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJIndexVideoModel(dayrows=");
        T.append(this.dayrows);
        T.append(", latestrows=");
        T.append(this.latestrows);
        T.append(", likerows=");
        T.append(this.likerows);
        T.append(", a_vodrows=");
        T.append(this.a_vodrows);
        T.append(", b_vodrows=");
        T.append(this.b_vodrows);
        T.append(", c_vodrows=");
        T.append(this.c_vodrows);
        T.append(", d_vodrows=");
        T.append(this.d_vodrows);
        T.append(", tagvodrows=");
        T.append(this.tagvodrows);
        T.append(", hotrows=");
        return outline.m3651O(T, this.hotrows, ')');
    }
}
