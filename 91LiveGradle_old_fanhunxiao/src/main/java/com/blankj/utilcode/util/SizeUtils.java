package com.blankj.utilcode.util;

public final class SizeUtils {
    public static int dp2px(float f) {
        return (int) ((f * Utils.getApp().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
