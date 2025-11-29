package com.niming.framework.p267a;

import com.blankj.utilcode.util.EncryptUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p000a.p001a.Timber;

/* renamed from: com.niming.framework.a.a */
/* loaded from: classes2.dex */
public class AESImageUtils {

    /* renamed from: a */
    private static String f26496a = "wPK8CxWaOwPuVzgs";

    /* renamed from: b */
    private static String f26497b = "";

    /* renamed from: c */
    private static String f26498c = "AES/ECB/NoPadding";

    /* renamed from: c */
    private static InputStream m9804c(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    /* renamed from: a */
    public static byte[] m9811a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* renamed from: b */
    public static InputStream m9808b(InputStream inputStream) throws IOException {
        byte[] a = m9811a(inputStream);
        byte[] o = EncryptUtils.m25888o(a, f26496a.getBytes(), f26498c, null);
        if (o != null) {
            return m9804c(o);
        }
        Timber.m38992b("===当前bytes size:" + a.length, new Object[0]);
        return m9804c(a);
    }

    /* renamed from: c */
    public static InputStream m9805c(InputStream inputStream) throws IOException {
        byte[] a = m9811a(inputStream);
        byte[] m = EncryptUtils.m25893m(a, f26496a.getBytes(), f26498c, null);
        if (m != null) {
            return m9804c(m);
        }
        Timber.m38992b("===当前bytes size:" + a.length, new Object[0]);
        return m9804c(a);
    }

    /* renamed from: a */
    public static byte[] m9809a(byte[] bArr) {
        return EncryptUtils.m25888o(bArr, f26496a.getBytes(), f26498c, null);
    }

    /* renamed from: a */
    public static String m9810a(String str) {
        byte[] n = EncryptUtils.m25890n(str.getBytes(), f26496a.getBytes(), f26498c, null);
        if (n != null) {
            return new String(n);
        }
        return "";
    }

    /* renamed from: b */
    public static String m9807b(String str) {
        if (f26498c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = EncryptUtils.m25899k(str.getBytes(), f26496a.getBytes(), f26498c, null);
        if (k != null) {
            return new String(k);
        }
        return "";
    }

    /* renamed from: b */
    public static byte[] m9806b(byte[] bArr) {
        return EncryptUtils.m25893m(bArr, f26496a.getBytes(), f26498c, null);
    }
}
