package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C4889s;
import com.google.android.material.tabs.TabLayout;
import p063c.p118i.p119a.p166b.p168m.C2560a;

/* renamed from: com.google.android.material.tabs.b */
/* loaded from: classes.dex */
public class C4988b {
    /* renamed from: a */
    public static RectF m8851a(TabLayout tabLayout, View view) {
        return view == null ? new RectF() : (tabLayout.m8912x() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : m8850b((TabLayout.TabView) view, 24);
    }

    /* renamed from: b */
    static RectF m8850b(TabLayout.TabView tabView, int i) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int m9292c = (int) C4889s.m9292c(tabView.getContext(), i);
        if (contentWidth < m9292c) {
            contentWidth = m9292c;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i2 = contentWidth / 2;
        return new RectF(left - i2, top - (contentHeight / 2), i2 + left, top + (left / 2));
    }

    /* renamed from: c */
    public void mo8849c(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF m8851a = m8851a(tabLayout, view);
        RectF m8851a2 = m8851a(tabLayout, view2);
        drawable.setBounds(C2560a.m16769c((int) m8851a.left, (int) m8851a2.left, f), drawable.getBounds().top, C2560a.m16769c((int) m8851a.right, (int) m8851a2.right, f), drawable.getBounds().bottom);
    }

    /* renamed from: d */
    public void m8848d(TabLayout tabLayout, View view, Drawable drawable) {
        RectF m8851a = m8851a(tabLayout, view);
        drawable.setBounds((int) m8851a.left, drawable.getBounds().top, (int) m8851a.right, drawable.getBounds().bottom);
    }
}
