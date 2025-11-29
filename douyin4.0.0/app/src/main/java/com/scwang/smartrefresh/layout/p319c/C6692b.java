package com.scwang.smartrefresh.layout.p319c;

import android.content.res.Resources;

/* compiled from: DensityUtil.java */
/* renamed from: com.scwang.smartrefresh.layout.c.b */
/* loaded from: classes2.dex */
public class C6692b {

    /* renamed from: a */
    public float f33450a = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: a */
    public static int m5806a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static float m5805a(int i) {
        return i / Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public int m5804b(float f) {
        return (int) ((f * this.f33450a) + 0.5f);
    }

    /* renamed from: b */
    public float m5803b(int i) {
        return i / this.f33450a;
    }
}
