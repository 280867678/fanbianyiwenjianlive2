package com.transitionseverywhere;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.ViewGroup;

/* compiled from: SidePropagation.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class i extends q {
    private static final String f = "SlidePropagation";

    /* renamed from: d  reason: collision with root package name */
    private float f9670d = 3.0f;
    private int e = 80;

    public void a(int i) {
        this.e = i;
    }

    public void a(float f2) {
        if (f2 != 0.0f) {
            this.f9670d = f2;
            return;
        }
        throw new IllegalArgumentException("propagationSpeed may not be 0");
    }

    @Override // com.transitionseverywhere.l
    public long a(ViewGroup viewGroup, Transition transition, n nVar, n nVar2) {
        int i;
        int i2;
        int i3;
        n nVar3 = nVar;
        if (nVar3 == null && nVar2 == null) {
            return 0L;
        }
        Rect f2 = transition.f();
        if (nVar2 == null || b(nVar3) == 0) {
            i = -1;
        } else {
            nVar3 = nVar2;
            i = 1;
        }
        int c2 = c(nVar3);
        int d2 = d(nVar3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int round = iArr[0] + Math.round(viewGroup.getTranslationX());
        int round2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = round + viewGroup.getWidth();
        int height = round2 + viewGroup.getHeight();
        if (f2 != null) {
            i3 = f2.centerX();
            i2 = f2.centerY();
        } else {
            i3 = (round + width) / 2;
            i2 = (round2 + height) / 2;
        }
        float a2 = a(viewGroup, c2, d2, i3, i2, round, round2, width, height) / a(viewGroup);
        long e = transition.e();
        if (e < 0) {
            e = 300;
        }
        return Math.round((((float) (e * i)) / this.f9670d) * a2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (com.transitionseverywhere.utils.n.g(r5) != false) goto L_0x0011;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (com.transitionseverywhere.utils.n.g(r5) != false) goto L_0x000f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
        r0 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
        r0 = 3;
     */
    @android.annotation.SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int a(android.view.View r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        /*
            r4 = this;
            int r0 = r4.e
            r1 = 5
            r2 = 3
            r3 = 8388611(0x800003, float:1.1754948E-38)
            if (r0 != r3) goto L_0x0013
            boolean r5 = com.transitionseverywhere.utils.n.g(r5)
            if (r5 == 0) goto L_0x0011
        L_0x000f:
            r0 = 5
            goto L_0x001f
        L_0x0011:
            r0 = 3
            goto L_0x001f
        L_0x0013:
            r3 = 8388613(0x800005, float:1.175495E-38)
            if (r0 != r3) goto L_0x001f
            boolean r5 = com.transitionseverywhere.utils.n.g(r5)
            if (r5 == 0) goto L_0x000f
            goto L_0x0011
        L_0x001f:
            r5 = 0
            if (r0 == r2) goto L_0x0045
            if (r0 == r1) goto L_0x003d
            r9 = 48
            if (r0 == r9) goto L_0x0035
            r9 = 80
            if (r0 == r9) goto L_0x002d
            goto L_0x004c
        L_0x002d:
            int r7 = r7 - r11
            int r8 = r8 - r6
            int r5 = java.lang.Math.abs(r8)
            int r5 = r5 + r7
            goto L_0x004c
        L_0x0035:
            int r13 = r13 - r7
            int r8 = r8 - r6
            int r5 = java.lang.Math.abs(r8)
            int r5 = r5 + r13
            goto L_0x004c
        L_0x003d:
            int r6 = r6 - r10
            int r9 = r9 - r7
            int r5 = java.lang.Math.abs(r9)
            int r5 = r5 + r6
            goto L_0x004c
        L_0x0045:
            int r12 = r12 - r6
            int r9 = r9 - r7
            int r5 = java.lang.Math.abs(r9)
            int r5 = r5 + r12
        L_0x004c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.i.a(android.view.View, int, int, int, int, int, int, int, int):int");
    }

    @SuppressLint({"RtlHardcoded"})
    private int a(ViewGroup viewGroup) {
        int i = this.e;
        if (i == 3 || i == 5 || i == 8388611 || i == 8388613) {
            return viewGroup.getWidth();
        }
        return viewGroup.getHeight();
    }
}
