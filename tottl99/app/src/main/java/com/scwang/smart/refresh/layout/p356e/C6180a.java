package com.scwang.smart.refresh.layout.p356e;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6162e;
import com.scwang.smart.refresh.layout.p355d.AbstractC6170a;

/* renamed from: com.scwang.smart.refresh.layout.e.a */
/* loaded from: classes.dex */
public class C6180a {

    /* renamed from: com.scwang.smart.refresh.layout.e.a$a */
    /* loaded from: classes.dex */
    static class C6181a implements AppBarLayout.AbstractC4643e {

        /* renamed from: a */
        final /* synthetic */ AbstractC6170a f22958a;

        C6181a(AbstractC6170a abstractC6170a) {
            this.f22958a = abstractC6170a;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4641c
        /* renamed from: a */
        public void mo16199a(AppBarLayout appBarLayout, int i) {
            AbstractC6170a abstractC6170a = this.f22958a;
            boolean z = true;
            boolean z2 = i >= 0;
            if (appBarLayout.getTotalScrollRange() + i > 0) {
                z = false;
            }
            abstractC6170a.mo22432i(z2, z);
        }
    }

    /* renamed from: a */
    public static void m26899a(View view, AbstractC6162e abstractC6162e, AbstractC6170a abstractC6170a) {
        try {
            if (!(view instanceof CoordinatorLayout)) {
                return;
            }
            abstractC6162e.mo22414c().mo22362a(false);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof AppBarLayout) {
                    ((AppBarLayout) childAt).mo16119b(new C6181a(abstractC6170a));
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
