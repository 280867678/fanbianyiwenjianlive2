package com.jaren.lib.view;

import android.animation.TypeEvaluator;

/* compiled from: ArgbEvaluator.java */
/* renamed from: com.jaren.lib.view.a */
/* loaded from: classes2.dex */
public class C4717a implements TypeEvaluator {

    /* renamed from: a */
    private static final C4717a f26762a = new C4717a();

    /* renamed from: a */
    public static C4717a m14586a() {
        return f26762a;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f, Object obj, Object obj2) {
        int intValue = ((Integer) obj).intValue();
        int i = (intValue >> 24) & 255;
        int i2 = (intValue >> 16) & 255;
        int i3 = (intValue >> 8) & 255;
        int i4 = intValue & 255;
        int intValue2 = ((Integer) obj2).intValue();
        return Integer.valueOf(((i + ((int) ((((intValue2 >> 24) & 255) - i) * f))) << 24) | ((i2 + ((int) ((((intValue2 >> 16) & 255) - i2) * f))) << 16) | ((i3 + ((int) ((((intValue2 >> 8) & 255) - i3) * f))) << 8) | (i4 + ((int) (f * ((intValue2 & 255) - i4)))));
    }
}
