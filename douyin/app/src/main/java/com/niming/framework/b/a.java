package com.niming.framework.b;

import com.blankj.utilcode.util.y;
import d.a.b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: AESImageUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static String f8244a = "wPK8CxWaOwPuVzgs";

    /* renamed from: b  reason: collision with root package name */
    private static String f8245b = "";

    /* renamed from: c  reason: collision with root package name */
    private static String f8246c = "AES/ECB/NoPadding";

    private static InputStream a(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    public static InputStream b(InputStream inputStream) throws IOException {
        byte[] c2 = c(inputStream);
        byte[] j = y.j(c2, f8244a.getBytes(), f8246c, null);
        if (j != null) {
            return a(j);
        }
        b.a("===当前bytes size:" + c2.length, new Object[0]);
        return a(c2);
    }

    public static byte[] c(InputStream inputStream) throws IOException {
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

    public static InputStream a(InputStream inputStream) throws IOException {
        byte[] c2 = c(inputStream);
        byte[] b2 = y.b(c2, f8244a.getBytes(), f8246c, (byte[]) null);
        if (b2 != null) {
            return a(b2);
        }
        b.a("===当前bytes size:" + c2.length, new Object[0]);
        return a(c2);
    }

    public static byte[] c(byte[] bArr) {
        return y.j(bArr, f8244a.getBytes(), f8246c, null);
    }

    public static byte[] b(byte[] bArr) {
        return y.b(bArr, f8244a.getBytes(), f8246c, (byte[]) null);
    }

    public static String a(String str) {
        byte[] c2 = y.c(str.getBytes(), f8244a.getBytes(), f8246c, (byte[]) null);
        return c2 != null ? new String(c2) : "";
    }

    public static String b(String str) {
        if (f8246c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = y.k(str.getBytes(), f8244a.getBytes(), f8246c, null);
        return k != null ? new String(k) : "";
    }
}
