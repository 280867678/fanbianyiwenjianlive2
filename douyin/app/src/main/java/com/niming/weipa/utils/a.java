package com.niming.weipa.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.y;

/* compiled from: AESUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static String f9278a = "";

    /* renamed from: b  reason: collision with root package name */
    private static String f9279b = "pcv#Cg1vbdl#r2hm";

    /* renamed from: c  reason: collision with root package name */
    private static String f9280c = "AES/ECB/PKCS7Padding";

    /* renamed from: d  reason: collision with root package name */
    private static String f9281d;

    static {
        String str;
        if (TextUtils.equals("release", "debug")) {
            str = TestUtil.getSecret2();
        } else {
            str = TextUtils.equals("release", "staging") ? TestUtil.getSecretPre() : TestUtil.getSecret();
        }
        f9281d = str;
    }

    public static String a(String str) {
        byte[] c2 = y.c(str.getBytes(), f9281d.getBytes(), f9280c, (byte[]) null);
        return c2 != null ? new String(c2) : "";
    }

    public static String b(String str) {
        if (f9280c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = y.k(str.getBytes(), f9281d.getBytes(), f9280c, null);
        return k != null ? new String(k) : "";
    }
}
