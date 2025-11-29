package com.seven.movie.player.mvp.uitls;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout.LayoutParams;
import com.jess.arms.utils.DeviceUtils;

public class PlayerAdsSizeLayoutUtils {
    public static void onLayout(boolean z, boolean z2, Context context, View view) {
        int screenWidth = (int) DeviceUtils.getScreenWidth(context);
        int i = (screenWidth / 16) * 9;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z) {
            double d = (double) ((i / 9) * 16);
            Double.isNaN(d);
            z = (int) (d * 0.65d);
            double d2 = (double) i;
            Double.isNaN(d2);
            screenWidth = (int) (d2 * 0.65d);
            if (z2) {
                z = (double) z;
                Double.isNaN(z);
                z = (int) (z * true);
                d2 = (double) screenWidth;
                Double.isNaN(d2);
                screenWidth = (int) (d2 * 1.3d);
                layoutParams.setMargins(0, 0, 0, ((int) (DeviceUtils.getScreenHeight(context) / true)) - (screenWidth / 2));
            } else {
                layoutParams.setMargins(0, 0, 0, 0);
            }
        } else {
            z = (double) screenWidth;
            Double.isNaN(z);
            z = (int) (z * true);
            screenWidth = (z / 16) * 9;
            layoutParams.setMargins(0, 0, 0, (int) DeviceUtils.dpToPixel(context, true));
        }
        layoutParams.height = screenWidth;
        layoutParams.width = z;
        view.setLayoutParams(layoutParams);
    }

    public static void onLayoutOtherAds(boolean z, Context context, View view) {
        int dpToPixel;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z) {
            z = (int) DeviceUtils.dpToPixel(context, true);
            dpToPixel = (int) DeviceUtils.dpToPixel(context, 112.0f);
            layoutParams.setMargins(0, 0, (int) DeviceUtils.dpToPixel(context, 13.0f), 0);
        } else {
            z = (int) DeviceUtils.dpToPixel(context, true);
            dpToPixel = (int) DeviceUtils.dpToPixel(context, 83.0f);
            layoutParams.setMargins(0, 0, (int) DeviceUtils.dpToPixel(context, 13.0f), 0);
        }
        layoutParams.height = dpToPixel;
        layoutParams.width = z;
        view.setLayoutParams(layoutParams);
    }
}
