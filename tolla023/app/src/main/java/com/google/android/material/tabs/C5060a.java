package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import p063c.p120j.p121a.p168b.p170m.C2584a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.tabs.a */
/* loaded from: classes.dex */
public class C5060a extends C5061b {
    /* renamed from: e */
    private static float m9763e(float f) {
        return (float) (1.0d - Math.cos((f * 3.141592653589793d) / 2.0d));
    }

    /* renamed from: f */
    private static float m9762f(float f) {
        return (float) Math.sin((f * 3.141592653589793d) / 2.0d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.tabs.C5061b
    /* renamed from: c */
    public void mo9759c(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        float m9762f;
        float m9763e;
        RectF m9761a = C5061b.m9761a(tabLayout, view);
        RectF m9761a2 = C5061b.m9761a(tabLayout, view2);
        if (m9761a.left < m9761a2.left) {
            m9762f = m9763e(f);
            m9763e = m9762f(f);
        } else {
            m9762f = m9762f(f);
            m9763e = m9763e(f);
        }
        drawable.setBounds(C2584a.m17776c((int) m9761a.left, (int) m9761a2.left, m9762f), drawable.getBounds().top, C2584a.m17776c((int) m9761a.right, (int) m9761a2.right, m9763e), drawable.getBounds().bottom);
    }
}
