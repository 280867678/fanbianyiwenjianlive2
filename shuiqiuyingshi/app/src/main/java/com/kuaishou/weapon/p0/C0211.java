package com.kuaishou.weapon.p0;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.kuaishou.weapon.p0.ᵎᵎ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C0211 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final String f615 = "AES/CBC/PKCS5Padding";

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final String f616 = "AES";

    /* renamed from: ʻ  reason: contains not printable characters */
    public static byte[] m2252(String str, String str2, byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), f616);
        Cipher cipher = Cipher.getInstance(f615);
        cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes()));
        return cipher.doFinal(bArr);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:2|3|(4:5|(2:8|6)|9|10)(21:65|(1:67)|12|13|14|15|16|17|18|(1:20)|21|22|23|24|25|(2:26|(1:28)(1:29))|30|32|33|34|35)|11|12|13|14|15|16|17|18|(0)|21|22|23|24|25|(3:26|(0)(0)|28)|30|32|33|34|35) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(9:(4:5|(2:8|6)|9|10)(21:65|(1:67)|12|13|14|15|16|17|18|(1:20)|21|22|23|24|25|(2:26|(1:28)(1:29))|30|32|33|34|35)|24|25|(3:26|(0)(0)|28)|30|32|33|34|35)|15|16|17|18|(0)|21|22|23) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
        if (r8 != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0081, code lost:
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056 A[Catch: all -> 0x0081, LOOP:1: B:19:0x0054->B:20:0x0056, LOOP_END, TryCatch #1 {all -> 0x0081, blocks: (B:18:0x0040, B:20:0x0056, B:22:0x005b), top: B:17:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[Catch: all -> 0x0082, LOOP:2: B:26:0x006d->B:28:0x0073, LOOP_END, TryCatch #2 {all -> 0x0082, blocks: (B:25:0x006b, B:26:0x006d, B:28:0x0073, B:30:0x0077), top: B:24:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[EDGE_INSN: B:29:0x0077->B:30:0x0077 ?: BREAK  , SYNTHETIC] */
    /* renamed from: ʼ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m2253(String str, String str2, byte[] bArr) {
        String substring;
        FileOutputStream fileOutputStream;
        CipherInputStream cipherInputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        int i;
        byte[] bArr2;
        int read;
        try {
            String str3 = new String(bArr);
            try {
                try {
                    try {
                        try {
                            if (str3.length() < 16) {
                                int length = str3.length();
                                StringBuilder sb = new StringBuilder(str3);
                                for (int i2 = 0; i2 < 16 - length; i2++) {
                                    sb.append("0");
                                }
                                substring = sb.toString();
                            } else {
                                if (str3.length() > 16) {
                                    substring = str3.substring(0, 16);
                                }
                                fileOutputStream = null;
                                fileInputStream = new FileInputStream(str);
                                fileOutputStream2 = new FileOutputStream(str2);
                                SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(), f616);
                                Cipher cipher = Cipher.getInstance(f615);
                                byte[] bArr3 = new byte[16];
                                for (i = 0; i < 16; i++) {
                                    bArr3[i] = 0;
                                }
                                cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
                                cipherInputStream = new CipherInputStream(fileInputStream, cipher);
                                bArr2 = new byte[1024];
                                while (true) {
                                    read = cipherInputStream.read(bArr2);
                                    if (read != -1) {
                                        break;
                                    }
                                    fileOutputStream2.write(bArr2, 0, read);
                                }
                                cipherInputStream.close();
                                fileOutputStream2.close();
                                fileInputStream.close();
                            }
                            fileInputStream.close();
                        } catch (IOException unused) {
                            try {
                                cipherInputStream.close();
                            } catch (IOException unused2) {
                            }
                            return 0;
                        }
                        bArr2 = new byte[1024];
                        while (true) {
                            read = cipherInputStream.read(bArr2);
                            if (read != -1) {
                            }
                            fileOutputStream2.write(bArr2, 0, read);
                        }
                        cipherInputStream.close();
                        fileOutputStream2.close();
                    } catch (Throwable unused3) {
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                    }
                    fileOutputStream2 = new FileOutputStream(str2);
                    SecretKeySpec secretKeySpec2 = new SecretKeySpec(str3.getBytes(), f616);
                    Cipher cipher2 = Cipher.getInstance(f615);
                    byte[] bArr32 = new byte[16];
                    while (i < 16) {
                    }
                    cipher2.init(2, secretKeySpec2, new IvParameterSpec(bArr32));
                    cipherInputStream = new CipherInputStream(fileInputStream, cipher2);
                } catch (Throwable unused6) {
                    cipherInputStream = null;
                }
                fileInputStream = new FileInputStream(str);
            } catch (Throwable unused7) {
                cipherInputStream = null;
                fileInputStream = null;
            }
            str3 = substring;
            fileOutputStream = null;
        } catch (Throwable unused8) {
            return -1;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static byte[] m2254(String str, String str2, byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), f616);
        Cipher cipher = Cipher.getInstance(f615);
        cipher.init(1, secretKeySpec, new IvParameterSpec(str2.getBytes()));
        return cipher.doFinal(bArr);
    }
}
