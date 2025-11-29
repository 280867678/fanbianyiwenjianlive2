package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.ViewGroup;

/* compiled from: CircularPropagation.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class c extends q {
    private static final String e = "CircularPropagation";

    /* renamed from: d  reason: collision with root package name */
    private float f9660d = 3.0f;

    public void a(float f) {
        if (f != 0.0f) {
            this.f9660d = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // com.transitionseverywhere.l
    public long a(ViewGroup viewGroup, Transition transition, n nVar, n nVar2) {
        int i;
        int i2;
        int i3;
        if (nVar == null && nVar2 == null) {
            return 0L;
        }
        if (nVar2 == null || b(nVar) == 0) {
            i = -1;
        } else {
            nVar = nVar2;
            i = 1;
        }
        int c2 = c(nVar);
        int d2 = d(nVar);
        Rect f = transition.f();
        if (f != null) {
            i3 = f.centerX();
            i2 = f.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int round = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            i2 = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i3 = round;
        }
        double a2 = a(c2, d2, i3, i2) / a(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long e2 = transition.e();
        if (e2 < 0) {
            e2 = 300;
        }
        return Math.round((((float) (e2 * i)) / this.f9660d) * a2);
    }

    private static double a(float f, float f2, float f3, float f4) {
        return Math.hypot(f3 - f, f4 - f2);
    }
}
