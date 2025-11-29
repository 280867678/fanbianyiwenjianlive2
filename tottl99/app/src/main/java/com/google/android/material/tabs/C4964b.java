package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C4865s;
import com.google.android.material.tabs.TabLayout;
import p063c.p118i.p119a.p166b.p168m.C2542a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.tabs.b */
/* loaded from: classes.dex */
public class C4964b {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static RectF m22236a(TabLayout tabLayout, View view) {
        return view == null ? new RectF() : (tabLayout.mo18011x() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : m22237b((TabLayout.TabView) view, 24);
    }

    /* renamed from: b */
    static RectF m22237b(TabLayout.TabView tabView, int i) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int m21733c = (int) C4865s.m21733c(tabView.getContext(), i);
        if (contentWidth < m21733c) {
            contentWidth = m21733c;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i2 = contentWidth / 2;
        return new RectF(left - i2, top - (contentHeight / 2), i2 + left, top + (left / 2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo18061c(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF m22236a = m22236a(tabLayout, view);
        RectF m22236a2 = m22236a(tabLayout, view2);
        drawable.setBounds(C2542a.m12643c((int) m22236a.left, (int) m22236a2.left, f), drawable.getBounds().top, C2542a.m12643c((int) m22236a.right, (int) m22236a2.right, f), drawable.getBounds().bottom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo18062d(TabLayout tabLayout, View view, Drawable drawable) {
        RectF m22236a = m22236a(tabLayout, view);
        drawable.setBounds((int) m22236a.left, drawable.getBounds().top, (int) m22236a.right, drawable.getBounds().bottom);
    }
}
