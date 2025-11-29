package com.hex.wanshiwu.v2.nidongde.fiftygrey.util;

import com.hex.wanshiwu.v2.config.AppConst;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGEncrypt */
/* loaded from: classes2.dex */
public class FGEncrypt {
    /* renamed from: a */
    public static String m13582a(String str) {
        return m13581a(str, AppConst.FGConfig.f28779f);
    }

    /* renamed from: b */
    public static String m13578b(String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
            byte[][] a = FGDecrypt.m13591a(32, 16, null, str.getBytes("UTF-8"), 0);
            cipher.init(1, new SecretKeySpec(a[0], "AES"), new IvParameterSpec(a[1]));
            return m13580a(m13579a(cipher.getIV(), cipher.doFinal(str2.getBytes("UTF-8"))));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m13581a(String str, String str2) {
        return m13578b(str2, str);
    }

    /* renamed from: a */
    public static String m13580a(byte[] bArr) {
        StringBuilder sb;
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb = new StringBuilder();
                sb.append(str);
                str = "0";
            } else {
                sb = new StringBuilder();
            }
            sb.append(str);
            sb.append(hexString);
            str = sb.toString();
        }
        return str.toUpperCase();
    }

    /* renamed from: a */
    public static byte[] m13579a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* renamed from: a */
    public static String m13583a() {
        return String.format("%010d", Long.valueOf(System.currentTimeMillis() / 1000));
    }
}
