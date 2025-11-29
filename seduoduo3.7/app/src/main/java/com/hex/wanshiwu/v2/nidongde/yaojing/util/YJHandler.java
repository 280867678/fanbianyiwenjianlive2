package com.hex.wanshiwu.v2.nidongde.yaojing.util;

import android.os.Build;
import android.text.TextUtils;
import com.hex.wanshiwu.v2.config.AppConst;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.TreeMap;

/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.util.YJHandler */
/* loaded from: classes2.dex */
public class YJHandler {
    /* renamed from: a */
    public static TreeMap<String, String> m9642a(TreeMap<String, String> treeMap) {
        treeMap.put("auth", "");
        treeMap.put("NET", "WIFI");
        treeMap.put("PLAT", "android");
        treeMap.put("PLATV", Build.VERSION.RELEASE);
        treeMap.put("TIME", YaoJingUtil.m9638b());
        treeMap.put("UUID", YaoJingUtil.m9637c());
        treeMap.put("random", YaoJingUtil.m9640a());
        treeMap.put("V", AppConst.YaoJingConfig.f28989b);
        treeMap.put("CHANNEL", "");
        treeMap.put("EXT", "");
        treeMap.put("SIGN", m9641b(YaoJingUtil.m9639a(treeMap)).toUpperCase());
        return treeMap;
    }

    /* renamed from: b */
    public static String m9641b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String str2 = "";
            for (byte b : MessageDigest.getInstance("MD5").digest(str.getBytes())) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                str2 = str2 + hexString;
            }
            return str2;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m9643a(String str) {
        return AppConst.YaoJingConfig.f28988a + "/api/v1/detail/vod/" + str;
    }

    /* renamed from: a */
    public static String m9644a() {
        return AppConst.YaoJingConfig.f28988a + "/api/v1/index/guess";
    }
}
