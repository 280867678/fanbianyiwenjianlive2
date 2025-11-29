package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.ViewGroup;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.c */
/* loaded from: classes5.dex */
public class C15871c extends AbstractC15896q {

    /* renamed from: a */
    private static final String f49337a = "CircularPropagation";

    /* renamed from: b */
    private float f49338b = 3.0f;

    /* renamed from: a */
    public void m24989a(float f) {
        if (f != 0.0f) {
            this.f49338b = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // com.transitionseverywhere.AbstractC15889l
    /* renamed from: a */
    public long mo24910a(ViewGroup viewGroup, Transition transition, C15891n nVar, C15891n nVar2) {
        int i;
        int i2;
        int i3;
        int[] iArr;
        if (nVar == null && nVar2 == null) {
            return 0L;
        }
        if (nVar2 == null || m24894b(nVar) == 0) {
            i = -1;
        } else {
            nVar = nVar2;
            i = 1;
        }
        int c = m24893c(nVar);
        int d = m24892d(nVar);
        Rect r = transition.m25071r();
        if (r != null) {
            i3 = r.centerX();
            i2 = r.centerY();
        } else {
            viewGroup.getLocationOnScreen(new int[2]);
            int round = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            i2 = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i3 = round;
        }
        double a = m24988a(c, d, i3, i2) / m24988a(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long e = transition.m25083e();
        if (e < 0) {
            e = 300;
        }
        double d2 = ((float) (e * i)) / this.f49338b;
        Double.isNaN(d2);
        return Math.round(d2 * a);
    }

    /* renamed from: a */
    private static double m24988a(float f, float f2, float f3, float f4) {
        return Math.hypot(f3 - f, f4 - f2);
    }
}
