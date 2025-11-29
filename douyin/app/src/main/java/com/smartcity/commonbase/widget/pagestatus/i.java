package com.smartcity.commonbase.widget.pagestatus;

import android.content.Context;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: ViewUtils.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9601a = "ViewUtils";

    public static int a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int[] b(View view) {
        CoordinatorLayout a2 = a(view);
        if (a2 == null) {
            return c(view);
        }
        AppBarLayout appBarLayout = null;
        int i = 0;
        while (true) {
            if (i >= a2.getChildCount()) {
                break;
            }
            View childAt = a2.getChildAt(i);
            if (childAt instanceof AppBarLayout) {
                appBarLayout = (AppBarLayout) childAt;
                break;
            }
            i++;
        }
        return appBarLayout == null ? c(view) : new int[]{a2.getWidth(), a2.getHeight() - appBarLayout.getHeight()};
    }

    public static int[] c(View view) {
        View view2;
        int[] d2 = d(view);
        return (d2[0] == 0 && d2[1] == 0 && (view2 = (View) view.getParent()) != null) ? d(view2) : d2;
    }

    public static int[] d(View view) {
        int[] iArr = {view.getWidth(), view.getHeight()};
        if (iArr[0] == 0 || iArr[1] == 0) {
            try {
                view.measure(0, 0);
            } catch (Exception unused) {
            }
            iArr[0] = view.getMeasuredWidth();
            iArr[1] = view.getMeasuredHeight();
        }
        return iArr;
    }

    public static boolean e(View view) {
        return a(view) != null;
    }

    public static CoordinatorLayout a(View view) {
        if (view == null || view.getParent() == null || !(view.getParent() instanceof View)) {
            return null;
        }
        View view2 = (View) view.getParent();
        if (view2 instanceof CoordinatorLayout) {
            return (CoordinatorLayout) view2;
        }
        return a(view2);
    }
}
