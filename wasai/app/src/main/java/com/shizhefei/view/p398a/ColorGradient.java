package com.shizhefei.view.p398a;

import android.graphics.Color;

/* renamed from: com.shizhefei.view.a.a */
/* loaded from: classes.dex */
public class ColorGradient {

    /* renamed from: a */
    private int f17834a;

    /* renamed from: b */
    private int f17835b;

    /* renamed from: c */
    private int f17836c;

    /* renamed from: d */
    private int[] f17837d;

    /* renamed from: e */
    private int[] f17838e;

    public ColorGradient(int i, int i2, int i3) {
        this.f17834a = i;
        this.f17835b = i2;
        this.f17836c = i3;
        this.f17837d = m6452b(i);
        this.f17838e = m6452b(i2);
    }

    /* renamed from: a */
    public int m6453a(int i) {
        int[] iArr = new int[4];
        int i2 = 0;
        while (true) {
            int[] iArr2 = this.f17838e;
            if (i2 >= iArr2.length) {
                return Color.argb(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            int[] iArr3 = this.f17837d;
            iArr[i2] = (int) (iArr3[i2] + ((((iArr2[i2] - iArr3[i2]) * 1.0d) / this.f17836c) * i));
            i2++;
        }
    }

    /* renamed from: b */
    private int[] m6452b(int i) {
        return new int[]{Color.alpha(i), Color.red(i), Color.green(i), Color.blue(i)};
    }
}
