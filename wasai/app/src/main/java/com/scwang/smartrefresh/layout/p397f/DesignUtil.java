package com.scwang.smartrefresh.layout.p397f;

import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.view.View;
import android.view.ViewGroup;
import com.scwang.smartrefresh.layout.p392a.RefreshKernel;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.CoordinatorLayoutListener;

/* renamed from: com.scwang.smartrefresh.layout.f.c */
/* loaded from: classes.dex */
public class DesignUtil {
    /* renamed from: a */
    public static void m6487a(View view, RefreshKernel hVar, CoordinatorLayoutListener aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                hVar.mo6536a().mo6529f(false);
                m6486a((ViewGroup) view, hVar.mo6536a(), aVar);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m6486a(ViewGroup viewGroup, final RefreshLayout iVar, final CoordinatorLayoutListener aVar) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof AppBarLayout) {
                ((AppBarLayout) childAt).m25432a(new AppBarLayout.AbstractC0147c() { // from class: com.scwang.smartrefresh.layout.f.c.1
                    @Override // android.support.design.widget.AppBarLayout.AbstractC0145a
                    /* renamed from: a */
                    public void mo6485a(AppBarLayout appBarLayout, int i) {
                        CoordinatorLayoutListener aVar2 = CoordinatorLayoutListener.this;
                        boolean z = true;
                        boolean z2 = i >= 0;
                        if (!iVar.mo6526l() || appBarLayout.getTotalScrollRange() + i > 0) {
                            z = false;
                        }
                        aVar2.mo6499a(z2, z);
                    }
                });
            }
        }
    }
}
