package androidx.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class CircularPropagation extends VisibilityPropagation {

    /* renamed from: b */
    public float f5998b = 3.0f;

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public long mo36487a(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i;
        int i2;
        int i3;
        if (transitionValues == null && transitionValues2 == null) {
            return 0L;
        }
        if (transitionValues2 == null || m36403b(transitionValues) == 0) {
            i = -1;
        } else {
            transitionValues = transitionValues2;
            i = 1;
        }
        int c = m36402c(transitionValues);
        int d = m36401d(transitionValues);
        Rect d2 = transition.m36507d();
        if (d2 != null) {
            i3 = d2.centerX();
            i2 = d2.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int round = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            i2 = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i3 = round;
        }
        float a = m36597a(c, d, i3, i2) / m36597a(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long c2 = transition.m36509c();
        if (c2 < 0) {
            c2 = 300;
        }
        return Math.round((((float) (c2 * i)) / this.f5998b) * a);
    }

    /* renamed from: a */
    public static float m36597a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }
}
