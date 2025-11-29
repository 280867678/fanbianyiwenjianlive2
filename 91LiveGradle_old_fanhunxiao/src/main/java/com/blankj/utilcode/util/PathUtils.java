package com.blankj.utilcode.util;

import android.os.Environment;
import java.io.File;

public class PathUtils {
    public static String getExternalAppCachePath() {
        if (isExternalStorageDisable()) {
            return "";
        }
        return getAbsolutePath(Utils.getApp().getExternalCacheDir());
    }

    public static String getExternalAppFilesPath() {
        if (isExternalStorageDisable()) {
            return "";
        }
        return getAbsolutePath(Utils.getApp().getExternalFilesDir(null));
    }

    private static boolean isExternalStorageDisable() {
        return !"mounted".equals(Environment.getExternalStorageState());
    }

    private static String getAbsolutePath(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }
}
