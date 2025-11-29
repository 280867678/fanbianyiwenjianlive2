package com.bilibili.boxing_impl;

import androidx.annotation.DrawableRes;
import com.bilibili.boxing.model.BoxingManager;

/* renamed from: com.bilibili.boxing_impl.a */
/* loaded from: classes.dex */
public class BoxingResHelper {
    @DrawableRes
    /* renamed from: a */
    public static int m31700a() {
        int k = BoxingManager.m31870a().m31866b().m31822k();
        return k > 0 ? k : C1824R.C1825drawable.ic_boxing_checked;
    }

    @DrawableRes
    /* renamed from: b */
    public static int m31699b() {
        int l = BoxingManager.m31870a().m31866b().m31821l();
        return l > 0 ? l : C1824R.C1825drawable.shape_boxing_unchecked;
    }

    @DrawableRes
    /* renamed from: c */
    public static int m31698c() {
        return BoxingManager.m31870a().m31866b().m31820m();
    }
}
