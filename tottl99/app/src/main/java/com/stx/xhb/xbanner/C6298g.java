package com.stx.xhb.xbanner;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import java.util.List;
import p006b.p028g.p038l.C1132w;

/* renamed from: com.stx.xhb.xbanner.g */
/* loaded from: classes.dex */
public class C6298g {
    /* renamed from: a */
    public static int m27206a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public static int m27207b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: c */
    public static void m27208c(List<? extends View> list) {
        if (list == null) {
            return;
        }
        for (View view : list) {
            view.setVisibility(0);
            C1132w.m6325q0(view, 1.0f);
            C1132w.m6254D0(view, view.getMeasuredWidth() * 0.5f);
            C1132w.m6256E0(view, view.getMeasuredHeight() * 0.5f);
            C1132w.m6274N0(view, 0.0f);
            C1132w.m6276O0(view, 0.0f);
            C1132w.m6266J0(view, 1.0f);
            C1132w.m6268K0(view, 1.0f);
            C1132w.m6262H0(view, 0.0f);
            C1132w.m6264I0(view, 0.0f);
            C1132w.m6260G0(view, 0.0f);
        }
    }

    /* renamed from: d */
    public static int m27209d(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }
}
