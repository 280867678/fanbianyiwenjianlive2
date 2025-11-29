package com.hex.wanshiwu.v2.nidongde.lutube.util;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.util.LTKeyUtil */
/* loaded from: classes2.dex */
public class LTKeyUtil {
    /* renamed from: a */
    public static String m12245a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            return m12244a(messageDigest.digest(("jav" + str + "jav").getBytes(StandardCharsets.UTF_8)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m12244a(byte[] bArr) {
        return String.format("%0" + (bArr.length * 2) + 'x', new BigInteger(1, bArr));
    }
}
