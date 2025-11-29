package com.niming.weipa.utils;

import com.blankj.utilcode.util.EncryptUtils;

/* renamed from: com.niming.weipa.utils.s */
/* loaded from: classes2.dex */
public class IDAESUtils {

    /* renamed from: a */
    private static String f32695a = "";

    /* renamed from: b */
    private static String f32696b = "pcv#Cg1vbdl#r2hm";

    /* renamed from: c */
    private static String f32697c = "AES/ECB/PKCS7Padding";

    /* renamed from: d */
    private static String f32698d = TestUtil.getSecret3();

    /* renamed from: a */
    public static String m6445a(String str) {
        byte[] n = EncryptUtils.m28915n(str.getBytes(), f32698d.getBytes(), f32697c, null);
        if (n != null) {
            return new String(n);
        }
        return "";
    }

    /* renamed from: b */
    public static String m6444b(String str) {
        if (f32697c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = EncryptUtils.m28924k(str.getBytes(), f32698d.getBytes(), f32697c, null);
        if (k != null) {
            return new String(k);
        }
        return "";
    }
}
