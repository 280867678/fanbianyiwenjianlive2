package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.ViewGroup;

/* compiled from: CircularPropagation.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.c */
/* loaded from: classes2.dex */
public class C6865c extends AbstractC6888q {

    /* renamed from: a */
    private static final String f34666a = "CircularPropagation";

    /* renamed from: b */
    private float f34667b = 3.0f;

    /* renamed from: a */
    public void m4587a(float f) {
        if (f != 0.0f) {
            this.f34667b = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // com.transitionseverywhere.AbstractC6881l
    /* renamed from: a */
    public long mo4508a(ViewGroup viewGroup, Transition transition, C6883n nVar, C6883n nVar2) {
        int i;
        int i2;
        int i3;
        if (nVar == null && nVar2 == null) {
            return 0L;
        }
        if (nVar2 == null || m4492b(nVar) == 0) {
            i = -1;
        } else {
            nVar = nVar2;
            i = 1;
        }
        int c = m4491c(nVar);
        int d = m4490d(nVar);
        Rect r = transition.m4670r();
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
        double a = m4586a(c, d, i3, i2) / m4586a(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long e = transition.m4682e();
        if (e < 0) {
            e = 300;
        }
        return Math.round((((float) (e * i)) / this.f34667b) * a);
    }

    /* renamed from: a */
    private static double m4586a(float f, float f2, float f3, float f4) {
        return Math.hypot(f3 - f, f4 - f2);
    }
}
