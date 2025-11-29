package com;

import android.graphics.Path;

/* compiled from: ۖۢۖۖۢۢۖۢۖۖۖۢۖۢۖۖۢۢۖۢۢۖۖۖۖۢۢۢۢۖ */
/* renamed from: com.t */
/* loaded from: classes6.dex */
public class C12057t {

    /* renamed from: a */
    public Path f40964a;

    /* renamed from: b */
    public int f40965b;

    /* renamed from: c */
    public int f40966c;

    /* renamed from: d */
    public float f40967d;

    /* renamed from: e */
    public float f40968e;

    /* renamed from: f */
    public float f40969f;

    /* renamed from: g */
    public float f40970g;

    public C12057t(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6) {
        int i7 = (int) (f * 2.0f * i4);
        this.f40965b = i7;
        this.f40966c = i6;
        this.f40970g = f2;
        this.f40967d = i;
        this.f40968e = i2;
        this.f40969f = i3;
        int a = C11458rl.m33513a(1.0f);
        a = a < 1 ? 1 : a;
        int i8 = (int) (this.f40970g * this.f40966c);
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        float f3 = i5 - i8;
        path.lineTo(0.0f, f3);
        for (int i9 = a; i9 < i7; i9 += a) {
            double d = i9;
            Double.isNaN(d);
            Double.isNaN(d);
            double d2 = i7;
            Double.isNaN(d2);
            Double.isNaN(d2);
            path.lineTo(i9, f3 - (i8 * ((float) Math.sin((d * 12.566370614359172d) / d2))));
        }
        float f4 = i7;
        path.lineTo(f4, f3);
        path.lineTo(f4, 0.0f);
        path.close();
        this.f40964a = path;
    }
}
