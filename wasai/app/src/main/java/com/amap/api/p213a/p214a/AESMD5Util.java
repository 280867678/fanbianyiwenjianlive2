package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.fx */
/* loaded from: classes.dex */
public class AESMD5Util {

    /* renamed from: a */
    private static byte[] f9789a = SoCrashLogProcessor.f10031a;

    /* renamed from: b */
    private static byte[] f9790b = SoCrashLogProcessor.f10032b;

    /* renamed from: c */
    private static int f9791c = 6;

    /* renamed from: a */
    public static byte[] m15070a(byte[] bArr) {
        try {
            return Encrypt.m14968b(f9789a, bArr, f9790b);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    /* renamed from: b */
    public static byte[] m15069b(byte[] bArr) {
        try {
            return Encrypt.m14972a(f9789a, bArr, f9790b);
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}
