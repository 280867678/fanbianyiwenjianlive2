package androidx.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* renamed from: androidx.transition.b */
/* loaded from: classes.dex */
public class CircularPropagation extends VisibilityPropagation {

    /* renamed from: a */
    private float f7390a = 3.0f;

    /* renamed from: a */
    public void m31479a(float f) {
        if (f != 0.0f) {
            this.f7390a = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public long mo31395a(ViewGroup viewGroup, Transition transition, TransitionValues xVar, TransitionValues xVar2) {
        int i;
        int i2;
        int i3;
        if (xVar == null && xVar2 == null) {
            return 0L;
        }
        if (xVar2 == null || m31482b(xVar) == 0) {
            i = -1;
        } else {
            xVar = xVar2;
            i = 1;
        }
        int c = m31481c(xVar);
        int d = m31480d(xVar);
        Rect q = transition.m31612q();
        if (q != null) {
            i3 = q.centerX();
            i2 = q.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int round = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            i2 = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i3 = round;
        }
        float a = m31478a(c, d, i3, i2) / m31478a(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long d2 = transition.m31626d();
        if (d2 < 0) {
            d2 = 300;
        }
        return Math.round((((float) (d2 * i)) / this.f7390a) * a);
    }

    /* renamed from: a */
    private static float m31478a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }
}
