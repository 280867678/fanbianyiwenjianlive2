package com.scwang.smartrefresh.layout.d;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smartrefresh.layout.b.i;

/* compiled from: DesignUtil.java */
/* loaded from: classes2.dex */
public class c {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DesignUtil.java */
    /* loaded from: classes2.dex */
    public static class a implements AppBarLayout.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.scwang.smartrefresh.layout.c.a f9427a;

        a(com.scwang.smartrefresh.layout.c.a aVar) {
            this.f9427a = aVar;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c, com.google.android.material.appbar.AppBarLayout.b
        public void a(AppBarLayout appBarLayout, int i) {
            com.scwang.smartrefresh.layout.c.a aVar = this.f9427a;
            boolean z = true;
            boolean z2 = i >= 0;
            if (appBarLayout.getTotalScrollRange() + i > 0) {
                z = false;
            }
            aVar.a(z2, z);
        }
    }

    public static void a(View view, i iVar, com.scwang.smartrefresh.layout.c.a aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                iVar.c().u(false);
                a((ViewGroup) view, aVar);
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(ViewGroup viewGroup, com.scwang.smartrefresh.layout.c.a aVar) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof AppBarLayout) {
                ((AppBarLayout) childAt).a((AppBarLayout.c) new a(aVar));
            }
        }
    }
}
