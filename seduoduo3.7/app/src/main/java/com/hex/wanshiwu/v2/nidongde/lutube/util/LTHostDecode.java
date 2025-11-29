package com.hex.wanshiwu.v2.nidongde.lutube.util;

import android.util.Base64;
import com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.util.LTHostDecode */
/* loaded from: classes2.dex */
public class LTHostDecode {
    /* renamed from: a */
    public static byte[] m12247a(byte[] bArr, byte[] bArr2, String str) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
        return cipher.doFinal(Base64.decode(str, 2));
    }

    /* renamed from: b */
    public static String m12246b(String str) throws Exception {
        String str2 = new String(m12247a(m12248a(LTPlatformUtil.m12242a(LutubeHandler.f29618a.m13764m()) ? "1Q1x0n1X3z6cIOLjNzfHoaf4CbprF322mi/ez3mky9c=" : "udDpJgBubk2FzzOHUrWO1S9EK6JBCtNf1g0yDPLtJvA="), m12248a(LTPlatformUtil.m12242a(LutubeHandler.f29618a.m13764m()) ? "htIGUbYr+iIm8G6nygxlIg==" : "iyKbymliChVXbf3k81mgYA=="), str));
        return str2.substring(32, str2.length() - 32);
    }

    /* renamed from: a */
    public static byte[] m12248a(String str) {
        return Base64.decode(str, 0);
    }
}
