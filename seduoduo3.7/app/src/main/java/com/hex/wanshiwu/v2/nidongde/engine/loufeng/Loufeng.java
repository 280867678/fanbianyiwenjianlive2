package com.hex.wanshiwu.v2.nidongde.engine.loufeng;

import android.util.Base64;
import android.util.Log;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.loufeng.Loufeng */
/* loaded from: classes2.dex */
public class Loufeng {

    /* renamed from: a */
    public static final String f29613a = "Loufeng";

    /* renamed from: a */
    public static String m13793a(int i, int i2, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page", i);
            jSONObject.put("page_size", 15);
            jSONObject.put("v", "house_list");
            jSONObject.put("city_id", i2);
            jSONObject.put("prov_id", i3);
            jSONObject.put("uid", 155160579);
            return m13790c(jSONObject.toString());
        } catch (Exception e) {
            Log.e(f29613a, e.getMessage(), e.fillInStackTrace());
            return "";
        }
    }

    /* renamed from: b */
    public static String m13791b(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("Af234dfdf0io@#$*".getBytes("utf-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            cipher.init(2, secretKeySpec, new IvParameterSpec("1234567890123456".getBytes("utf-8")));
            return new String(cipher.doFinal(Base64.decode(str, 0))).trim();
        } catch (Exception e) {
            System.out.println(e.toString());
            return "";
        }
    }

    /* renamed from: c */
    public static String m13790c(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("Af234dfdf0io@#$*".getBytes("utf-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            cipher.init(1, secretKeySpec, new IvParameterSpec("1234567890123456".getBytes("utf-8")));
            byte[] bytes = str.getBytes("utf-8");
            int length = bytes.length;
            while (length % 16 != 0) {
                length++;
            }
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                if (i < bytes.length) {
                    bArr[i] = bytes[i];
                } else {
                    bArr[i] = 0;
                }
            }
            return new String(Base64.encode(cipher.doFinal(bArr), 2), "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m13792a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("v", "house_detail");
            jSONObject.put("uid", 155160579);
            jSONObject.put("house_id", str);
            return m13790c(jSONObject.toString());
        } catch (Exception e) {
            Log.e(f29613a, e.getMessage(), e.fillInStackTrace());
            return "";
        }
    }
}
