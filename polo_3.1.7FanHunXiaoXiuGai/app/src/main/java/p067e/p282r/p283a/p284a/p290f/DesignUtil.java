package p067e.p282r.p283a.p284a.p290f;

import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.view.View;
import android.view.ViewGroup;
import p067e.p282r.p283a.p284a.p285a.RefreshKernel;
import p067e.p282r.p283a.p284a.p289e.CoordinatorLayoutListener;

/* renamed from: e.r.a.a.f.a */
/* loaded from: classes.dex */
public class DesignUtil {

    /* compiled from: DesignUtil.java */
    /* renamed from: e.r.a.a.f.a$a */
    /* loaded from: classes.dex */
    public static class C4767a implements AppBarLayout.OnOffsetChangedListener {

        /* renamed from: a */
        public final /* synthetic */ CoordinatorLayoutListener f17405a;

        public C4767a(CoordinatorLayoutListener aVar) {
            this.f17405a = aVar;
        }

        @Override // android.support.design.widget.AppBarLayout.OnOffsetChangedListener, android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            CoordinatorLayoutListener aVar = this.f17405a;
            boolean z = true;
            boolean z2 = i >= 0;
            if (appBarLayout.getTotalScrollRange() + i > 0) {
                z = false;
            }
            aVar.onCoordinatorUpdate(z2, z);
        }
    }

    /* renamed from: a */
    public static void m4719a(View view, RefreshKernel iVar, CoordinatorLayoutListener aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                iVar.getRefreshLayout().setEnableNestedScroll(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new C4767a(aVar));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
