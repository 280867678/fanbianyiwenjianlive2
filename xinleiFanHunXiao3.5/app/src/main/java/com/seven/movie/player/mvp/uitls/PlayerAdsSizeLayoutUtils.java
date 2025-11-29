package com.seven.movie.player.mvp.uitls;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.jess.arms.utils.DeviceUtils;

/* loaded from: classes3.dex */
public class PlayerAdsSizeLayoutUtils {
    public static void onLayout(boolean z, boolean z2, Context context, View view) {
        int i;
        int i2;
        int screenWidth = (int) DeviceUtils.getScreenWidth(context);
        int i3 = (screenWidth / 16) * 9;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (z) {
            double d = (i3 / 9) * 16;
            Double.isNaN(d);
            i = (int) (d * 0.65d);
            double d2 = i3;
            Double.isNaN(d2);
            i2 = (int) (d2 * 0.65d);
            if (z2) {
                double d3 = i;
                Double.isNaN(d3);
                i = (int) (d3 * 1.3d);
                double d4 = i2;
                Double.isNaN(d4);
                i2 = (int) (d4 * 1.3d);
                layoutParams.setMargins(0, 0, 0, ((int) (DeviceUtils.getScreenHeight(context) / 2.0f)) - (i2 / 2));
            } else {
                layoutParams.setMargins(0, 0, 0, 0);
            }
        } else {
            double d5 = screenWidth;
            Double.isNaN(d5);
            i = (int) (d5 * 0.65d);
            i2 = (i / 16) * 9;
            layoutParams.setMargins(0, 0, 0, (int) DeviceUtils.dpToPixel(context, -15.0f));
        }
        layoutParams.height = i2;
        layoutParams.width = i;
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
