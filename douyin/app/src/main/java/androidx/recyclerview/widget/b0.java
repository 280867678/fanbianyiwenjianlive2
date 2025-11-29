package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ScrollbarHelper.java */
/* loaded from: classes.dex */
public class b0 {
    private b0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(RecyclerView.x xVar, y yVar, View view, View view2, RecyclerView.m mVar, boolean z, boolean z2) {
        int i;
        if (mVar.getChildCount() == 0 || xVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(mVar.getPosition(view), mVar.getPosition(view2));
        int max = Math.max(mVar.getPosition(view), mVar.getPosition(view2));
        if (z2) {
            i = Math.max(0, (xVar.b() - max) - 1);
        } else {
            i = Math.max(0, min);
        }
        if (!z) {
            return i;
        }
        return Math.round((i * (Math.abs(yVar.a(view2) - yVar.d(view)) / (Math.abs(mVar.getPosition(view) - mVar.getPosition(view2)) + 1))) + (yVar.g() - yVar.d(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(RecyclerView.x xVar, y yVar, View view, View view2, RecyclerView.m mVar, boolean z) {
        if (mVar.getChildCount() == 0 || xVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return xVar.b();
        }
        return (int) (((yVar.a(view2) - yVar.d(view)) / (Math.abs(mVar.getPosition(view) - mVar.getPosition(view2)) + 1)) * xVar.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(RecyclerView.x xVar, y yVar, View view, View view2, RecyclerView.m mVar, boolean z) {
        if (mVar.getChildCount() == 0 || xVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(mVar.getPosition(view) - mVar.getPosition(view2)) + 1;
        }
        return Math.min(yVar.h(), yVar.a(view2) - yVar.d(view));
    }
}
