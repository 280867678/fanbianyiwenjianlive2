package com.scwang.smartrefresh.layout.p290c;

import android.content.res.Resources;

/* renamed from: com.scwang.smartrefresh.layout.c.b */
/* loaded from: classes2.dex */
public class DensityUtil {

    /* renamed from: a */
    public float f29817a = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: a */
    public static int m5885a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static float m5884a(int i) {
        return i / Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public int m5883b(float f) {
        return (int) ((f * this.f29817a) + 0.5f);
    }

    /* renamed from: b */
    public float m5882b(int i) {
        return i / this.f29817a;
    }
}
