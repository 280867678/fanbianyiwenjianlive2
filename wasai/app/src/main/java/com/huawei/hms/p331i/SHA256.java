package com.huawei.hms.p331i;

import com.huawei.hms.support.p344d.HMSLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.huawei.hms.i.k */
/* loaded from: classes.dex */
public abstract class SHA256 {
    /* renamed from: a */
    public static byte[] m8234a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            HMSLog.m7975d("SHA256", "NoSuchAlgorithmException" + e.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: a */
    public static byte[] m8235a(File file) {
        Throwable th;
        MessageDigest instance;
        BufferedInputStream bufferedInputStream;
        int i;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                instance = MessageDigest.getInstance("SHA-256");
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            } catch (IOException | NoSuchAlgorithmException unused) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[4096];
            i = 0;
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                i += read;
                instance.update(bArr, 0, read);
            }
        } catch (IOException | NoSuchAlgorithmException unused2) {
            bufferedInputStream2 = bufferedInputStream;
            HMSLog.m7975d("SHA256", "An exception occurred while computing file 'SHA-256'.");
            C3416f.m8270a((InputStream) bufferedInputStream2);
            return new byte[0];
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            C3416f.m8270a((InputStream) bufferedInputStream2);
            throw th;
        }
        if (i > 0) {
            byte[] digest = instance.digest();
            C3416f.m8270a((InputStream) bufferedInputStream);
            return digest;
        }
        C3416f.m8270a((InputStream) bufferedInputStream);
        return new byte[0];
    }
}
