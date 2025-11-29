package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class ScrollbarHelper {
    /* renamed from: a */
    public static int m37182a(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z, boolean z2) {
        int i;
        if (layoutManager.m37324e() == 0 || state.m37206a() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(layoutManager.m37306l(view), layoutManager.m37306l(view2));
        int max = Math.max(layoutManager.m37306l(view), layoutManager.m37306l(view2));
        if (z2) {
            i = Math.max(0, (state.m37206a() - max) - 1);
        } else {
            i = Math.max(0, min);
        }
        if (!z) {
            return i;
        }
        return Math.round((i * (Math.abs(orientationHelper.mo37609a(view2) - orientationHelper.mo37603d(view)) / (Math.abs(layoutManager.m37306l(view) - layoutManager.m37306l(view2)) + 1))) + (orientationHelper.mo37600f() - orientationHelper.mo37603d(view)));
    }

    /* renamed from: b */
    public static int m37181b(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.m37324e() == 0 || state.m37206a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return state.m37206a();
        }
        return (int) (((orientationHelper.mo37609a(view2) - orientationHelper.mo37603d(view)) / (Math.abs(layoutManager.m37306l(view) - layoutManager.m37306l(view2)) + 1)) * state.m37206a());
    }

    /* renamed from: a */
    public static int m37183a(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z) {
        if (layoutManager.m37324e() == 0 || state.m37206a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(layoutManager.m37306l(view) - layoutManager.m37306l(view2)) + 1;
        }
        return Math.min(orientationHelper.mo37598g(), orientationHelper.mo37609a(view2) - orientationHelper.mo37603d(view));
    }
}
