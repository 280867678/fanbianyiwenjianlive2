package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.ab */
/* loaded from: classes.dex */
public class ScrollbarHelper {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m36443a(RecyclerView.C0956q qVar, OrientationHelper yVar, View view, View view2, RecyclerView.AbstractC0938f fVar, boolean z, boolean z2) {
        int i;
        if (fVar.getChildCount() == 0 || qVar.m36629h() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(fVar.getPosition(view), fVar.getPosition(view2));
        int max = Math.max(fVar.getPosition(view), fVar.getPosition(view2));
        if (z2) {
            i = Math.max(0, (qVar.m36629h() - max) - 1);
        } else {
            i = Math.max(0, min);
        }
        if (!z) {
            return i;
        }
        return Math.round((i * (Math.abs(yVar.mo36011b(view2) - yVar.mo36013a(view)) / (Math.abs(fVar.getPosition(view) - fVar.getPosition(view2)) + 1))) + (yVar.mo36009d() - yVar.mo36013a(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m36444a(RecyclerView.C0956q qVar, OrientationHelper yVar, View view, View view2, RecyclerView.AbstractC0938f fVar, boolean z) {
        if (fVar.getChildCount() == 0 || qVar.m36629h() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(fVar.getPosition(view) - fVar.getPosition(view2)) + 1;
        }
        return Math.min(yVar.mo36003g(), yVar.mo36011b(view2) - yVar.mo36013a(view));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m36442b(RecyclerView.C0956q qVar, OrientationHelper yVar, View view, View view2, RecyclerView.AbstractC0938f fVar, boolean z) {
        if (fVar.getChildCount() == 0 || qVar.m36629h() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return qVar.m36629h();
        }
        return (int) (((yVar.mo36011b(view2) - yVar.mo36013a(view)) / (Math.abs(fVar.getPosition(view) - fVar.getPosition(view2)) + 1)) * qVar.m36629h());
    }

    private ScrollbarHelper() {
    }
}
