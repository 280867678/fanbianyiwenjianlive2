package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.ViewGroup;

/* compiled from: CircularPropagation.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.c */
/* loaded from: classes2.dex */
public class C5793c extends AbstractC5816q {

    /* renamed from: a */
    private static final String f31033a = "CircularPropagation";

    /* renamed from: b */
    private float f31034b = 3.0f;

    /* renamed from: a */
    public void m4671a(float f) {
        if (f != 0.0f) {
            this.f31034b = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // com.transitionseverywhere.AbstractC5809l
    /* renamed from: a */
    public long mo4592a(ViewGroup viewGroup, Transition transition, C5811n nVar, C5811n nVar2) {
        int i;
        int i2;
        int i3;
        if (nVar == null && nVar2 == null) {
            return 0L;
        }
        if (nVar2 == null || m4576b(nVar) == 0) {
            i = -1;
        } else {
            nVar = nVar2;
            i = 1;
        }
        int c = m4575c(nVar);
        int d = m4574d(nVar);
        Rect r = transition.m4754r();
        if (r != null) {
            i3 = r.centerX();
            i2 = r.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int round = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            i2 = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i3 = round;
        }
        double a = m4670a(c, d, i3, i2) / m4670a(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long e = transition.m4766e();
        if (e < 0) {
            e = 300;
        }
        return Math.round((((float) (e * i)) / this.f31034b) * a);
    }

    /* renamed from: a */
    private static double m4670a(float f, float f2, float f3, float f4) {
        return Math.hypot(f3 - f, f4 - f2);
    }
}
