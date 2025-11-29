package com.transitionseverywhere.utils;

import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Rect;

/* compiled from: RectEvaluator.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.i */
/* loaded from: classes2.dex */
public class C5830i implements TypeEvaluator<Rect> {

    /* renamed from: a */
    private Rect f31132a;

    public C5830i() {
    }

    public C5830i(Rect rect) {
        this.f31132a = rect;
    }

    /* renamed from: a */
    public Rect evaluate(float f, Rect rect, Rect rect2) {
        int i = rect.left + ((int) ((rect2.left - rect.left) * f));
        int i2 = rect.top + ((int) ((rect2.top - rect.top) * f));
        int i3 = rect.right + ((int) ((rect2.right - rect.right) * f));
        int i4 = rect.bottom + ((int) ((rect2.bottom - rect.bottom) * f));
        Rect rect3 = this.f31132a;
        if (rect3 == null) {
            return new Rect(i, i2, i3, i4);
        }
        rect3.set(i, i2, i3, i4);
        return this.f31132a;
    }
}
