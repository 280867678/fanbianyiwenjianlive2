package com.scwang.smartrefresh.layout.d;

import android.content.res.Resources;

/* compiled from: DensityUtil.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public float f9426a = Resources.getSystem().getDisplayMetrics().density;

    public static int b(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public int a(float f) {
        return (int) ((f * this.f9426a) + 0.5f);
    }

    public static float b(int i) {
        return i / Resources.getSystem().getDisplayMetrics().density;
    }

    public float a(int i) {
        return i / this.f9426a;
    }
}
