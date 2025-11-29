package com.scwang.smartrefresh.layout.p397f;

import android.content.res.Resources;

/* renamed from: com.scwang.smartrefresh.layout.f.b */
/* loaded from: classes.dex */
public class DensityUtil {

    /* renamed from: a */
    public float f17765a = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: a */
    public static int m6490a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static float m6489a(int i) {
        return i / Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public int m6488b(float f) {
        return (int) ((f * this.f17765a) + 0.5f);
    }
}
