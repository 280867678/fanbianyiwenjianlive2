package com.bilibili.boxing_impl;

import androidx.annotation.DrawableRes;
import com.bilibili.boxing.model.BoxingManager;

/* renamed from: com.bilibili.boxing_impl.a */
/* loaded from: classes.dex */
public class BoxingResHelper {
    @DrawableRes
    /* renamed from: a */
    public static int m27821a() {
        int i = BoxingManager.m28020a().m28016b().m27977i();
        return i > 0 ? i : C1612R.C1613drawable.ic_boxing_checked;
    }

    @DrawableRes
    /* renamed from: b */
    public static int m27820b() {
        int j = BoxingManager.m28020a().m28016b().m27975j();
        return j > 0 ? j : C1612R.C1613drawable.shape_boxing_unchecked;
    }

    @DrawableRes
    /* renamed from: c */
    public static int m27819c() {
        return BoxingManager.m28020a().m28016b().m27974k();
    }
}
