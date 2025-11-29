package com.google.android.exoplayer2.util;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.util.j0 */
/* loaded from: classes3.dex */
public class C1518j0 {
    public static String OooO00o(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(C1519j1.OooO0Oo("ᏑᎧ\u13faᎡᏍᏬᏄᏰᏜᏓ\u13fa\u13f7ᏟᎡᏡᏆ").getBytes(), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(C1519j1.OooO0Oo("Ꮶ\u13f6\u13fcᏖᏠᏗᏖᎢ\u13faᏧᏄᏡᏑ\u13fdᏁᏚ").getBytes());
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str, 2)));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String OooO0O0(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(C1519j1.OooO0Oo("ᏑᎧ\u13faᎡᏍᏬᏄᏰᏜᏓ\u13fa\u13f7ᏟᎡᏡᏆ").getBytes(), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(C1519j1.OooO0Oo("Ꮶ\u13f6\u13fcᏖᏠᏗᏖᎢ\u13faᏧᏄᏡᏑ\u13fdᏁᏚ").getBytes());
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return Base64.encodeToString(cipher.doFinal(str.getBytes()), 2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
