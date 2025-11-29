package android.support.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* renamed from: android.support.transition.aa */
/* loaded from: classes3.dex */
public class C0597aa extends AbstractC0644ba {

    /* renamed from: a */
    private float f2588a = 3.0f;

    /* renamed from: b */
    private int f2589b = 80;

    /* renamed from: a */
    public void m70661a(int i) {
        this.f2589b = i;
    }

    /* renamed from: a */
    public void m70662a(float f) {
        if (f != 0.0f) {
            this.f2588a = f;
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
        C0618ah ahVar3 = ahVar;
        if (ahVar3 == null && ahVar2 == null) {
            return 0L;
        }
        Rect q = transition.m70756q();
        if (ahVar2 == null || m70578b(ahVar3) == 0) {
            i = -1;
        } else {
            ahVar3 = ahVar2;
            i = 1;
        }
        int c = m70577c(ahVar3);
        int d = m70576d(ahVar3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int round = iArr[0] + Math.round(viewGroup.getTranslationX());
        int round2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = round + viewGroup.getWidth();
        int height = round2 + viewGroup.getHeight();
        if (q != null) {
            i3 = q.centerX();
            i2 = q.centerY();
        } else {
            i3 = (round + width) / 2;
            i2 = (round2 + height) / 2;
        }
        float a = m70660a(viewGroup, c, d, i3, i2, round, round2, width, height) / m70659a(viewGroup);
        long d2 = transition.m70770d();
        if (d2 < 0) {
            d2 = 300;
        }
        return Math.round((((float) (d2 * i)) / this.f2588a) * a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
        if (r4 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
        if (r4 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
        r0 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
        r0 = 3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m70660a(android.view.View r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15) {
        /*
            r6 = this;
            int r0 = r6.f2589b
            r1 = 5
            r2 = 3
            r3 = 0
            r4 = 1
            r5 = 8388611(0x800003, float:1.1754948E-38)
            if (r0 != r5) goto L19
            int r7 = android.support.p019v4.view.ViewCompat.getLayoutDirection(r7)
            if (r7 != r4) goto L12
            goto L13
        L12:
            r4 = 0
        L13:
            if (r4 == 0) goto L17
        L15:
            r0 = 5
            goto L29
        L17:
            r0 = 3
            goto L29
        L19:
            r5 = 8388613(0x800005, float:1.175495E-38)
            if (r0 != r5) goto L29
            int r7 = android.support.p019v4.view.ViewCompat.getLayoutDirection(r7)
            if (r7 != r4) goto L25
            goto L26
        L25:
            r4 = 0
        L26:
            if (r4 == 0) goto L15
            goto L17
        L29:
            if (r0 == r2) goto L51
            if (r0 == r1) goto L48
            r7 = 48
            if (r0 == r7) goto L3f
            r7 = 80
            if (r0 == r7) goto L36
            goto L59
        L36:
            int r9 = r9 - r13
            int r10 = r10 - r8
            int r7 = java.lang.Math.abs(r10)
            int r3 = r9 + r7
            goto L59
        L3f:
            int r15 = r15 - r9
            int r10 = r10 - r8
            int r7 = java.lang.Math.abs(r10)
            int r3 = r15 + r7
            goto L59
        L48:
            int r8 = r8 - r12
            int r11 = r11 - r9
            int r7 = java.lang.Math.abs(r11)
            int r3 = r8 + r7
            goto L59
        L51:
            int r14 = r14 - r8
            int r11 = r11 - r9
            int r7 = java.lang.Math.abs(r11)
            int r3 = r14 + r7
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.transition.C0597aa.m70660a(android.view.View, int, int, int, int, int, int, int, int):int");
    }

    /* renamed from: a */
    private int m70659a(ViewGroup viewGroup) {
        int i = this.f2589b;
        if (i == 3 || i == 5 || i == 8388611 || i == 8388613) {
            return viewGroup.getWidth();
        }
        return viewGroup.getHeight();
    }
}
