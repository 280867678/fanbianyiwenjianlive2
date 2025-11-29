package com.scwang.smartrefresh.layout.p290c;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.p288a.RefreshKernel;
import com.scwang.smartrefresh.layout.p289b.CoordinatorLayoutListener;

/* renamed from: com.scwang.smartrefresh.layout.c.c */
/* loaded from: classes2.dex */
public class DesignUtil {
    /* renamed from: a */
    public static void m5881a(View view, RefreshKernel iVar, CoordinatorLayoutListener aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                iVar.mo5969a().mo5903q(false);
                m5880a((ViewGroup) view, aVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m5880a(ViewGroup viewGroup, final CoordinatorLayoutListener aVar) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof AppBarLayout) {
                ((AppBarLayout) childAt).m15491a(new AppBarLayout.AbstractC3857b() { // from class: com.scwang.smartrefresh.layout.c.c.1
                    @Override // com.google.android.material.appbar.AppBarLayout.AbstractC3857b, com.google.android.material.appbar.AppBarLayout.AbstractC3856a
                    /* renamed from: a */
                    public void mo5879a(AppBarLayout appBarLayout, int i) {
                        CoordinatorLayoutListener aVar2 = CoordinatorLayoutListener.this;
                        boolean z = true;
                        boolean z2 = i >= 0;
                        if (appBarLayout.getTotalScrollRange() + i > 0) {
                            z = false;
                        }
                        aVar2.mo5824a(z2, z);
                    }
                });
            }
        }
    }
}
