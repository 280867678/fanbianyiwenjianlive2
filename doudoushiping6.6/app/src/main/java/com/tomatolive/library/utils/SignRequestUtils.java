package com.tomatolive.library.utils;

import android.text.TextUtils;
import com.alipay.sdk.p086g.C2773a;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.interceptor.AddHeaderInterceptor;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.C19971ab;

/* loaded from: classes5.dex */
public class SignRequestUtils {
    private SignRequestUtils() {
    }

    private static byte[] getContentBytes(String str, String str2) {
        if (str2 == null || "".equals(str2)) {
            return str.getBytes();
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException(SystemUtils.getResString(C14375R.string.fq_md5_error) + str2);
        }
    }

    public static String signRequest(C19971ab abVar, TreeMap<String, Object> treeMap, String str) {
        TreeMap treeMap2 = new TreeMap($$Lambda$TEfSBt3hRUlBSSARfPEHsJesTtE.INSTANCE);
        treeMap2.putAll(treeMap);
        treeMap2.put(AddHeaderInterceptor.TIME_STAMP_STR, abVar.m8570a(AddHeaderInterceptor.TIME_STAMP_STR));
        treeMap2.put(AddHeaderInterceptor.RANDOM_STR, abVar.m8570a(AddHeaderInterceptor.RANDOM_STR));
        treeMap2.put("deviceId", abVar.m8570a("deviceId"));
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : treeMap2.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.equals(RequestParams.PAGE_SIZE, str2) && !TextUtils.equals(RequestParams.PAGE_NUMBER, str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append(C2773a.f5664b);
            }
        }
        if (sb.indexOf(C2773a.f5664b) != -1) {
            sb.deleteCharAt(sb.lastIndexOf(C2773a.f5664b));
        }
        return MD5Utils.hash(TomatoLiveSDK.getSingleton().SIGN_API_KEY + AbstractC17582d.f55805a + sb.toString().toUpperCase());
    }

    public static String getRandomString() {
        return StringUtils.getRandomString(16);
    }

    public static String getTimestampString() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }
}
