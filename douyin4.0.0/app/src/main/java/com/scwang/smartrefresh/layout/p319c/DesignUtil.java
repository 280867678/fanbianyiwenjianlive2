package com.scwang.smartrefresh.layout.p319c;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.p317a.RefreshKernel;
import com.scwang.smartrefresh.layout.p318b.CoordinatorLayoutListener;

/* renamed from: com.scwang.smartrefresh.layout.c.c */
/* loaded from: classes2.dex */
public class DesignUtil {
    /* renamed from: a */
    public static void m5802a(View view, RefreshKernel iVar, CoordinatorLayoutListener aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                iVar.mo5890a().mo5824q(false);
                m5801a((ViewGroup) view, aVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m5801a(ViewGroup viewGroup, final CoordinatorLayoutListener aVar) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof AppBarLayout) {
                ((AppBarLayout) childAt).m18076a(new AppBarLayout.AbstractC4220b() { // from class: com.scwang.smartrefresh.layout.c.c.1
                    @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4220b, com.google.android.material.appbar.AppBarLayout.AbstractC4219a
                    /* renamed from: a */
                    public void mo5800a(AppBarLayout appBarLayout, int i) {
                        CoordinatorLayoutListener aVar2 = CoordinatorLayoutListener.this;
                        boolean z = true;
                        boolean z2 = i >= 0;
                        if (appBarLayout.getTotalScrollRange() + i > 0) {
                            z = false;
                        }
                        aVar2.mo5745a(z2, z);
                    }
                });
            }
        }
    }
}
