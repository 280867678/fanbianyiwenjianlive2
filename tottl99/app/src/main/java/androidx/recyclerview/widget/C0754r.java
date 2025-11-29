package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: classes.dex */
class C0754r {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m4388a(RecyclerView.C0652a0 c0652a0, AbstractC0747o abstractC0747o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.mo3956U() == 0 || c0652a0.mo4027b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(layoutManager.mo3994o0(view) - layoutManager.mo3994o0(view2)) + 1;
        }
        return Math.min(abstractC0747o.mo4542n(), abstractC0747o.mo4532d(view2) - abstractC0747o.mo4535g(view));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m4389b(RecyclerView.C0652a0 c0652a0, AbstractC0747o abstractC0747o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z, boolean z2) {
        if (layoutManager.mo3956U() == 0 || c0652a0.mo4027b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (c0652a0.mo4027b() - Math.max(layoutManager.mo3994o0(view), layoutManager.mo3994o0(view2))) - 1) : Math.max(0, Math.min(layoutManager.mo3994o0(view), layoutManager.mo3994o0(view2)));
        if (!z) {
            return max;
        }
        return Math.round((max * (Math.abs(abstractC0747o.mo4532d(view2) - abstractC0747o.mo4535g(view)) / (Math.abs(layoutManager.mo3994o0(view) - layoutManager.mo3994o0(view2)) + 1))) + (abstractC0747o.mo4541m() - abstractC0747o.mo4535g(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m4390c(RecyclerView.C0652a0 c0652a0, AbstractC0747o abstractC0747o, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.mo3956U() == 0 || c0652a0.mo4027b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c0652a0.mo4027b();
        }
        return (int) (((abstractC0747o.mo4532d(view2) - abstractC0747o.mo4535g(view)) / (Math.abs(layoutManager.mo3994o0(view) - layoutManager.mo3994o0(view2)) + 1)) * c0652a0.mo4027b());
    }
}
