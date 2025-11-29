package com.transitionseverywhere;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.ViewGroup;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.i */
/* loaded from: classes5.dex */
public class C15884i extends AbstractC15896q {

    /* renamed from: a */
    private static final String f49381a = "SlidePropagation";

    /* renamed from: b */
    private float f49382b = 3.0f;

    /* renamed from: c */
    private int f49383c = 80;

    /* renamed from: a */
    public void m24944a(int i) {
        this.f49383c = i;
    }

    /* renamed from: a */
    public void m24945a(float f) {
        if (f != 0.0f) {
            this.f49382b = f;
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
        C15891n nVar3 = nVar;
        if (nVar3 == null && nVar2 == null) {
            return 0L;
        }
        Rect r = transition.m25071r();
        if (nVar2 == null || m24894b(nVar3) == 0) {
            i = -1;
        } else {
            nVar3 = nVar2;
            i = 1;
        }
        int c = m24893c(nVar3);
        int d = m24892d(nVar3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int round = iArr[0] + Math.round(viewGroup.getTranslationX());
        int round2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = round + viewGroup.getWidth();
        int height = round2 + viewGroup.getHeight();
        if (r != null) {
            i3 = r.centerX();
            i2 = r.centerY();
        } else {
            i3 = (round + width) / 2;
            i2 = (round2 + height) / 2;
        }
        float a = m24943a(viewGroup, c, d, i3, i2, round, round2, width, height) / m24942a(viewGroup);
        long e = transition.m25083e();
        if (e < 0) {
            e = 300;
        }
        return Math.round((((float) (e * i)) / this.f49382b) * a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (com.transitionseverywhere.utils.C15927n.m24796g(r5) != false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (com.transitionseverywhere.utils.C15927n.m24796g(r5) != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
        r0 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
        r0 = 3;
     */
    @android.annotation.SuppressLint({"RtlHardcoded"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int m24943a(android.view.View r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        /*
            r4 = this;
            int r0 = r4.f49383c
            r1 = 5
            r2 = 3
            r3 = 8388611(0x800003, float:1.1754948E-38)
            if (r0 != r3) goto L13
            boolean r5 = com.transitionseverywhere.utils.C15927n.m24796g(r5)
            if (r5 == 0) goto L11
        Lf:
            r0 = 5
            goto L1f
        L11:
            r0 = 3
            goto L1f
        L13:
            r3 = 8388613(0x800005, float:1.175495E-38)
            if (r0 != r3) goto L1f
            boolean r5 = com.transitionseverywhere.utils.C15927n.m24796g(r5)
            if (r5 == 0) goto Lf
            goto L11
        L1f:
            r5 = 0
            if (r0 == r2) goto L45
            if (r0 == r1) goto L3d
            r9 = 48
            if (r0 == r9) goto L35
            r9 = 80
            if (r0 == r9) goto L2d
            goto L4c
        L2d:
            int r7 = r7 - r11
            int r8 = r8 - r6
            int r5 = java.lang.Math.abs(r8)
            int r5 = r5 + r7
            goto L4c
        L35:
            int r13 = r13 - r7
            int r8 = r8 - r6
            int r5 = java.lang.Math.abs(r8)
            int r5 = r5 + r13
            goto L4c
        L3d:
            int r6 = r6 - r10
            int r9 = r9 - r7
            int r5 = java.lang.Math.abs(r9)
            int r5 = r5 + r6
            goto L4c
        L45:
            int r12 = r12 - r6
            int r9 = r9 - r7
            int r5 = java.lang.Math.abs(r9)
            int r5 = r5 + r12
        L4c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.C15884i.m24943a(android.view.View, int, int, int, int, int, int, int, int):int");
    }

    @SuppressLint({"RtlHardcoded"})
    /* renamed from: a */
    private int m24942a(ViewGroup viewGroup) {
        int i = this.f49383c;
        if (i == 3 || i == 5 || i == 8388611 || i == 8388613) {
            return viewGroup.getWidth();
        }
        return viewGroup.getHeight();
    }
}
