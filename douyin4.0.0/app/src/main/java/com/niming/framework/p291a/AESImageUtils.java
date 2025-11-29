package com.niming.framework.p291a;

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
    private static String f28702a = "wPK8CxWaOwPuVzgs";

    /* renamed from: b */
    private static String f28703b = "";

    /* renamed from: c */
    private static String f28704c = "AES/ECB/NoPadding";

    /* renamed from: c */
    private static InputStream m12194c(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    /* renamed from: a */
    public static byte[] m12201a(InputStream inputStream) throws IOException {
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
    public static InputStream m12198b(InputStream inputStream) throws IOException {
        byte[] a = m12201a(inputStream);
        byte[] o = EncryptUtils.m28913o(a, f28702a.getBytes(), f28704c, null);
        if (o != null) {
            return m12194c(o);
        }
        Timber.m43926b("===当前bytes size:" + a.length, new Object[0]);
        return m12194c(a);
    }

    /* renamed from: c */
    public static InputStream m12195c(InputStream inputStream) throws IOException {
        byte[] a = m12201a(inputStream);
        byte[] m = EncryptUtils.m28918m(a, f28702a.getBytes(), f28704c, null);
        if (m != null) {
            return m12194c(m);
        }
        Timber.m43926b("===当前bytes size:" + a.length, new Object[0]);
        return m12194c(a);
    }

    /* renamed from: a */
    public static byte[] m12199a(byte[] bArr) {
        return EncryptUtils.m28913o(bArr, f28702a.getBytes(), f28704c, null);
    }

    /* renamed from: a */
    public static String m12200a(String str) {
        byte[] n = EncryptUtils.m28915n(str.getBytes(), f28702a.getBytes(), f28704c, null);
        if (n != null) {
            return new String(n);
        }
        return "";
    }

    /* renamed from: b */
    public static String m12197b(String str) {
        if (f28704c.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = EncryptUtils.m28924k(str.getBytes(), f28702a.getBytes(), f28704c, null);
        if (k != null) {
            return new String(k);
        }
        return "";
    }

    /* renamed from: b */
    public static byte[] m12196b(byte[] bArr) {
        return EncryptUtils.m28918m(bArr, f28702a.getBytes(), f28704c, null);
    }
}
