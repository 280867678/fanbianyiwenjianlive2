package com.gen.p031mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.gen.p031mh.webapp_extensions.utils.DeviceUtils;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.PlayerAdsSizeLayoutUtils */
/* loaded from: classes7.dex */
public class PlayerAdsSizeLayoutUtils {
    public static void onLayout(boolean z, boolean z2, Context context, View view) {
        int i;
        int i2;
        int i3;
        if (!z || z2) {
            i = Math.min((int) DeviceUtils.getScreenWidth(context), (int) DeviceUtils.getScreenHeight(context));
        } else {
            i = Math.max((int) DeviceUtils.getScreenWidth(context), (int) DeviceUtils.getScreenHeight(context));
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
                layoutParams.setMargins(0, 0, 0, ((int) (DeviceUtils.getScreenHeight(context) / 2.0f)) - (i3 / 2));
            } else {
                layoutParams.setMargins(0, 0, 0, (int) DeviceUtils.dpToPixel(context, 20.0f));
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

    public static void onLayoutOtherAds(boolean z, Context context, View view) {
        int i;
        int i2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (z) {
            i = (int) DeviceUtils.dpToPixel(context, 200.0f);
            i2 = (int) DeviceUtils.dpToPixel(context, 112.0f);
            layoutParams.setMargins(0, 0, (int) DeviceUtils.dpToPixel(context, 13.0f), 0);
        } else {
            i = (int) DeviceUtils.dpToPixel(context, 147.0f);
            i2 = (int) DeviceUtils.dpToPixel(context, 83.0f);
            layoutParams.setMargins(0, 0, (int) DeviceUtils.dpToPixel(context, 13.0f), 0);
        }
        layoutParams.height = i2;
        layoutParams.width = i;
        view.setLayoutParams(layoutParams);
    }
}
