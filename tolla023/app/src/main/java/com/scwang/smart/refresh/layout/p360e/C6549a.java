package com.scwang.smart.refresh.layout.p360e;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6531e;
import com.scwang.smart.refresh.layout.p359d.AbstractC6539a;

/* renamed from: com.scwang.smart.refresh.layout.e.a */
/* loaded from: classes.dex */
public class C6549a {

    /* renamed from: com.scwang.smart.refresh.layout.e.a$a */
    /* loaded from: classes.dex */
    static class C6550a implements AppBarLayout.AbstractC4738e {

        /* renamed from: a */
        final /* synthetic */ AbstractC6539a f25868a;

        C6550a(AbstractC6539a abstractC6539a) {
            this.f25868a = abstractC6539a;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4736c
        /* renamed from: a */
        public void mo5214a(AppBarLayout appBarLayout, int i) {
            AbstractC6539a abstractC6539a = this.f25868a;
            boolean z = true;
            boolean z2 = i >= 0;
            if (appBarLayout.getTotalScrollRange() + i > 0) {
                z = false;
            }
            abstractC6539a.mo5183i(z2, z);
        }
    }

    /* renamed from: a */
    public static void m5215a(View view, AbstractC6531e abstractC6531e, AbstractC6539a abstractC6539a) {
        try {
            if (!(view instanceof CoordinatorLayout)) {
                return;
            }
            abstractC6531e.mo5235c().mo5231a(false);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof AppBarLayout) {
                    ((AppBarLayout) childAt).m11437b(new C6550a(abstractC6539a));
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
