package androidx.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* compiled from: CircularPropagation.java */
/* loaded from: classes.dex */
public class b extends n0 {

    /* renamed from: d  reason: collision with root package name */
    private float f1987d = 3.0f;

    public void a(float f) {
        if (f != 0.0f) {
            this.f1987d = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // androidx.transition.u
    public long a(ViewGroup viewGroup, Transition transition, w wVar, w wVar2) {
        int i;
        int i2;
        int i3;
        if (wVar == null && wVar2 == null) {
            return 0L;
        }
        if (wVar2 == null || b(wVar) == 0) {
            i = -1;
        } else {
            wVar = wVar2;
            i = 1;
        }
        int c2 = c(wVar);
        int d2 = d(wVar);
        Rect e = transition.e();
        if (e != null) {
            i3 = e.centerX();
            i2 = e.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int round = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            i2 = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i3 = round;
        }
        float a2 = a(c2, d2, i3, i2) / a(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long d3 = transition.d();
        if (d3 < 0) {
            d3 = 300;
        }
        return Math.round((((float) (d3 * i)) / this.f1987d) * a2);
    }

    private static float a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }
}
