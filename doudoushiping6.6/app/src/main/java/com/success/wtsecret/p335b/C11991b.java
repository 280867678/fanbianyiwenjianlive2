package com.success.wtsecret.p335b;

import android.support.annotation.AbstractC0209ag;
import com.success.wtsecret.base.C11999d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.success.wtsecret.b.b */
/* loaded from: classes5.dex */
public class C11991b {

    /* renamed from: a */
    public static final String f40732a = "sha-224";

    /* renamed from: b */
    public static final String f40733b = "sha-256";

    /* renamed from: c */
    public static final String f40734c = "sha-384";

    /* renamed from: d */
    public static final String f40735d = "sha-512";

    /* renamed from: com.success.wtsecret.b.b$a */
    /* loaded from: classes5.dex */
    @interface AbstractC11992a {
    }

    /* renamed from: a */
    public static String m31852a(String str, @AbstractC0209ag @AbstractC11992a String str2) {
        if (C11999d.m31839a(str)) {
            return "";
        }
        if (C11999d.m31839a(str2)) {
            str2 = f40733b;
        }
        try {
            String str3 = "";
            for (byte b : MessageDigest.getInstance(str2).digest(str.getBytes())) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                str3 = str3 + hexString;
            }
            return str3;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }
}
