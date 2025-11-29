package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C4962s;
import com.google.android.material.tabs.TabLayout;
import p063c.p120j.p121a.p168b.p170m.C2584a;

/* renamed from: com.google.android.material.tabs.b */
/* loaded from: classes.dex */
public class C5061b {
    /* renamed from: a */
    public static RectF m9761a(TabLayout tabLayout, View view) {
        return view == null ? new RectF() : (tabLayout.m9822x() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : m9760b((TabLayout.TabView) view, 24);
    }

    /* renamed from: b */
    static RectF m9760b(TabLayout.TabView tabView, int i) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int m10202c = (int) C4962s.m10202c(tabView.getContext(), i);
        if (contentWidth < m10202c) {
            contentWidth = m10202c;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i2 = contentWidth / 2;
        return new RectF(left - i2, top - (contentHeight / 2), i2 + left, top + (left / 2));
    }

    /* renamed from: c */
    public void mo9759c(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF m9761a = m9761a(tabLayout, view);
        RectF m9761a2 = m9761a(tabLayout, view2);
        drawable.setBounds(C2584a.m17776c((int) m9761a.left, (int) m9761a2.left, f), drawable.getBounds().top, C2584a.m17776c((int) m9761a.right, (int) m9761a2.right, f), drawable.getBounds().bottom);
    }

    /* renamed from: d */
    public void m9758d(TabLayout tabLayout, View view, Drawable drawable) {
        RectF m9761a = m9761a(tabLayout, view);
        drawable.setBounds((int) m9761a.left, drawable.getBounds().top, (int) m9761a.right, drawable.getBounds().bottom);
    }
}
