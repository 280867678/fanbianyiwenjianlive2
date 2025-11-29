package com.success.wtsecret.p334a;

import com.success.wtsecret.base.C11993a;
import com.success.wtsecret.base.C11998c;
import com.success.wtsecret.base.C11999d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* renamed from: com.success.wtsecret.a.a */
/* loaded from: classes3.dex */
public class C11989a {
    /* renamed from: a */
    public static String m31866a(String str) {
        try {
            return C11993a.m31848b(str.getBytes("UTF-8"), 0);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m31863b(String str) {
        try {
            return new String(C11993a.m31850a(str.getBytes("UTF-8"), 0));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static String m31862c(String str) {
        return C11999d.m31839a(str) ? "" : C11993a.m31848b(str.getBytes(), 2);
    }

    /* renamed from: a */
    public static String m31864a(byte[] bArr) {
        return C11993a.m31848b(bArr, 2);
    }

    /* renamed from: d */
    public static byte[] m31861d(String str) {
        return C11993a.m31846c(str.getBytes(), 2);
    }

    /* renamed from: e */
    public static String m31860e(String str) {
        return C11999d.m31839a(str) ? "" : new String(C11993a.m31851a(str, 2));
    }

    /* renamed from: f */
    public static byte[] m31859f(String str) {
        if (C11999d.m31839a(str)) {
            return null;
        }
        return C11993a.m31851a(str, 2);
    }

    /* renamed from: a */
    public static String m31867a(File file) {
        Throwable th;
        FileInputStream fileInputStream;
        IOException e;
        if (file == null) {
            return "";
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream.read(bArr);
            String b = C11993a.m31848b(bArr, 0);
            C11998c.m31840a(fileInputStream);
            return b;
        } catch (IOException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            C11998c.m31840a(fileInputStream2);
            return "";
        } catch (Throwable th3) {
            th = th3;
            C11998c.m31840a(fileInputStream);
            throw th;
        }
    }

    /* renamed from: a */
    public static File m31865a(String str, String str2) {
        Throwable th;
        Exception e;
        byte[] a;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        if (C11999d.m31839a(str) || C11999d.m31839a(str2)) {
            return null;
        }
        File file = new File(str);
        try {
            try {
                a = C11993a.m31850a(str2.getBytes(), 0);
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(a);
            C11998c.m31840a(fileOutputStream);
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            C11998c.m31840a(fileOutputStream2);
            return file;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            C11998c.m31840a(fileOutputStream2);
            throw th;
        }
        return file;
    }
}
