package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public class TabIndicatorInterpolator {
    /* renamed from: a */
    public static RectF m19829a(@NonNull TabLayout.TabView tabView, @Dimension(unit = 0) int i) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int a = (int) ViewUtils.m20481a(tabView.getContext(), i);
        if (contentWidth >= a) {
            a = contentWidth;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i2 = a / 2;
        return new RectF(left - i2, top - (contentHeight / 2), i2 + left, top + (left / 2));
    }

    /* renamed from: a */
    public static RectF m19828a(TabLayout tabLayout, @Nullable View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.m19793e() || !(view instanceof TabLayout.TabView)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        return m19829a((TabLayout.TabView) view, 24);
    }

    /* renamed from: a */
    public void m19827a(TabLayout tabLayout, View view, @NonNull Drawable drawable) {
        RectF a = m19828a(tabLayout, view);
        drawable.setBounds((int) a.left, drawable.getBounds().top, (int) a.right, drawable.getBounds().bottom);
    }

    /* renamed from: a */
    public void mo19826a(TabLayout tabLayout, View view, View view2, @FloatRange(from = 0.0d, to = 1.0d) float f, @NonNull Drawable drawable) {
        RectF a = m19828a(tabLayout, view);
        RectF a2 = m19828a(tabLayout, view2);
        drawable.setBounds(AnimationUtils.m21828a((int) a.left, (int) a2.left, f), drawable.getBounds().top, AnimationUtils.m21828a((int) a.right, (int) a2.right, f), drawable.getBounds().bottom);
    }
}
