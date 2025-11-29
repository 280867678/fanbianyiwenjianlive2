package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: classes.dex */
class C0778r {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m24123a(RecyclerView.C0669a0 c0669a0, AbstractC0771o abstractC0771o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.m24672U() == 0 || c0669a0.m24610b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(layoutManager.m24639o0(view) - layoutManager.m24639o0(view2)) + 1;
        }
        return Math.min(abstractC0771o.mo24140n(), abstractC0771o.mo24150d(view2) - abstractC0771o.mo24147g(view));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m24122b(RecyclerView.C0669a0 c0669a0, AbstractC0771o abstractC0771o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z, boolean z2) {
        if (layoutManager.m24672U() == 0 || c0669a0.m24610b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (c0669a0.m24610b() - Math.max(layoutManager.m24639o0(view), layoutManager.m24639o0(view2))) - 1) : Math.max(0, Math.min(layoutManager.m24639o0(view), layoutManager.m24639o0(view2)));
        if (!z) {
            return max;
        }
        return Math.round((max * (Math.abs(abstractC0771o.mo24150d(view2) - abstractC0771o.mo24147g(view)) / (Math.abs(layoutManager.m24639o0(view) - layoutManager.m24639o0(view2)) + 1))) + (abstractC0771o.mo24141m() - abstractC0771o.mo24147g(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m24121c(RecyclerView.C0669a0 c0669a0, AbstractC0771o abstractC0771o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.m24672U() == 0 || c0669a0.m24610b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c0669a0.m24610b();
        }
        return (int) (((abstractC0771o.mo24150d(view2) - abstractC0771o.mo24147g(view)) / (Math.abs(layoutManager.m24639o0(view) - layoutManager.m24639o0(view2)) + 1)) * c0669a0.m24610b());
    }
}
