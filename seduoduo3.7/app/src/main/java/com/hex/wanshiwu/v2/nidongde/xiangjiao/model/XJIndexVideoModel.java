package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJIndexVideoModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJIndexVideoModel */
/* loaded from: classes2.dex */
public final class XJIndexVideoModel {
    @NotNull
    public final List<XJVideoModel> a_vodrows;
    @NotNull
    public final List<XJVideoModel> b_vodrows;
    @NotNull
    public final List<XJVideoModel> c_vodrows;
    @NotNull
    public final List<XJVideoModel> d_vodrows;
    @NotNull
    public final List<XJVideoModel> dayrows;
    @NotNull
    public final List<XJVideoModel> hotrows;
    @NotNull
    public final List<XJVideoModel> latestrows;
    @NotNull
    public final List<XJVideoModel> likerows;
    @NotNull
    public final List<XJVideoModel> tagvodrows;

    public XJIndexVideoModel(@NotNull List<XJVideoModel> dayrows, @NotNull List<XJVideoModel> latestrows, @NotNull List<XJVideoModel> likerows, @NotNull List<XJVideoModel> a_vodrows, @NotNull List<XJVideoModel> b_vodrows, @NotNull List<XJVideoModel> c_vodrows, @NotNull List<XJVideoModel> d_vodrows, @NotNull List<XJVideoModel> tagvodrows, @NotNull List<XJVideoModel> hotrows) {
        Intrinsics.m3923c(dayrows, "dayrows");
        Intrinsics.m3923c(latestrows, "latestrows");
        Intrinsics.m3923c(likerows, "likerows");
        Intrinsics.m3923c(a_vodrows, "a_vodrows");
        Intrinsics.m3923c(b_vodrows, "b_vodrows");
        Intrinsics.m3923c(c_vodrows, "c_vodrows");
        Intrinsics.m3923c(d_vodrows, "d_vodrows");
        Intrinsics.m3923c(tagvodrows, "tagvodrows");
        Intrinsics.m3923c(hotrows, "hotrows");
        this.dayrows = dayrows;
        this.latestrows = latestrows;
        this.likerows = likerows;
        this.a_vodrows = a_vodrows;
        this.b_vodrows = b_vodrows;
        this.c_vodrows = c_vodrows;
        this.d_vodrows = d_vodrows;
        this.tagvodrows = tagvodrows;
        this.hotrows = hotrows;
    }

    @NotNull
    public final List<XJVideoModel> component1() {
        return this.dayrows;
    }

    @NotNull
    public final List<XJVideoModel> component2() {
        return this.latestrows;
    }

    @NotNull
    public final List<XJVideoModel> component3() {
        return this.likerows;
    }

    @NotNull
    public final List<XJVideoModel> component4() {
        return this.a_vodrows;
    }

    @NotNull
    public final List<XJVideoModel> component5() {
        return this.b_vodrows;
    }

    @NotNull
    public final List<XJVideoModel> component6() {
        return this.c_vodrows;
    }

    @NotNull
    public final List<XJVideoModel> component7() {
        return this.d_vodrows;
    }

    @NotNull
    public final List<XJVideoModel> component8() {
        return this.tagvodrows;
    }

    @NotNull
    public final List<XJVideoModel> component9() {
        return this.hotrows;
    }

    @NotNull
    public final XJIndexVideoModel copy(@NotNull List<XJVideoModel> dayrows, @NotNull List<XJVideoModel> latestrows, @NotNull List<XJVideoModel> likerows, @NotNull List<XJVideoModel> a_vodrows, @NotNull List<XJVideoModel> b_vodrows, @NotNull List<XJVideoModel> c_vodrows, @NotNull List<XJVideoModel> d_vodrows, @NotNull List<XJVideoModel> tagvodrows, @NotNull List<XJVideoModel> hotrows) {
        Intrinsics.m3923c(dayrows, "dayrows");
        Intrinsics.m3923c(latestrows, "latestrows");
        Intrinsics.m3923c(likerows, "likerows");
        Intrinsics.m3923c(a_vodrows, "a_vodrows");
        Intrinsics.m3923c(b_vodrows, "b_vodrows");
        Intrinsics.m3923c(c_vodrows, "c_vodrows");
        Intrinsics.m3923c(d_vodrows, "d_vodrows");
        Intrinsics.m3923c(tagvodrows, "tagvodrows");
        Intrinsics.m3923c(hotrows, "hotrows");
        return new XJIndexVideoModel(dayrows, latestrows, likerows, a_vodrows, b_vodrows, c_vodrows, d_vodrows, tagvodrows, hotrows);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJIndexVideoModel)) {
            return false;
        }
        XJIndexVideoModel xJIndexVideoModel = (XJIndexVideoModel) obj;
        return Intrinsics.m3933a(this.dayrows, xJIndexVideoModel.dayrows) && Intrinsics.m3933a(this.latestrows, xJIndexVideoModel.latestrows) && Intrinsics.m3933a(this.likerows, xJIndexVideoModel.likerows) && Intrinsics.m3933a(this.a_vodrows, xJIndexVideoModel.a_vodrows) && Intrinsics.m3933a(this.b_vodrows, xJIndexVideoModel.b_vodrows) && Intrinsics.m3933a(this.c_vodrows, xJIndexVideoModel.c_vodrows) && Intrinsics.m3933a(this.d_vodrows, xJIndexVideoModel.d_vodrows) && Intrinsics.m3933a(this.tagvodrows, xJIndexVideoModel.tagvodrows) && Intrinsics.m3933a(this.hotrows, xJIndexVideoModel.hotrows);
    }

    @NotNull
    public final List<XJVideoModel> getA_vodrows() {
        return this.a_vodrows;
    }

    @NotNull
    public final List<XJVideoModel> getB_vodrows() {
        return this.b_vodrows;
    }

    @NotNull
    public final List<XJVideoModel> getC_vodrows() {
        return this.c_vodrows;
    }

    @NotNull
    public final List<XJVideoModel> getD_vodrows() {
        return this.d_vodrows;
    }

    @NotNull
    public final List<XJVideoModel> getDayrows() {
        return this.dayrows;
    }

    @NotNull
    public final List<XJVideoModel> getHotrows() {
        return this.hotrows;
    }

    @NotNull
    public final List<XJVideoModel> getLatestrows() {
        return this.latestrows;
    }

    @NotNull
    public final List<XJVideoModel> getLikerows() {
        return this.likerows;
    }

    @NotNull
    public final List<XJVideoModel> getTagvodrows() {
        return this.tagvodrows;
    }

    public int hashCode() {
        return (((((((((((((((this.dayrows.hashCode() * 31) + this.latestrows.hashCode()) * 31) + this.likerows.hashCode()) * 31) + this.a_vodrows.hashCode()) * 31) + this.b_vodrows.hashCode()) * 31) + this.c_vodrows.hashCode()) * 31) + this.d_vodrows.hashCode()) * 31) + this.tagvodrows.hashCode()) * 31) + this.hotrows.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJIndexVideoModel(dayrows=" + this.dayrows + ", latestrows=" + this.latestrows + ", likerows=" + this.likerows + ", a_vodrows=" + this.a_vodrows + ", b_vodrows=" + this.b_vodrows + ", c_vodrows=" + this.c_vodrows + ", d_vodrows=" + this.d_vodrows + ", tagvodrows=" + this.tagvodrows + ", hotrows=" + this.hotrows + ')';
    }
}
