package com.stx.xhb.xbanner;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import java.util.List;
import p006b.p028g.p038l.C1150w;

/* renamed from: com.stx.xhb.xbanner.g */
/* loaded from: classes.dex */
public class C6325g {
    /* renamed from: a */
    public static int m4839a(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public static int m4838b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: c */
    public static void m4837c(List<? extends View> list) {
        if (list == null) {
            return;
        }
        for (View view : list) {
            view.setVisibility(0);
            C1150w.m21523q0(view, 1.0f);
            C1150w.m21594D0(view, view.getMeasuredWidth() * 0.5f);
            C1150w.m21592E0(view, view.getMeasuredHeight() * 0.5f);
            C1150w.m21574N0(view, 0.0f);
            C1150w.m21572O0(view, 0.0f);
            C1150w.m21582J0(view, 1.0f);
            C1150w.m21580K0(view, 1.0f);
            C1150w.m21586H0(view, 0.0f);
            C1150w.m21584I0(view, 0.0f);
            C1150w.m21588G0(view, 0.0f);
        }
    }

    /* renamed from: d */
    public static int m4836d(Context context, float f) {
        return (int) TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }
}
