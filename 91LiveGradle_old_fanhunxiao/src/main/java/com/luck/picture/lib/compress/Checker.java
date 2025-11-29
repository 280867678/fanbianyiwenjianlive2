package com.luck.picture.lib.compress;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* access modifiers changed from: package-private */
public class Checker {
    private static List<String> format = new ArrayList();

    static {
        format.add("jpg");
        format.add("jpeg");
        format.add("png");
        format.add("webp");
        format.add("gif");
        format.add("bmp");
    }

    static boolean isImage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return format.contains(str.substring(str.lastIndexOf(".") + 1, str.length()).toLowerCase());
    }

    static boolean isJPG(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.substring(str.lastIndexOf("."), str.length()).toLowerCase();
        if (lowerCase.contains("jpg") || lowerCase.contains("jpeg")) {
            return true;
        }
        return false;
    }

    static String checkSuffix(String str) {
        if (TextUtils.isEmpty(str)) {
            return ".jpg";
        }
        return str.substring(str.lastIndexOf("."), str.length());
    }

    static boolean isNeedCompress(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        if (file.exists() && file.length() > ((long) (i << 10))) {
            return true;
        }
        return false;
    }
}
