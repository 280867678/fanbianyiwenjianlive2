package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes2.dex */
public class Md5Utils {

    /* renamed from: a */
    private static final int f9190a = 14;

    /* renamed from: b */
    private static final int f9191b = 16384;

    /* renamed from: a */
    public static byte[] m61923a(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, bArr.length);
                    if (read == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, read);
                }
                byte[] digest = messageDigest.digest();
                try {
                    bufferedInputStream.close();
                } catch (Exception e) {
                    Log a = LogFactory.m65837a(Md5Utils.class);
                    a.mo65850b("Unable to close input stream of hash candidate: " + e);
                }
                return digest;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    Log a2 = LogFactory.m65837a(Md5Utils.class);
                    a2.mo65850b("Unable to close input stream of hash candidate: " + e2);
                }
                throw th;
            }
        } catch (NoSuchAlgorithmException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* renamed from: b */
    public static String m61920b(InputStream inputStream) throws IOException {
        return Base64.encodeAsString(m61923a(inputStream));
    }

    /* renamed from: a */
    public static byte[] m61922a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("MD5").digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: b */
    public static String m61919b(byte[] bArr) {
        return Base64.encodeAsString(m61922a(bArr));
    }

    /* renamed from: a */
    public static byte[] m61924a(File file) throws IOException {
        return m61923a(new FileInputStream(file));
    }

    /* renamed from: b */
    public static String m61921b(File file) throws IOException {
        return Base64.encodeAsString(m61924a(file));
    }
}
