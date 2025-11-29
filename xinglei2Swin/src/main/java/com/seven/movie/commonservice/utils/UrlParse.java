package com.seven.movie.commonservice.utils;

import android.text.TextUtils;
import com.alipay.sdk.sys.a;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class UrlParse {
    public static String urlParamForKey(String str, String str2) {
        String str3 = "0";
        if (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2)) {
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
        if (StringUtils.isEmpty(str) || str.lastIndexOf("?") == -1) {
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
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf("?");
        if (lastIndexOf == -1) {
            return str;
        }
        return str.substring(0, lastIndexOf);
    }

    public static String fetchUrlParam(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf("?");
        if (lastIndexOf == -1) {
            return str;
        }
        return str.substring(lastIndexOf + 1);
    }

    public static String fetchUrlPath(String str) {
        if (!str.startsWith("http")) {
            return str;
        }
        try {
            URL url = new URL(str);
            String path = url.getPath();
            String str2 = "/vback";
            String str3 = "/video";
            if (path.startsWith("/vback_m")) {
                path = path.substring(8);
            } else if (path.startsWith(str2)) {
                path = path.substring(6);
            } else if (path.startsWith(str3)) {
                path = path.substring(6);
            }
            Object query = url.getQuery();
            if (TextUtils.isEmpty(query)) {
                return path;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(path);
            stringBuilder.append("?");
            stringBuilder.append(query);
            return stringBuilder.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String fetchPath(String str) {
        boolean startsWith = str.startsWith("http");
        String str2 = ApiConstant.FILE_CIPHER;
        if (startsWith) {
            if (str.startsWith("HTTP")) {
                try {
                    String path = new URL(str).getPath();
                    if (path.startsWith(str2)) {
                        path = path.substring(6);
                    }
                    return path;
                } catch (Exception e) {
                    e.printStackTrace();
                    return str;
                }
            }
        }
        str = fetchUrlNoParam(str);
        if (str.startsWith(str2)) {
            str = str.substring(6);
        }
        return str;
    }
}
