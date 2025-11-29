package com.google.android.exoplayer2.util;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.util.t0 */
/* loaded from: classes3.dex */
public class C1877t0 {
    public static String OooO00o(String str) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(C1519j1.OooO0Oo("ᎤᎧᎦᎡᎠᎣᎢᎭᎬᎥᎤᎧᎦᎡᎠᎣ").getBytes());
            SecretKeySpec secretKeySpec = new SecretKeySpec(C1519j1.OooO0Oo("ᏔᏳᎧᎦᎡᏱᏳᏱᏳᎥ\u13fc\u13faᏕᎶᎱᎿ").getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 0)), StandardCharsets.UTF_8).trim();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String OooO0O0(String str) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(C1519j1.OooO0Oo("ᏔᏳᎧᎦᎡᏱᏳᏱᏳᎥ\u13fc\u13faᏕᎶᎱᎿ").getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(C1519j1.OooO0Oo("ᎤᎧᎦᎡᎠᎣᎢᎭᎬᎥᎤᎧᎦᎡᎠᎣ").getBytes()));
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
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
        return new String(Base64.encode(cipher.doFinal(bArr), 2), StandardCharsets.UTF_8);
    }
}
