package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import p063c.p118i.p119a.p166b.p168m.C2560a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.tabs.a */
/* loaded from: classes.dex */
public class C4987a extends C4988b {
    /* renamed from: e */
    private static float m8853e(float f) {
        return (float) (1.0d - Math.cos((f * 3.141592653589793d) / 2.0d));
    }

    /* renamed from: f */
    private static float m8852f(float f) {
        return (float) Math.sin((f * 3.141592653589793d) / 2.0d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.tabs.C4988b
    /* renamed from: c */
    public void mo8849c(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float m8852f;
        float m8853e;
        RectF m8851a = C4988b.m8851a(tabLayout, view);
        RectF m8851a2 = C4988b.m8851a(tabLayout, view2);
        if (m8851a.left < m8851a2.left) {
            m8852f = m8853e(f);
            m8853e = m8852f(f);
        } else {
            m8852f = m8852f(f);
            m8853e = m8853e(f);
        }
        drawable.setBounds(C2560a.m16769c((int) m8851a.left, (int) m8851a2.left, m8852f), drawable.getBounds().top, C2560a.m16769c((int) m8851a.right, (int) m8851a2.right, m8853e), drawable.getBounds().bottom);
    }
}
