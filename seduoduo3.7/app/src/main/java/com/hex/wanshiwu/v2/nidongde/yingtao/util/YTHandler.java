package com.hex.wanshiwu.v2.nidongde.yingtao.util;

import android.provider.Settings;
import com.fanchen.imovie.AbstractMovieApplication;
import com.hex.wanshiwu.v2.config.AppConst;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.UUID;

/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.util.YTHandler */
/* loaded from: classes2.dex */
public class YTHandler {
    /* renamed from: a */
    public static HashMap<String, String> m9554a() {
        HashMap<String, String> hashMap = new HashMap<>();
        String str = AppConst.YTConfig.f28973b;
        String str2 = AppConst.YTConfig.f28974c;
        String c = m9547c();
        String a = m9551a(str2, str, c);
        hashMap.put("random", str);
        hashMap.put("key", str2);
        hashMap.put("timestamp", c);
        hashMap.put("sign", a);
        return hashMap;
    }

    /* renamed from: b */
    public static String m9549b() {
        return UUID.nameUUIDFromBytes(Settings.System.getString(AbstractMovieApplication.getContext().getContentResolver(), "android_id").getBytes()).toString();
    }

    /* renamed from: c */
    public static String m9547c() {
        return (System.currentTimeMillis() + "").substring(0, 10);
    }

    /* renamed from: b */
    public static byte[] m9548b(String str) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.reset();
        messageDigest.update(str.getBytes("UTF-8"));
        return messageDigest.digest();
    }

    /* renamed from: c */
    public static String m9546c(String str) {
        try {
            return new String(m9550a(m9548b(str)).getBytes("UTF-8"), "UTF-8");
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            return "md5hash E";
        }
    }

    /* renamed from: a */
    public static String m9551a(String str, String str2, String str3) {
        String str4 = AppConst.YTConfig.f28975d;
        String str5 = "key=" + str + "&random=" + str2 + "&timestamp=" + str3;
        StringBuilder sb = new StringBuilder();
        sb.append("http_build_query：");
        sb.append(m9546c(str5 + str4));
        return m9546c(str5 + str4);
    }

    /* renamed from: a */
    public static String m9550a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            if ((bArr[i] & 255) < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Long.toString(bArr[i] & 255, 16));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m9553a(String str) {
        return AppConst.YTConfig.f28972a + "/api/v3/node/detail?id=" + str;
    }

    /* renamed from: a */
    public static String m9552a(String str, String str2) {
        return AppConst.YTConfig.f28972a + "/api/v3/node/index?key" + str + "&tag_id=&actress_id=&filter=&category_id=&page=" + str2 + "&user_search_keys=&limit=10";
    }
}
