package com.seven.movie.net.global;

import com.common.use.util.EncryptUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.net.app.NetConfig;
import com.seven.movie.net.global.entity.BodyReq;
import java.util.HashMap;
import java.util.Map;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class FilterContextHolder {
    private static final ThreadLocal<Map<String, String>> contextHolder = new InheritableThreadLocal<Map<String, String>>() {
        protected Map<String, String> initialValue() {
            return new HashMap(2);
        }
    };

    public static void clearByKey(String str) {
        CharSequence apiParams = apiParams(str);
        if (!StringUtils.isEmpty(apiParams)) {
            str = apiParams;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(BodyReq.REQ_BODY_KEY);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        if (!StringUtils.isEmpty(str)) {
            ((Map) contextHolder.get()).remove(str);
        }
    }

    public static void put(String str, String str2) {
        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            ((Map) contextHolder.get()).put(str, str2);
        }
    }

    public static Map<String, String> getCurrentContext() {
        return (Map) contextHolder.get();
    }

    public static void putUrl(String str, String str2) {
        CharSequence apiParams = apiParams(str);
        if (!StringUtils.isEmpty(apiParams)) {
            str = apiParams;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(BodyReq.REQ_BODY_KEY);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        put(EncryptUtils.encryptMD5ToString(str), str2);
        str2 = Timber.tag("TT");
        stringBuilder = new StringBuilder();
        stringBuilder.append("urlKey:");
        stringBuilder.append(str);
        str2.i(stringBuilder.toString(), new Object[0]);
    }

    public static String getUrl(String str) {
        CharSequence apiParams = apiParams(str);
        if (!StringUtils.isEmpty(apiParams)) {
            str = apiParams;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(BodyReq.REQ_BODY_KEY);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        String str2 = (String) getCurrentContext().get(EncryptUtils.encryptMD5ToString(str));
        Tree tag = Timber.tag("TT");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("urlKey:");
        stringBuilder2.append(str);
        stringBuilder2.append(" bodyKey:");
        stringBuilder2.append(str2);
        tag.i(stringBuilder2.toString(), new Object[0]);
        return str2;
    }

    private static String apiParams(String str) {
        str = str.split("/");
        if (str != null) {
            int i = 3;
            if (str.length >= 3) {
                StringBuilder stringBuilder = new StringBuilder();
                while (i < str.length) {
                    String str2 = str[i];
                    if (str2.equals(NetConfig.ENV_URL_PAOMIAN)) {
                        str2 = "video";
                    }
                    stringBuilder.append(str2);
                    i++;
                }
                return stringBuilder.toString();
            }
        }
        return "";
    }
}
