package androidx.core.os;

import android.os.Build.VERSION;
import androidx.annotation.ChecksSdkIntAtLeast;

public class BuildCompat {
    private BuildCompat() {
    }

    @Deprecated
    @ChecksSdkIntAtLeast(api = 24)
    public static boolean isAtLeastN() {
        return VERSION.SDK_INT >= 24;
    }

    @Deprecated
    @ChecksSdkIntAtLeast(api = 25)
    public static boolean isAtLeastNMR1() {
        return VERSION.SDK_INT >= 25;
    }

    @Deprecated
    @ChecksSdkIntAtLeast(api = 26)
    public static boolean isAtLeastO() {
        return VERSION.SDK_INT >= 26;
    }

    @Deprecated
    @ChecksSdkIntAtLeast(api = 27)
    public static boolean isAtLeastOMR1() {
        return VERSION.SDK_INT >= 27;
    }

    @Deprecated
    @ChecksSdkIntAtLeast(api = 28)
    public static boolean isAtLeastP() {
        return VERSION.SDK_INT >= 28;
    }

    @Deprecated
    @ChecksSdkIntAtLeast(api = 29)
    public static boolean isAtLeastQ() {
        return VERSION.SDK_INT >= 29;
    }

    @ChecksSdkIntAtLeast(codename = "R")
    public static boolean isAtLeastR() {
        if (VERSION.SDK_INT < 30) {
            if (!VERSION.CODENAME.equals("R")) {
                return false;
            }
        }
        return true;
    }
}
