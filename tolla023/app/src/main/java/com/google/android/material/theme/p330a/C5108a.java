package com.google.android.material.theme.p330a;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p006b.p007a.p014o.C0905d;
import p063c.p120j.p121a.p168b.C2573b;

/* renamed from: com.google.android.material.theme.a.a */
/* loaded from: classes.dex */
public class C5108a {

    /* renamed from: a */
    private static final int[] f19684a = {16842752, C2573b.f10920Y};

    /* renamed from: b */
    private static final int[] f19685b = {C2573b.f10901F};

    /* renamed from: a */
    private static int m9538a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f19684a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* renamed from: b */
    private static int m9537b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f19685b, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: c */
    public static Context m9536c(Context context, AttributeSet attributeSet, int i, int i2) {
        int m9537b = m9537b(context, attributeSet, i, i2);
        boolean z = (context instanceof C0905d) && ((C0905d) context).m23701c() == m9537b;
        if (m9537b == 0 || z) {
            return context;
        }
        C0905d c0905d = new C0905d(context, m9537b);
        int m9538a = m9538a(context, attributeSet);
        if (m9538a != 0) {
            c0905d.getTheme().applyStyle(m9538a, true);
        }
        return c0905d;
    }
}
