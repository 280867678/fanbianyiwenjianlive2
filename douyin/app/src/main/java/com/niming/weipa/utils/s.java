package com.niming.weipa.utils;

import com.blankj.utilcode.util.y;

/* compiled from: IDAESUtils.java */
/* loaded from: classes2.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private static String f9331a = "";

    /* renamed from: b  reason: collision with root package name */
    private static String f9332b = "pcv#Cg1vbdl#r2hm";

    /* renamed from: c  reason: collision with root package name */
    private static String f9333c = "AES/ECB/PKCS7Padding";

    /* renamed from: d  reason: collision with root package name */
    private static String f9334d = TestUtil.getSecret3();

    public static String a(String str) {
        byte[] c2 = y.c(str.getBytes(), f9334d.getBytes(), f9333c, (byte[]) null);
        return c2 != null ? new String(c2) : "";
    }

    public static String b(String str) {
        if (f9333c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = y.k(str.getBytes(), f9334d.getBytes(), f9333c, null);
        return k != null ? new String(k) : "";
    }
}
