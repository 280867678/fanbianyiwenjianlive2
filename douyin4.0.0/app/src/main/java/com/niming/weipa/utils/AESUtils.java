package com.niming.weipa.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.EncryptUtils;

/* renamed from: com.niming.weipa.utils.a */
/* loaded from: classes2.dex */
public class AESUtils {

    /* renamed from: a */
    private static String f32596a = "";

    /* renamed from: b */
    private static String f32597b = "pcv#Cg1vbdl#r2hm";

    /* renamed from: c */
    private static String f32598c = "AES/ECB/PKCS7Padding";

    /* renamed from: d */
    private static String f32599d;

    /* renamed from: a */
    public static String m6659a(String str) {
        byte[] n = EncryptUtils.m28915n(str.getBytes(), f32599d.getBytes(), f32598c, null);
        if (n != null) {
            return new String(n);
        }
        return "";
    }

    /* renamed from: b */
    public static String m6658b(String str) {
        if (f32598c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = EncryptUtils.m28924k(str.getBytes(), f32599d.getBytes(), f32598c, null);
        if (k != null) {
            return new String(k);
        }
        return "";
    }

    static {
        String str;
        if (TextUtils.equals("release", "debug")) {
            str = TestUtil.getSecret2();
        } else {
            str = TextUtils.equals("release", "staging") ? TestUtil.getSecretPre() : TestUtil.getSecret();
        }
        f32599d = str;
    }
}
