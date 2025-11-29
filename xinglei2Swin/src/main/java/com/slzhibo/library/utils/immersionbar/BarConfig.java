package com.slzhibo.library.utils.immersionbar;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.provider.Settings.System;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.slzhibo.library.R;

class BarConfig {
    private final int mActionBarHeight;
    private final boolean mHasNavigationBar;
    private final boolean mInPortrait;
    private final int mNavigationBarHeight;
    private final int mNavigationBarWidth;
    private final float mSmallestWidthDp;
    private final int mStatusBarHeight;

    BarConfig(Activity activity) {
        boolean z = false;
        this.mInPortrait = activity.getResources().getConfiguration().orientation == 1;
        this.mSmallestWidthDp = getSmallestWidthDp(activity);
        this.mStatusBarHeight = getInternalDimensionSize(activity, "status_bar_height");
        this.mActionBarHeight = getActionBarHeight(activity);
        this.mNavigationBarHeight = getNavigationBarHeight(activity);
        this.mNavigationBarWidth = getNavigationBarWidth(activity);
        if (this.mNavigationBarHeight > null) {
            z = true;
        }
        this.mHasNavigationBar = z;
    }

    @TargetApi(14)
    private int getActionBarHeight(Activity activity) {
        int i = 0;
        if (VERSION.SDK_INT < 14) {
            return 0;
        }
        View findViewById = activity.getWindow().findViewById(R.id.fq_common_action_bar_container);
        if (findViewById != null) {
            i = findViewById.getMeasuredHeight();
        }
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(16843499, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
    }

    @TargetApi(14)
    private int getNavigationBarHeight(Context context) {
        if (VERSION.SDK_INT < 14 || !hasNavBar((Activity) context)) {
            return null;
        }
        return getInternalDimensionSize(context, this.mInPortrait ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    @TargetApi(14)
    private int getNavigationBarWidth(Context context) {
        return (VERSION.SDK_INT < 14 || !hasNavBar((Activity) context)) ? null : getInternalDimensionSize(context, "navigation_bar_width");
    }

    @TargetApi(14)
    private boolean hasNavBar(Activity activity) {
        boolean z = false;
        if (VERSION.SDK_INT >= 17) {
            if (Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                return false;
            }
            if (OSUtils.isEMUI()) {
                String str = "navigationbar_is_min";
                if (!OSUtils.isEMUI3_x()) {
                    if (VERSION.SDK_INT >= 21) {
                        if (Global.getInt(activity.getContentResolver(), str, 0) != 0) {
                            return false;
                        }
                    }
                }
                if (System.getInt(activity.getContentResolver(), str, 0) != 0) {
                    return false;
                }
            }
        }
        activity = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (VERSION.SDK_INT >= 17) {
            activity.getRealMetrics(displayMetrics);
        }
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        activity.getMetrics(displayMetrics2);
        activity = displayMetrics2.heightPixels;
        if (i2 - displayMetrics2.widthPixels > 0 || i - activity > 0) {
            z = true;
        }
        return z;
    }

    private int getInternalDimensionSize(android.content.Context r5, java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = 0;
        r1 = android.content.res.Resources.getSystem();	 Catch:{ NotFoundException -> 0x0046 }
        r2 = "dimen";	 Catch:{ NotFoundException -> 0x0046 }
        r3 = "android";	 Catch:{ NotFoundException -> 0x0046 }
        r6 = r1.getIdentifier(r6, r2, r3);	 Catch:{ NotFoundException -> 0x0046 }
        if (r6 <= 0) goto L_0x0046;	 Catch:{ NotFoundException -> 0x0046 }
    L_0x000f:
        r1 = r5.getResources();	 Catch:{ NotFoundException -> 0x0046 }
        r1 = r1.getDimensionPixelSize(r6);	 Catch:{ NotFoundException -> 0x0046 }
        r2 = android.content.res.Resources.getSystem();	 Catch:{ NotFoundException -> 0x0046 }
        r6 = r2.getDimensionPixelSize(r6);	 Catch:{ NotFoundException -> 0x0046 }
        if (r6 < r1) goto L_0x0022;	 Catch:{ NotFoundException -> 0x0046 }
    L_0x0021:
        return r6;	 Catch:{ NotFoundException -> 0x0046 }
    L_0x0022:
        r5 = r5.getResources();	 Catch:{ NotFoundException -> 0x0046 }
        r5 = r5.getDisplayMetrics();	 Catch:{ NotFoundException -> 0x0046 }
        r5 = r5.density;	 Catch:{ NotFoundException -> 0x0046 }
        r6 = android.content.res.Resources.getSystem();	 Catch:{ NotFoundException -> 0x0046 }
        r6 = r6.getDisplayMetrics();	 Catch:{ NotFoundException -> 0x0046 }
        r6 = r6.density;	 Catch:{ NotFoundException -> 0x0046 }
        r0 = (float) r1;
        r0 = r0 * r6;
        r0 = r0 / r5;
        r5 = 0;
        r6 = 1056964608; // 0x3f000000 float:0.5 double:5.222099017E-315;
        r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1));
        if (r5 < 0) goto L_0x0043;
    L_0x0041:
        r0 = r0 + r6;
        goto L_0x0044;
    L_0x0043:
        r0 = r0 - r6;
    L_0x0044:
        r5 = (int) r0;
        return r5;
    L_0x0046:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.BarConfig.getInternalDimensionSize(android.content.Context, java.lang.String):int");
    }

    @SuppressLint({"NewApi"})
    private float getSmallestWidthDp(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (VERSION.SDK_INT >= 16) {
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        activity = (float) displayMetrics.widthPixels;
        float f = displayMetrics.density;
        return Math.min(activity / f, ((float) displayMetrics.heightPixels) / f);
    }

    boolean isNavigationAtBottom() {
        if (this.mSmallestWidthDp < 600.0f) {
            if (!this.mInPortrait) {
                return false;
            }
        }
        return true;
    }

    int getStatusBarHeight() {
        return this.mStatusBarHeight;
    }

    int getActionBarHeight() {
        return this.mActionBarHeight;
    }

    boolean hasNavigationBar() {
        return this.mHasNavigationBar;
    }

    int getNavigationBarHeight() {
        return this.mNavigationBarHeight;
    }

    int getNavigationBarWidth() {
        return this.mNavigationBarWidth;
    }
}
