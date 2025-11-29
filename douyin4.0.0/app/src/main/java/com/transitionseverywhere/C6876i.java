package com.transitionseverywhere;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.utils.C6912n;

/* compiled from: SidePropagation.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.i */
/* loaded from: classes2.dex */
public class C6876i extends AbstractC6888q {

    /* renamed from: a */
    private static final String f34710a = "SlidePropagation";

    /* renamed from: b */
    private float f34711b = 3.0f;

    /* renamed from: c */
    private int f34712c = 80;

    /* renamed from: a */
    public void m4542a(int i) {
        this.f34712c = i;
    }

    /* renamed from: a */
    public void m4543a(float f) {
        if (f != 0.0f) {
            this.f34711b = f;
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
        C6883n nVar3 = nVar;
        if (nVar3 == null && nVar2 == null) {
            return 0L;
        }
        Rect r = transition.m4670r();
        if (nVar2 == null || m4492b(nVar3) == 0) {
            i = -1;
        } else {
            nVar3 = nVar2;
            i = 1;
        }
        int c = m4491c(nVar3);
        int d = m4490d(nVar3);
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
        float a = m4541a(viewGroup, c, d, i3, i2, round, round2, width, height) / m4540a(viewGroup);
        long e = transition.m4682e();
        if (e < 0) {
            e = 300;
        }
        return Math.round((((float) (e * i)) / this.f34711b) * a);
    }

    @SuppressLint({"RtlHardcoded"})
    /* renamed from: a */
    private int m4541a(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f34712c;
        if (i9 == 8388611) {
            i9 = C6912n.m4394g(view) ? 5 : 3;
        } else if (i9 == 8388613) {
            i9 = C6912n.m4394g(view) ? 3 : 5;
        }
        if (i9 == 3) {
            return Math.abs(i4 - i2) + (i7 - i);
        } else if (i9 == 5) {
            return Math.abs(i4 - i2) + (i - i5);
        } else if (i9 == 48) {
            return Math.abs(i3 - i) + (i8 - i2);
        } else if (i9 != 80) {
            return 0;
        } else {
            return Math.abs(i3 - i) + (i2 - i6);
        }
    }

    @SuppressLint({"RtlHardcoded"})
    /* renamed from: a */
    private int m4540a(ViewGroup viewGroup) {
        int i = this.f34712c;
        if (i == 3 || i == 5 || i == 8388611 || i == 8388613) {
            return viewGroup.getWidth();
        }
        return viewGroup.getHeight();
    }
}
