package com.hex.wanshiwu.v2.nidongde.p357hg.util;

import android.util.Base64;
import android.util.Log;
import com.hex.wanshiwu.v2.config.AppConst;
import de.robv.android.xposed.callbacks.XCallback;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.util.HGUtil */
/* loaded from: classes2.dex */
public class HGUtil {

    /* renamed from: a */
    public static final String f29901a = "HGUtil";

    /* renamed from: b */
    public static TreeMap<String, String> f29902b = new TreeMap<>();

    /* renamed from: com.hex.wanshiwu.v2.nidongde.hg.util.HGUtil$PATH */
    /* loaded from: classes2.dex */
    public static class PATH {
    }

    static {
        f29902b.put("pkg", "cuke0001");
        f29902b.put("release", AppConst.HGConfig.f28794i);
        f29902b.put("terminal", "4");
    }

    /* renamed from: a */
    public static String m13464a() {
        return String.valueOf(new Random().nextInt(XCallback.PRIORITY_HIGHEST));
    }

    /* renamed from: b */
    public static String m13462b() {
        return String.valueOf(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static Map<String, String> m13463a(HGRequestType hGRequestType, String str, TreeMap<String, String> treeMap) {
        String str2 = "";
        String a = m13464a();
        String b = m13462b();
        StringBuilder sb = new StringBuilder();
        sb.append(hGRequestType.m13465d());
        sb.append(str);
        sb.append("?");
        sb.append("Authorization=");
        if (str.contains("/mov/browse2")) {
            sb.append(AppConst.HGConfig.f28789d);
        }
        sb.append("&Seq=");
        sb.append(AppConst.HGConfig.f28788c);
        sb.append("&X-Auth-Key=");
        sb.append(AppConst.HGConfig.f28790e);
        sb.append("&X-Auth-Nonce=");
        sb.append(a);
        sb.append("&X-Auth-TimeStamp=");
        sb.append(b);
        treeMap.putAll(f29902b);
        for (String str3 : treeMap.keySet()) {
            sb.append("&");
            sb.append(str3);
            sb.append("=");
            sb.append(treeMap.get(str3));
        }
        String str4 = f29901a;
        Log.d(str4, "param list is => " + sb.toString());
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(AppConst.HGConfig.f28787b.getBytes(), "HmacSHA1");
            Mac mac = Mac.getInstance(secretKeySpec.getAlgorithm());
            mac.init(secretKeySpec);
            str2 = URLEncoder.encode(new String(Base64.encode(mac.doFinal(sb.toString().getBytes()), 0)).replace("\n", str2), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
        treeMap.clear();
        treeMap.putAll(f29902b);
        treeMap.put("seq", AppConst.HGConfig.f28788c);
        treeMap.put("x-auth-key", AppConst.HGConfig.f28790e);
        treeMap.put("x-auth-nonce", a);
        treeMap.put("x-auth-sign", str2);
        treeMap.put("x-auth-timestamp", b);
        if (str.contains("/mov/browse2")) {
            treeMap.put("authorization", AppConst.HGConfig.f28789d);
        }
        treeMap.put("user-agent", "okhttp/4.2.2");
        return treeMap;
    }
}
