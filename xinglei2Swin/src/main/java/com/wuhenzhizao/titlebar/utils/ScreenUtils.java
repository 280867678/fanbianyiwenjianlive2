package com.wuhenzhizao.titlebar.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

public class ScreenUtils {
    public static float dp2Px(Context context, float f) {
        return context == null ? -1.0f : f * density(context);
    }

    public static float px2Dp(Context context, float f) {
        return context == null ? -1.0f : f / density(context);
    }

    public static float density(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static int dp2PxInt(Context context, float f) {
        return (int) (dp2Px(context, f) + 0.5f);
    }

    public static float px2DpCeilInt(Context context, float f) {
        return (float) ((int) (px2Dp(context, f) + 0.5f));
    }

    public static int sp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static int px2sp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static DisplayMetrics getDisplayMetrics(Context context) {
        if ((context instanceof Activity) || !(context instanceof ContextWrapper)) {
            context = (Activity) context;
        } else {
            context = (Activity) ((ContextWrapper) context).getBaseContext();
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        context.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static int[] getScreenPixelSize(Context context) {
        context = getDisplayMetrics(context);
        return new int[]{context.widthPixels, context.heightPixels};
    }

    public static void hideSoftInputKeyBoard(Context context, View view) {
        if (view != null) {
            view = view.getWindowToken();
            if (view != null) {
                ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view, 1);
            }
        }
    }

    public static void showSoftInputKeyBoard(Context context, View view) {
        ((InputMethodManager) context.getSystemService("input_method")).showSoftInput(view, 2);
    }

    public static int getScreenWidth(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int getScreenHeight(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int getStatusBarHeight(Context context) {
        try {
            Class cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        }
    }

    public static int getAppInScreenheight(Context context) {
        return getScreenHeight(context) - getStatusBarHeight(context);
    }
}
