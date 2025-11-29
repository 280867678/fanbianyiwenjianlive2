package com.okdl.movie.download.domain;

import android.text.TextUtils;
import com.alipay.sdk.sys.C1031a;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class UrlParse {
    public static String urlParamForKey(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "0";
        }
        Map<String, String> parseUrlParam = parseUrlParam(str);
        if (parseUrlParam.size() == 0) {
            return "0";
        }
        for (String str3 : parseUrlParam.keySet()) {
            if (str3.equals(str2)) {
                return parseUrlParam.get(str2);
            }
        }
        return "0";
    }

    public static Map<String, String> parseUrlParam(String str) {
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(str) || str.lastIndexOf("?") == -1) {
            return hashMap;
        }
        String fetchUrlParam = fetchUrlParam(str);
        String[] split = fetchUrlParam.split(C1031a.f565b);
        if (split.length == 0) {
            String[] split2 = fetchUrlParam.split("=");
            if (split2.length != 2) {
                return hashMap;
            }
            hashMap.put(split2[0], split2[1]);
            return hashMap;
        }
        for (String str2 : split) {
            String[] split3 = str2.split("=");
            if (split3.length == 2) {
                hashMap.put(split3[0], split3[1]);
            }
        }
        return hashMap;
    }

    public static String fetchUrlNoParam(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf("?");
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    public static String fetchUrlParam(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf("?");
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    public static String fetchUrlDomain(String str) {
        try {
            URL url = new URL(str);
            return url.getProtocol() + "://" + url.getAuthority();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String fetchUrlPath(String str) {
        try {
            URL url = new URL(str);
            String path = url.getPath();
            if (path.startsWith("/vback_m")) {
                path = path.substring(8);
            } else if (path.startsWith("/vback")) {
                path = path.substring(6);
            } else if (path.startsWith("/video")) {
                path = path.substring(6);
            }
            String query = url.getQuery();
            if (TextUtils.isEmpty(query)) {
                return path;
            }
            return path + "?" + query;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String replaceOrAddParamToName(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (!str.contains("?")) {
            stringBuffer.append(str);
            stringBuffer.append("?");
            stringBuffer.append(str2);
            stringBuffer.append("=");
            stringBuffer.append(str3);
            return stringBuffer.toString();
        }
        int indexOf = str.indexOf("?");
        String substring = str.substring(0, indexOf);
        String[] split = str.substring(indexOf + 1).split(C1031a.f565b);
        stringBuffer.append(substring);
        if (split.length == 0) {
            stringBuffer.append("?");
            stringBuffer.append(str2);
            stringBuffer.append(str3);
            return stringBuffer.toString();
        }
        stringBuffer.append("?");
        boolean z = false;
        for (String str4 : split) {
            String[] split2 = str4.split("=");
            if (split2.length == 2) {
                String str5 = split2[0];
                String str6 = split2[1];
                if (str5.equals(str2)) {
                    stringBuffer.append(str2);
                    stringBuffer.append("=");
                    stringBuffer.append(str3);
                    z = true;
                } else {
                    stringBuffer.append(str5);
                    stringBuffer.append("=");
                    stringBuffer.append(str6);
                }
                stringBuffer.append(C1031a.f565b);
            }
        }
        if (!z) {
            stringBuffer.append(str2);
            stringBuffer.append("=");
            stringBuffer.append(str3);
        } else {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }
}
