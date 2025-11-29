package tencent.p683v8;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.v8.b */
/* loaded from: classes.dex */
public class TabIndicatorInterpolator {
    /* renamed from: a */
    public static RectF m2292a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.f2388B || !(view instanceof TabLayout.TabView)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        TabLayout.TabView tabView = (TabLayout.TabView) view;
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int A = (int) AnimatorSetCompat.m2380A(tabView.getContext(), 24);
        if (contentWidth < A) {
            contentWidth = A;
        }
        int right = (tabView.getRight() + tabView.getLeft()) / 2;
        int bottom = (tabView.getBottom() + tabView.getTop()) / 2;
        int i = contentWidth / 2;
        return new RectF(right - i, bottom - (contentHeight / 2), i + right, (right / 2) + bottom);
    }

    /* renamed from: b */
    public void mo2291b(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF a = m2292a(tabLayout, view);
        RectF a2 = m2292a(tabLayout, view2);
        drawable.setBounds(AnimationUtils.m2381c((int) a.left, (int) a2.left, f), drawable.getBounds().top, AnimationUtils.m2381c((int) a.right, (int) a2.right, f), drawable.getBounds().bottom);
    }
}
