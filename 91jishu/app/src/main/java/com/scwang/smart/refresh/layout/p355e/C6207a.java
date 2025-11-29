package com.scwang.smart.refresh.layout.p355e;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6189e;
import com.scwang.smart.refresh.layout.p354d.AbstractC6197a;

/* renamed from: com.scwang.smart.refresh.layout.e.a */
/* loaded from: classes.dex */
public class C6207a {

    /* renamed from: com.scwang.smart.refresh.layout.e.a$a */
    /* loaded from: classes.dex */
    static class C6208a implements AppBarLayout.AbstractC4665e {

        /* renamed from: a */
        final /* synthetic */ AbstractC6197a f25110a;

        C6208a(AbstractC6197a abstractC6197a) {
            this.f25110a = abstractC6197a;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4663c
        /* renamed from: a */
        public void mo5087a(AppBarLayout appBarLayout, int i) {
            AbstractC6197a abstractC6197a = this.f25110a;
            boolean z = true;
            boolean z2 = i >= 0;
            if (appBarLayout.getTotalScrollRange() + i > 0) {
                z = false;
            }
            abstractC6197a.mo5056i(z2, z);
        }
    }

    /* renamed from: a */
    public static void m5088a(View view, AbstractC6189e abstractC6189e, AbstractC6197a abstractC6197a) {
        try {
            if (!(view instanceof CoordinatorLayout)) {
                return;
            }
            abstractC6189e.mo5108c().mo5104a(false);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof AppBarLayout) {
                    ((AppBarLayout) childAt).m10527b(new C6208a(abstractC6197a));
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
