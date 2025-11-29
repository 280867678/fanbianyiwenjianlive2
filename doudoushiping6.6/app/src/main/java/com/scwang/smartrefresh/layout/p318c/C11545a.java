package com.scwang.smartrefresh.layout.p318c;

import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.view.View;
import android.view.ViewGroup;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p317b.AbstractC11538a;

/* renamed from: com.scwang.smartrefresh.layout.c.a */
/* loaded from: classes4.dex */
public class C11545a {
    /* renamed from: a */
    public static void m33317a(View view, AbstractC11535i iVar, final AbstractC11538a aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                iVar.mo33399a().mo33331q(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: com.scwang.smartrefresh.layout.c.a.1
                            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
                            public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                                AbstractC11538a aVar2 = AbstractC11538a.this;
                                boolean z = true;
                                boolean z2 = i >= 0;
                                if (appBarLayout.getTotalScrollRange() + i > 0) {
                                    z = false;
                                }
                                aVar2.mo33260a(z2, z);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
