package com.niming.weipa.utils;

import com.blankj.utilcode.util.EncryptUtils;

/* renamed from: com.niming.weipa.utils.q */
/* loaded from: classes2.dex */
public class IDAESUtils {

    /* renamed from: a */
    private static String f29168a = "";

    /* renamed from: b */
    private static String f29169b = "pcv#Cg1vbdl#r2hm";

    /* renamed from: c */
    private static String f29170c = "AES/ECB/PKCS7Padding";

    /* renamed from: d */
    private static String f29171d = TestUtil.getSecret3();

    /* renamed from: a */
    public static String m6393a(String str) {
        byte[] n = EncryptUtils.m25890n(str.getBytes(), f29171d.getBytes(), f29170c, null);
        if (n != null) {
            return new String(n);
        }
        return "";
    }

    /* renamed from: b */
    public static String m6392b(String str) {
        if (f29170c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = EncryptUtils.m25899k(str.getBytes(), f29171d.getBytes(), f29170c, null);
        if (k != null) {
            return new String(k);
        }
        return "";
    }
}
