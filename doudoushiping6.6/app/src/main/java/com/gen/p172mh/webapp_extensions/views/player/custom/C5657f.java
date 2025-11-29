package com.gen.p172mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.gen.p172mh.webapp_extensions.utils.C5450c;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.f */
/* loaded from: classes4.dex */
public class C5657f {
    /* renamed from: a */
    public static void m51706a(boolean z, boolean z2, Context context, View view) {
        int i;
        int i2;
        int i3;
        if (!z || z2) {
            i = Math.min((int) C5450c.m52102c(context), (int) C5450c.m52103b(context));
        } else {
            i = Math.max((int) C5450c.m52102c(context), (int) C5450c.m52103b(context));
        }
        int i4 = (i / 16) * 9;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (z) {
            double d = (i4 / 9) * 16;
            Double.isNaN(d);
            i2 = (int) (d * 0.65d);
            double d2 = i4;
            Double.isNaN(d2);
            i3 = (int) (d2 * 0.65d);
            if (z2) {
                double d3 = i2;
                Double.isNaN(d3);
                i2 = (int) (d3 * 1.3d);
                double d4 = i3;
                Double.isNaN(d4);
                i3 = (int) (d4 * 1.3d);
                layoutParams.setMargins(0, 0, 0, ((int) (C5450c.m52103b(context) / 2.0f)) - (i3 / 2));
            } else {
                layoutParams.setMargins(0, 0, 0, (int) C5450c.m52105a(context, 20.0f));
            }
        } else {
            double d5 = i;
            Double.isNaN(d5);
            i2 = (int) (d5 * 0.65d);
            i3 = (i2 / 16) * 9;
            layoutParams.setMargins(0, 0, 0, 0);
        }
        layoutParams.height = i3;
        layoutParams.width = i2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public static void m51707a(boolean z, Context context, View view) {
        int i;
        int i2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (z) {
            i = (int) C5450c.m52105a(context, 200.0f);
            i2 = (int) C5450c.m52105a(context, 112.0f);
            layoutParams.setMargins(0, 0, (int) C5450c.m52105a(context, 13.0f), 0);
        } else {
            i = (int) C5450c.m52105a(context, 147.0f);
            i2 = (int) C5450c.m52105a(context, 83.0f);
            layoutParams.setMargins(0, 0, (int) C5450c.m52105a(context, 13.0f), 0);
        }
        layoutParams.height = i2;
        layoutParams.width = i;
        view.setLayoutParams(layoutParams);
    }
}
