package com.video.ipfs.utils;

import android.text.TextUtils;
import java.net.URL;

public class VideoUrlUtils {
    public static String getMovieId(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        str = getUrlFile(str);
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return getRootUrl(str);
    }

    public static String getUrlFile(String str) {
        try {
            return new URL(str).getFile();
        } catch (String str2) {
            str2.printStackTrace();
            return "";
        }
    }

    public static String getRootUrl(String str) {
        return str.substring(0, str.lastIndexOf(47));
    }

    public static String generateFileName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        int lastIndexOf3 = str.lastIndexOf(63);
        String str2 = "";
        if (lastIndexOf3 != -1) {
            if (lastIndexOf != -1 && lastIndexOf > lastIndexOf2) {
                str2 = str.substring(lastIndexOf2 + 1, lastIndexOf3);
            }
            return str2;
        }
        if (lastIndexOf != -1 && lastIndexOf > lastIndexOf2 && (lastIndexOf + 2) + 8 > str.length()) {
            str2 = str.substring(lastIndexOf2 + 1, str.length());
        }
        return str2;
    }

    public static boolean isM3U8(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String path = new URL(str).getPath();
            if (TextUtils.isEmpty(str) != null) {
                return false;
            }
            if (path.endsWith(".m3u8") == null) {
                if (path.endsWith(".M3U8") == null) {
                    return false;
                }
            }
            return true;
        } catch (String str2) {
            str2.printStackTrace();
            return false;
        }
    }
}
