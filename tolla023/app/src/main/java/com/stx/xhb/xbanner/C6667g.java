package com.stx.xhb.xbanner;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import java.util.List;
import p006b.p028g.p038l.C1158w;

/* renamed from: com.stx.xhb.xbanner.g */
/* loaded from: classes.dex */
public class C6667g {
    /* renamed from: a */
    public static int m4968a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public static int m4967b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: c */
    public static void m4966c(List<? extends View> list) {
        if (list == null) {
            return;
        }
        for (View view : list) {
            view.setVisibility(0);
            C1158w.m22568q0(view, 1.0f);
            C1158w.m22639D0(view, view.getMeasuredWidth() * 0.5f);
            C1158w.m22637E0(view, view.getMeasuredHeight() * 0.5f);
            C1158w.m22619N0(view, 0.0f);
            C1158w.m22617O0(view, 0.0f);
            C1158w.m22627J0(view, 1.0f);
            C1158w.m22625K0(view, 1.0f);
            C1158w.m22631H0(view, 0.0f);
            C1158w.m22629I0(view, 0.0f);
            C1158w.m22633G0(view, 0.0f);
        }
    }

    /* renamed from: d */
    public static int m4965d(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }
}
