package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: classes.dex */
class C0771r {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m23121a(RecyclerView.C0669a0 c0669a0, AbstractC0764o abstractC0764o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.m23638U() == 0 || c0669a0.m23576b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(layoutManager.m23605o0(view) - layoutManager.m23605o0(view2)) + 1;
        }
        return Math.min(abstractC0764o.mo23138n(), abstractC0764o.mo23148d(view2) - abstractC0764o.mo23145g(view));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m23120b(RecyclerView.C0669a0 c0669a0, AbstractC0764o abstractC0764o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z, boolean z2) {
        if (layoutManager.m23638U() == 0 || c0669a0.m23576b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (c0669a0.m23576b() - Math.max(layoutManager.m23605o0(view), layoutManager.m23605o0(view2))) - 1) : Math.max(0, Math.min(layoutManager.m23605o0(view), layoutManager.m23605o0(view2)));
        if (!z) {
            return max;
        }
        return Math.round((max * (Math.abs(abstractC0764o.mo23148d(view2) - abstractC0764o.mo23145g(view)) / (Math.abs(layoutManager.m23605o0(view) - layoutManager.m23605o0(view2)) + 1))) + (abstractC0764o.mo23139m() - abstractC0764o.mo23145g(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m23119c(RecyclerView.C0669a0 c0669a0, AbstractC0764o abstractC0764o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.m23638U() == 0 || c0669a0.m23576b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c0669a0.m23576b();
        }
        return (int) (((abstractC0764o.mo23148d(view2) - abstractC0764o.mo23145g(view)) / (Math.abs(layoutManager.m23605o0(view) - layoutManager.m23605o0(view2)) + 1)) * c0669a0.m23576b());
    }
}
