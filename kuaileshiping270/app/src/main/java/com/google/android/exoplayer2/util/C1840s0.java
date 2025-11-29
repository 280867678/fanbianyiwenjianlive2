package com.google.android.exoplayer2.util;

import android.content.Context;
import android.util.Base64;
import com.apk.secury.EncryUtils;
import com.cxw.comment.base.Ktx;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.util.s0 */
/* loaded from: classes3.dex */
public class C1840s0 {
    public static String OooO00o(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(EncryUtils.getMediaId(Ktx.OooO0Oo), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(EncryUtils.getMediaIv(Ktx.OooO0Oo));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 2)), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String OooO0OO(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("dvR9K^MZaFA3XQPz".getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, secretKeySpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), StandardCharsets.UTF_8);
        } catch (Exception unused) {
            return "";
        }
    }

    public static Map<String, String> OooO0Oo(Context context, Map<String, String> map) {
        map.put("client", "1");
        map.put("matchId", "7b4b521b42f2f82721eedb3273636245");
        map.put("timestamp", String.valueOf(OooO0o()));
        map.put("nonce", UUID.randomUUID().toString().replace("-", "_") + "_" + System.currentTimeMillis());
        map.put("m2", "mmp777");
        List<Map.Entry<String, String>> OooO0o0 = OooO0o0(map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : OooO0o0) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        linkedHashMap.put("sign", EncryUtils.getStr(context, new Gson().toJson(linkedHashMap)));
        return linkedHashMap;
    }

    public static long OooO0o() {
        long OooO0O0 = C1450h1.OooO0O0.OooO0O0("QuestTime");
        long OooO0O02 = C1450h1.OooO0O0.OooO0O0("QuestCurrTime");
        if (OooO0O0 == 0 || OooO0O02 == 0) {
            return System.currentTimeMillis() / 1000;
        }
        return OooO0O0 + Math.abs((System.currentTimeMillis() / 1000) - OooO0O02);
    }

    public static List<Map.Entry<String, String>> OooO0o0(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, C1414g0.OooO0Oo);
        return arrayList;
    }

    public static String OooO0oO(String str, String str2) {
        try {
            String[] split = str.split("//");
            if (split == null || split.length <= 1) {
                return str;
            }
            String str3 = split[1];
            String substring = str3.substring(str3.indexOf("/"));
            String OooO0O0 = C1233b1.OooO0O0("l557vWngdN02GpOt96gbQyXm6637jsm6" + substring + str2);
            return str + "?t=" + str2 + "&k=" + OooO0O0;
        } catch (Exception unused) {
            return str;
        }
    }
}
