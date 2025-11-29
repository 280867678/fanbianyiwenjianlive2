package com.danikula.videocache.file;

import android.content.Context;
import android.text.TextUtils;
import com.danikula.videocache.server.ProxyCacheUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.File;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* loaded from: classes7.dex */
public class FileNameUtil {
    private static final int MAX_EXTENSION_LENGTH = 4;
    private static final String URL_KEY = "url_key";

    public static String generate(String str, String str2, String str3) {
        String checkOldFolder = checkOldFolder(str, str2);
        if (TextUtils.isEmpty(checkOldFolder)) {
            checkOldFolder = generateFolder(str2);
        }
        String generateFileName = generateFileName(str3);
        return checkOldFolder + "/" + generateFileName;
    }

    public static String generate(String str, String str2, String str3, String str4) {
        String checkOldFolder = checkOldFolder(str, str2);
        if (TextUtils.isEmpty(checkOldFolder)) {
            checkOldFolder = generateFolder(str2);
        }
        String generateFileName = generateFileName(str3);
        if (TextUtils.isEmpty(str4)) {
            return checkOldFolder + "/" + generateFileName;
        }
        return checkOldFolder + "/" + str4 + "/" + generateFileName;
    }

    public static String checkOldFolder(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        String computeMD5 = ProxyCacheUtils.computeMD5(str2);
        return new File(str, computeMD5).exists() ? computeMD5 : "";
    }

    public static String getExtension(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    public static String getFileName(String str) {
        if (str.contains("?")) {
            str = str.substring(0, str.indexOf("?"));
        }
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        return (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf);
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

    public static String generateFolder(String str) {
        return ProxyCacheUtils.computeMD5(getMovieId(getUrl(str)));
    }

    public static String getUrl(String str) {
        int lastIndexOf = str.lastIndexOf(63);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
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

    public static boolean isTSFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String path = new URL(str).getPath();
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (!path.endsWith(".ts")) {
                return path.endsWith(".TS");
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String encodeUrlParam(String str) {
        try {
            return URLEncoder.encode(str, EncryptUtil.CHARSET);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String decodeUrlParam(String str) {
        try {
            return URLDecoder.decode(str, EncryptUtil.CHARSET);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static boolean isPlayCache(Context context, String str) {
        return !TextUtils.isEmpty(str) && str.contains(context.getPackageName());
    }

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
}
