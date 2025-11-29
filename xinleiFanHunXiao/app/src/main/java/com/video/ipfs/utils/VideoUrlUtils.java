package com.video.ipfs.utils;

import android.text.TextUtils;
import java.net.URL;

/* loaded from: classes13.dex */
public class VideoUrlUtils {
    public static String getMovieId(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String urlFile = getUrlFile(str);
        return TextUtils.isEmpty(urlFile) ? "" : getRootUrl(urlFile);
    }

    public static String getUrlFile(String str) {
        try {
            return new URL(str).getFile();
        } catch (Exception e) {
            e.printStackTrace();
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
        return lastIndexOf3 != -1 ? (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf3) : (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 8 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, str.length());
    }

    public static boolean isM3U8(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String path = new URL(str).getPath();
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (!path.endsWith(".m3u8")) {
                return path.endsWith(".M3U8");
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
