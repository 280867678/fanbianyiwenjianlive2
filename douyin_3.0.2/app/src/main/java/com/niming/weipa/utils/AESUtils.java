package com.niming.weipa.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.EncryptUtils;

/* renamed from: com.niming.weipa.utils.a */
/* loaded from: classes2.dex */
public class AESUtils {

    /* renamed from: a */
    private static String f29102a = "";

    /* renamed from: b */
    private static String f29103b = "pcv#Cg1vbdl#r2hm";

    /* renamed from: c */
    private static String f29104c = "AES/ECB/PKCS7Padding";

    /* renamed from: d */
    private static String f29105d;

    /* renamed from: a */
    public static String m6497a(String str) {
        byte[] n = EncryptUtils.m25890n(str.getBytes(), f29105d.getBytes(), f29104c, null);
        if (n != null) {
            return new String(n);
        }
        return "";
    }

    /* renamed from: b */
    public static String m6496b(String str) {
        if (f29104c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = EncryptUtils.m25899k(str.getBytes(), f29105d.getBytes(), f29104c, null);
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
        f29105d = str;
    }
}
