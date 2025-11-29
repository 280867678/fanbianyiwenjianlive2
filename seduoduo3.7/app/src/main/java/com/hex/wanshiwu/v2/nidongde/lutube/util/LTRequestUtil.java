package com.hex.wanshiwu.v2.nidongde.lutube.util;

import android.util.Base64;
import com.google.gson.Gson;
import java.security.SecureRandom;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.util.LTRequestUtil */
/* loaded from: classes2.dex */
public class LTRequestUtil {
    @NotNull
    /* renamed from: a */
    public static String m12240a(@NotNull Map<String, String> map) {
        String a = new Gson().m15437a(map);
        byte[] decode = Base64.decode("hdmEIkLwIpcrNhhcyS6IlWt7vEBAA+bmfz/dimqwV9o=", 0);
        byte[] a2 = m12241a();
        String a3 = m12239a(a2);
        String a4 = m12238a(decode, a2, a);
        return a3 + "." + a4;
    }

    /* renamed from: a */
    public static byte[] m12241a() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    /* renamed from: a */
    public static String m12239a(byte[] bArr) {
        try {
            return Base64.encodeToString(bArr, 0).trim();
        } catch (NullPointerException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m12238a(byte[] bArr, byte[] bArr2, String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return Base64.encodeToString(cipher.doFinal(str.getBytes("UTF-8")), 2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
