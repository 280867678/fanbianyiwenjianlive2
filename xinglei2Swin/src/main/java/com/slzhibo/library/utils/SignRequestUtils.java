package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.alipay.sdk.sys.a;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.interceptor.AddHeaderInterceptor;
import java.util.Map.Entry;
import java.util.TreeMap;
import okhttp3.Request;

public class SignRequestUtils {
    private SignRequestUtils() {
    }

    private static byte[] getContentBytes(java.lang.String r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r3 == 0) goto L_0x002b;
    L_0x0002:
        r0 = "";
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x000b;
    L_0x000a:
        goto L_0x002b;
    L_0x000b:
        r2 = r2.getBytes(r3);	 Catch:{ UnsupportedEncodingException -> 0x0010 }
        return r2;
    L_0x0010:
        r2 = new java.lang.RuntimeException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = com.slzhibo.library.R.string.fq_md5_error;
        r1 = com.slzhibo.library.utils.SystemUtils.getResString(r1);
        r0.append(r1);
        r0.append(r3);
        r3 = r0.toString();
        r2.<init>(r3);
        throw r2;
    L_0x002b:
        r2 = r2.getBytes();
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.SignRequestUtils.getContentBytes(java.lang.String, java.lang.String):byte[]");
    }

    public static String signRequest(Request request, TreeMap<String, Object> treeMap, String str) {
        str = new TreeMap(-$$Lambda$TEfSBt3hRUlBSSARfPEHsJesTtE.INSTANCE);
        str.putAll(treeMap);
        treeMap = AddHeaderInterceptor.TIME_STAMP_STR;
        str.put(treeMap, request.header(treeMap));
        treeMap = AddHeaderInterceptor.RANDOM_STR;
        str.put(treeMap, request.header(treeMap));
        treeMap = "deviceId";
        str.put(treeMap, request.header(treeMap));
        request = new StringBuilder();
        treeMap = str.entrySet().iterator();
        while (true) {
            str = treeMap.hasNext();
            String str2 = a.b;
            if (str == null) {
                break;
            }
            Entry entry = (Entry) treeMap.next();
            String str3 = (String) entry.getKey();
            str = entry.getValue();
            if (!(TextUtils.equals(RequestParams.PAGE_SIZE, str3) || TextUtils.equals(RequestParams.PAGE_NUMBER, str3))) {
                if (str != null) {
                    request.append(str3);
                    request.append("=");
                    request.append(str);
                    request.append(str2);
                }
            }
        }
        if (request.indexOf(str2) != -1) {
            request.deleteCharAt(request.lastIndexOf(str2));
        }
        treeMap = new StringBuilder();
        treeMap.append(CommonTransferUtils.getSingleton().SIGN_API_KEY);
        treeMap.append("_");
        treeMap.append(request.toString().toUpperCase());
        return MD5Utils.hash(treeMap.toString());
    }

    public static String getRandomString() {
        return StringUtils.getRandomString(16);
    }

    public static String getTimestampString() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }
}
