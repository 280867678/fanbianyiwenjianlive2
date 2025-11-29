package com.hex.wanshiwu.v2.nidongde.p358kh.util;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHCommonRequest;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.util.KHUtil */
/* loaded from: classes2.dex */
public class KHUtil {

    /* renamed from: a */
    public static final String f30156a = "KHUtil";

    /* renamed from: b */
    public static Gson f30157b = new Gson();

    /* renamed from: a */
    public static Map<String, String> m13052a() {
        TreeMap treeMap = new TreeMap();
        treeMap.put("appVersion", AppConst.KHConfig.f28804f);
        treeMap.put("client", "1");
        treeMap.put("tenant", "01");
        treeMap.put("matchid", AppConst.KHConfig.f28805g);
        treeMap.put("user-agent", "Mozilla/5.0 (Linux; U; Android 8.1.0; zh-cn; Pixel XL Build/OPM4.171019.021.P1) AppleWebKit/534.30 (KHTML, like Gecko) Version/4.0 Mobile Safari/534.30");
        return treeMap;
    }

    /* renamed from: b */
    public static String m13049b() {
        return RandomStringGenerator.m8916a(16);
    }

    /* renamed from: c */
    public static Map<String, String> m13048c() {
        TreeMap treeMap = new TreeMap();
        treeMap.put("Authorization", AppConst.KHConfig.f28806h);
        treeMap.put("token", "Bearer_" + AppConst.KHConfig.f28806h);
        treeMap.putAll(m13052a());
        return treeMap;
    }

    @Nullable
    /* renamed from: a */
    public static KHCommonRequest m13050a(@Nullable Map<String, Object> map) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("client", "1");
        treeMap.put("matchId", AppConst.KHConfig.f28805g);
        if (map != null) {
            treeMap.putAll(map);
        }
        try {
            String a = f30157b.m15437a(treeMap);
            Log.d(f30156a, a);
            return new KHCommonRequest(KHApiDecrypt.m13082b(a), KHApiDecrypt.m13086a());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m13051a(String str) {
        String str2;
        try {
            str2 = "" + ((Integer.parseInt(str) / 1000) / 10.0d);
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "小于 1 ";
        }
        return str2 + "万人观看";
    }
}
