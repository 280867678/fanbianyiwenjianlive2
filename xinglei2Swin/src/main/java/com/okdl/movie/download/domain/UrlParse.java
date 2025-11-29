package com.okdl.movie.download.domain;

import android.text.TextUtils;
import com.alipay.sdk.sys.a;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class UrlParse {
    public static String urlParamForKey(String str, String str2) {
        String str3 = "0";
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str3;
        }
        str = parseUrlParam(str);
        if (str.size() == 0) {
            return str3;
        }
        for (String equals : str.keySet()) {
            if (equals.equals(str2)) {
                return (String) str.get(str2);
            }
        }
        return str3;
    }

    public static Map<String, String> parseUrlParam(String str) {
        Map<String, String> hashMap = new HashMap();
        if (TextUtils.isEmpty(str) || str.lastIndexOf("?") == -1) {
            return hashMap;
        }
        str = fetchUrlParam(str);
        String[] split = str.split(a.b);
        String str2 = "=";
        if (split.length == 0) {
            str = str.split(str2);
            if (str.length != 2) {
                return hashMap;
            }
            hashMap.put(str[0], str[1]);
            return hashMap;
        }
        for (String split2 : split) {
            String[] split3 = split2.split(str2);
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
        if (lastIndexOf == -1) {
            return str;
        }
        return str.substring(0, lastIndexOf);
    }

    public static String fetchUrlParam(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf("?");
        if (lastIndexOf == -1) {
            return str;
        }
        return str.substring(lastIndexOf + 1);
    }

    public static String fetchUrlPath(String str) {
        try {
            URL url = new URL(str);
            str = url.getPath();
            String str2 = "/vback";
            String str3 = "/video";
            if (str.startsWith("/vback_m")) {
                str = str.substring(8);
            } else if (str.startsWith(str2)) {
                str = str.substring(6);
            } else if (str.startsWith(str3)) {
                str = str.substring(6);
            }
            Object query = url.getQuery();
            if (TextUtils.isEmpty(query)) {
                return str;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("?");
            stringBuilder.append(query);
            return stringBuilder.toString();
        } catch (String str4) {
            str4.printStackTrace();
            return "";
        }
    }
}
