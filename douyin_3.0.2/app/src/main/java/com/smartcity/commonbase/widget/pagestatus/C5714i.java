package com.smartcity.commonbase.widget.pagestatus;

import android.content.Context;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: ViewUtils.java */
/* renamed from: com.smartcity.commonbase.widget.pagestatus.i */
/* loaded from: classes2.dex */
public class C5714i {

    /* renamed from: a */
    private static final String f30698a = "ViewUtils";

    /* renamed from: a */
    public static int[] m4968a(View view) {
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

    /* renamed from: b */
    public static int[] m4967b(View view) {
        View view2;
        int[] a = m4968a(view);
        return (a[0] == 0 && a[1] == 0 && (view2 = (View) view.getParent()) != null) ? m4968a(view2) : a;
    }

    /* renamed from: c */
    public static int[] m4966c(View view) {
        CoordinatorLayout d = m4965d(view);
        if (d == null) {
            return m4967b(view);
        }
        AppBarLayout appBarLayout = null;
        int i = 0;
        while (true) {
            if (i >= d.getChildCount()) {
                break;
            }
            View childAt = d.getChildAt(i);
            if (childAt instanceof AppBarLayout) {
                appBarLayout = (AppBarLayout) childAt;
                break;
            }
            i++;
        }
        return appBarLayout == null ? m4967b(view) : new int[]{d.getWidth(), d.getHeight() - appBarLayout.getHeight()};
    }

    /* renamed from: a */
    public static int m4969a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: d */
    public static CoordinatorLayout m4965d(View view) {
        if (view == null || view.getParent() == null || !(view.getParent() instanceof View)) {
            return null;
        }
        View view2 = (View) view.getParent();
        if (view2 instanceof CoordinatorLayout) {
            return (CoordinatorLayout) view2;
        }
        return m4965d(view2);
    }

    /* renamed from: e */
    public static boolean m4964e(View view) {
        return m4965d(view) != null;
    }
}
