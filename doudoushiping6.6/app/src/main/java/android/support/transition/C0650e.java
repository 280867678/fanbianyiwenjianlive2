package android.support.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* renamed from: android.support.transition.e */
/* loaded from: classes3.dex */
public class C0650e extends AbstractC0644ba {

    /* renamed from: a */
    private float f2700a = 3.0f;

    /* renamed from: a */
    public void m70572a(float f) {
        if (f != 0.0f) {
            this.f2700a = f;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // android.support.transition.AbstractC0615af
    /* renamed from: a */
    public long mo70570a(ViewGroup viewGroup, Transition transition, C0618ah ahVar, C0618ah ahVar2) {
        int i;
        int i2;
        int i3;
        if (ahVar == null && ahVar2 == null) {
            return 0L;
        }
        if (ahVar2 == null || m70578b(ahVar) == 0) {
            i = -1;
        } else {
            ahVar = ahVar2;
            i = 1;
        }
        int c = m70577c(ahVar);
        int d = m70576d(ahVar);
        Rect q = transition.m70756q();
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
        float a = m70571a(c, d, i3, i2) / m70571a(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long d2 = transition.m70770d();
        if (d2 < 0) {
            d2 = 300;
        }
        return Math.round((((float) (d2 * i)) / this.f2700a) * a);
    }

    /* renamed from: a */
    private static float m70571a(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }
}
