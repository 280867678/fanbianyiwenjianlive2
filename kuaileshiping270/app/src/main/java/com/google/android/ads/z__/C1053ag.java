package com.google.android.ads.z__;

import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;

/* renamed from: com.google.android.ads.z__.ag */
/* loaded from: classes8.dex */
public class C1053ag {
    /* renamed from: a */
    private static Long m1015a(View view) {
        long j;
        View view2;
        if (view == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 11) {
            return -2L;
        }
        long j2 = Long.MAX_VALUE;
        Object obj = view;
        while (true) {
            if (!(obj instanceof View)) {
                j = j2;
                break;
            }
            j2 = Math.min(j2, Math.round(100.0f * view2.getAlpha()));
            obj = ((View) obj).getParent();
            if (j2 <= 0) {
                j = j2;
                break;
            }
        }
        if (j < 0) {
            j = 0;
        }
        return Long.valueOf(j);
    }

    /* renamed from: a */
    public static String m1014a(View view, DisplayMetrics displayMetrics, boolean z) {
        C1060g gVar = new C1060g();
        gVar.f1164a = m1015a(view);
        if (z) {
            if (displayMetrics == null) {
                gVar.f1167d = -2L;
            } else {
                gVar.f1167d = Long.valueOf(displayMetrics.density * 100.0f);
            }
            if (displayMetrics == null || displayMetrics.density == 0.0f) {
                gVar.f1165b = Long.valueOf(view.getHeight());
                gVar.f1166c = Long.valueOf(view.getWidth());
            }
        }
        if (!(displayMetrics == null || displayMetrics.density == 0.0f)) {
            gVar.f1165b = Long.valueOf(Math.round(view.getHeight() / displayMetrics.density));
            gVar.f1166c = Long.valueOf(Math.round(view.getWidth() / displayMetrics.density));
        }
        return gVar.toString();
    }
}
