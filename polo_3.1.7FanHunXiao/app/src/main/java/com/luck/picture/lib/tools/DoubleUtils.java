package com.luck.picture.lib.tools;

/* loaded from: classes.dex */
public class DoubleUtils {
    public static final long TIME = 800;
    public static long lastClickTime;

    public static boolean isFastDoubleClick() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - lastClickTime < 800) {
            return true;
        }
        lastClickTime = currentTimeMillis;
        return false;
    }
}
