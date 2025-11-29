package com.google.android.material.theme.p326a;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p006b.p007a.p014o.C0879d;
import p063c.p118i.p119a.p166b.C2531b;

/* renamed from: com.google.android.material.theme.a.a */
/* loaded from: classes.dex */
public class C5011a {

    /* renamed from: a */
    private static final int[] f19498a = {16842752, C2531b.f10886Y};

    /* renamed from: b */
    private static final int[] f19499b = {C2531b.f10867F};

    /* renamed from: a */
    private static int m22458a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f19498a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* renamed from: b */
    private static int m22459b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f19499b, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: c */
    public static Context m22460c(Context context, AttributeSet attributeSet, int i, int i2) {
        int m22459b = m22459b(context, attributeSet, i, i2);
        boolean z = (context instanceof C0879d) && ((C0879d) context).mo5161c() == m22459b;
        if (m22459b == 0 || z) {
            return context;
        }
        C0879d c0879d = new C0879d(context, m22459b);
        int m22458a = m22458a(context, attributeSet);
        if (m22458a != 0) {
            c0879d.getTheme().applyStyle(m22458a, true);
        }
        return c0879d;
    }
}
