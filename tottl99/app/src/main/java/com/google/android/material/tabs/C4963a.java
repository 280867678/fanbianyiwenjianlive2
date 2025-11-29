package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import p063c.p118i.p119a.p166b.p168m.C2542a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.tabs.a */
/* loaded from: classes.dex */
public class C4963a extends C4964b {
    /* renamed from: e */
    private static float m22233e(float f) {
        return (float) (1.0d - Math.cos((f * 3.141592653589793d) / 2.0d));
    }

    /* renamed from: f */
    private static float m22234f(float f) {
        return (float) Math.sin((f * 3.141592653589793d) / 2.0d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.tabs.C4964b
    /* renamed from: c */
    public void mo18061c(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float m22234f;
        float m22233e;
        RectF m22236a = C4964b.m22236a(tabLayout, view);
        RectF m22236a2 = C4964b.m22236a(tabLayout, view2);
        if (m22236a.left < m22236a2.left) {
            m22234f = m22233e(f);
            m22233e = m22234f(f);
        } else {
            m22234f = m22234f(f);
            m22233e = m22233e(f);
        }
        drawable.setBounds(C2542a.m12643c((int) m22236a.left, (int) m22236a2.left, m22234f), drawable.getBounds().top, C2542a.m12643c((int) m22236a.right, (int) m22236a2.right, m22233e), drawable.getBounds().bottom);
    }
}
