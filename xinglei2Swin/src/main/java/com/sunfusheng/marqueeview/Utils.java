package com.sunfusheng.marqueeview;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import java.lang.Character.UnicodeBlock;
import java.util.List;

public class Utils {
    public static <T> boolean notEmpty(List<T> list) {
        return isEmpty(list) ^ 1;
    }

    public static <T> boolean isEmpty(List<T> list) {
        if (list != null) {
            if (list.size() != null) {
                return null;
            }
        }
        return true;
    }

    public static int px2dip(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int px2sp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static int sp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static int getWindowWidth(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static int getWindowHeight(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    private static boolean isChinese(char c) {
        c = UnicodeBlock.of(c);
        if (!(c == UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || c == UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || c == UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || c == UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B || c == UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || c == UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS)) {
            if (c != UnicodeBlock.GENERAL_PUNCTUATION) {
                return false;
            }
        }
        return true;
    }

    public static boolean isChinese(String str) {
        str = str.toCharArray();
        for (char isChinese : str) {
            if (isChinese(isChinese)) {
                return true;
            }
        }
        return false;
    }
}
