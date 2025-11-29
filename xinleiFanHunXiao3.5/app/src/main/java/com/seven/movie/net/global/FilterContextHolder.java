package com.seven.movie.net.global;

import com.common.use.util.EncryptUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.net.app.NetConfig;
import com.seven.movie.net.global.entity.BodyReq;
import java.util.HashMap;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes14.dex */
public class FilterContextHolder {
    private static final ThreadLocal<Map<String, String>> contextHolder = new InheritableThreadLocal<Map<String, String>>() { // from class: com.seven.movie.net.global.FilterContextHolder.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public Map<String, String> initialValue() {
            return new HashMap(2);
        }
    };

    public static void clearByKey(String str) {
        String apiParams = apiParams(str);
        if (!StringUtils.isEmpty(apiParams)) {
            str = apiParams;
        }
        String str2 = BodyReq.REQ_BODY_KEY + str;
        if (!StringUtils.isEmpty(str2)) {
            contextHolder.get().remove(str2);
        }
    }

    public static void put(String str, String str2) {
        if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            contextHolder.get().put(str, str2);
        }
    }

    public static Map<String, String> getCurrentContext() {
        return contextHolder.get();
    }

    public static void putUrl(String str, String str2) {
        String apiParams = apiParams(str);
        if (!StringUtils.isEmpty(apiParams)) {
            str = apiParams;
        }
        String str3 = BodyReq.REQ_BODY_KEY + str;
        put(EncryptUtils.encryptMD5ToString(str3), str2);
        Timber.tag("TT").mo18i("urlKey:" + str3, new Object[0]);
    }

    public static String getUrl(String str) {
        String apiParams = apiParams(str);
        if (!StringUtils.isEmpty(apiParams)) {
            str = apiParams;
        }
        String str2 = BodyReq.REQ_BODY_KEY + str;
        String str3 = getCurrentContext().get(EncryptUtils.encryptMD5ToString(str2));
        Timber.tag("TT").mo18i("urlKey:" + str2 + " bodyKey:" + str3, new Object[0]);
        return str3;
    }

    private static String apiParams(String str) {
        String[] split = str.split("/");
        if (split == null) {
            return "";
        }
        if (split.length < 3) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 3; i < split.length; i++) {
            String str2 = split[i];
            if (str2.equals(NetConfig.ENV_URL_PAOMIAN)) {
                str2 = "video";
            }
            sb.append(str2);
        }
        return sb.toString();
    }
}
