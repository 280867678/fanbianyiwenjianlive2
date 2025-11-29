package com.bilibili.boxing_impl;

import androidx.annotation.DrawableRes;
import com.bilibili.boxing.g.b;

/* compiled from: BoxingResHelper.java */
/* loaded from: classes.dex */
public class a {
    @DrawableRes
    public static int a() {
        return b.b().a().b();
    }

    @DrawableRes
    public static int b() {
        int e = b.b().a().e();
        return e > 0 ? e : R.drawable.ic_boxing_checked;
    }

    @DrawableRes
    public static int c() {
        int g = b.b().a().g();
        return g > 0 ? g : R.drawable.shape_boxing_unchecked;
    }
}
