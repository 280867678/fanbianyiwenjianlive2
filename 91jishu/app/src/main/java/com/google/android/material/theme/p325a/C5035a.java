package com.google.android.material.theme.p325a;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p006b.p007a.p014o.C0897d;
import p063c.p118i.p119a.p166b.C2549b;

/* renamed from: com.google.android.material.theme.a.a */
/* loaded from: classes.dex */
public class C5035a {

    /* renamed from: a */
    private static final int[] f19511a = {16842752, C2549b.f10892Y};

    /* renamed from: b */
    private static final int[] f19512b = {C2549b.f10873F};

    /* renamed from: a */
    private static int m8628a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f19511a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* renamed from: b */
    private static int m8627b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f19512b, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: c */
    public static Context m8626c(Context context, AttributeSet attributeSet, int i, int i2) {
        int m8627b = m8627b(context, attributeSet, i, i2);
        boolean z = (context instanceof C0897d) && ((C0897d) context).m22656c() == m8627b;
        if (m8627b == 0 || z) {
            return context;
        }
        C0897d c0897d = new C0897d(context, m8627b);
        int m8628a = m8628a(context, attributeSet);
        if (m8628a != 0) {
            c0897d.getTheme().applyStyle(m8628a, true);
        }
        return c0897d;
    }
}
