package com.common.use.util;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public class FileNameUtil {
    private static final int MAX_EXTENSION_LENGTH = 4;
    private static final String URL_KEY = "url_key";

    public static String generate(String str, String str2) {
        String generateFolder = generateFolder(str);
        String generateFileName = generateFileName(str2);
        return generateFolder + "/" + generateFileName;
    }

    public static String generate(String str, String str2, String str3) {
        String generateFolder = generateFolder(str);
        String generateFileName = generateFileName(str2);
        if (TextUtils.isEmpty(str3)) {
            return generateFolder + "/" + generateFileName;
        }
        return generateFolder + "/" + str3 + "/" + generateFileName;
    }

    public static String getExtension(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    public static String getFileName(String str) {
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
        return computeMD5(getMovieId(getUrl(str)));
    }

    public static String getUrl(String str) {
        int lastIndexOf = str.lastIndexOf(63);
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    public static boolean isM3U8File(String str) {
        return getUrl(str).trim().toLowerCase().endsWith("m3u8");
    }

    public static String encodeUrlParam(String str) {
        String str2;
        int lastIndexOf = str.lastIndexOf("token=");
        String url = getUrl(str);
        if (lastIndexOf != -1) {
            str2 = str.substring(lastIndexOf + 6, str.length());
            url = url + "?token=";
        } else {
            str2 = "";
        }
        try {
            return URLEncoder.encode(url, EncryptUtil.CHARSET) + str2;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String decodeUrlParam(String str) {
        String str2;
        try {
            str2 = URLDecoder.decode(str, EncryptUtil.CHARSET);
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "";
        }
        if (str2.lastIndexOf("token=") == -1) {
            return str2;
        }
        String str3 = getUrl(str2) + "?token=" + str.substring(str.lastIndexOf("token%3D") + 8, str.length());
        return str3.split("token=").length > 1 ? str3.substring(0, str.lastIndexOf("token%3D") - 1) : str3;
    }

    public static boolean isPlayCache(Context context, String str) {
        return !TextUtils.isEmpty(str) && str.contains(context.getPackageName());
    }

    private static String bytesToHexString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return stringBuffer.toString();
    }

    public static String computeMD5(String str) {
        try {
            return bytesToHexString(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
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
