package com.google.android.exoplayer2.util;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* renamed from: com.google.android.exoplayer2.util.lr */
/* loaded from: classes3.dex */
public class C1614lr {

    /* renamed from: com.google.android.exoplayer2.util.lr$OooO00o */
    /* loaded from: classes3.dex */
    public class OooO00o implements AppBarLayout.OnOffsetChangedListener {
        public final /* synthetic */ AbstractC2120zq OooO00o;

        public OooO00o(AbstractC2120zq zqVar) {
            this.OooO00o = zqVar;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            AbstractC2120zq zqVar = this.OooO00o;
            boolean z = true;
            boolean z2 = i >= 0;
            if (appBarLayout.getTotalScrollRange() + i > 0) {
                z = false;
            }
            zqVar.OooO(z2, z);
        }
    }

    public static void OooO00o(View view, AbstractC1937uq uqVar, AbstractC2120zq zqVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                uqVar.OooO0OO().OooO00o(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new OooO00o(zqVar));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
