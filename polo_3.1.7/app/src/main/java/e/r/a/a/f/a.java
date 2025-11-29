package e.r.a.a.f;

import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.view.View;
import android.view.ViewGroup;
import e.r.a.a.a.i;

/* compiled from: DesignUtil.java */
/* loaded from: classes.dex */
public class a {

    /* compiled from: DesignUtil.java */
    /* renamed from: e.r.a.a.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0121a implements AppBarLayout.OnOffsetChangedListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e.r.a.a.e.a f11650a;

        public C0121a(e.r.a.a.e.a aVar) {
            this.f11650a = aVar;
        }

        @Override // android.support.design.widget.AppBarLayout.OnOffsetChangedListener, android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int i2) {
            e.r.a.a.e.a aVar = this.f11650a;
            boolean z = true;
            boolean z2 = i2 >= 0;
            if (appBarLayout.getTotalScrollRange() + i2 > 0) {
                z = false;
            }
            aVar.onCoordinatorUpdate(z2, z);
        }
    }

    public static void a(View view, i iVar, e.r.a.a.e.a aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                iVar.getRefreshLayout().setEnableNestedScroll(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new C0121a(aVar));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
