package in.srain.cube.views.ptr;

import android.os.Build;
import android.view.View;
import android.widget.AbsListView;

/* loaded from: classes2.dex */
public abstract class PtrDefaultHandler implements PtrHandler {
    /* renamed from: a */
    public static boolean m5927a(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            return view.canScrollVertically(-1);
        }
        if (!(view instanceof AbsListView)) {
            return view.getScrollY() > 0;
        }
        AbsListView absListView = (AbsListView) view;
        return absListView.getChildCount() > 0 && (absListView.getFirstVisiblePosition() > 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop());
    }

    /* renamed from: b */
    public static boolean m5926b(PtrFrameLayout ptrFrameLayout, View view, View view2) {
        return !m5927a(view);
    }

    @Override // in.srain.cube.views.ptr.PtrHandler
    /* renamed from: a */
    public boolean mo5886a(PtrFrameLayout ptrFrameLayout, View view, View view2) {
        return m5926b(ptrFrameLayout, view, view2);
    }
}
