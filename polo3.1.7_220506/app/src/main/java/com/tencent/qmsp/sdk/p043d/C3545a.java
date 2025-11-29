package com.tencent.qmsp.sdk.p043d;

import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.qmsp.sdk.p045f.C3567e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.tencent.qmsp.sdk.d.a */
/* loaded from: classes2.dex */
public class C3545a {
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006f, code lost:
        if (r2 == null) goto L_0x0074;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0076: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:47:0x007b, block:B:45:0x0076 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m12196a(String str) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        NoSuchAlgorithmException e;
        FileNotFoundException e2;
        IOException e3;
        Throwable th;
        int read;
        try {
            try {
                MessageDigest instance = MessageDigest.getInstance(LitePalSupport.MD5);
                fileInputStream = new FileInputStream(str);
                try {
                    long length = new File(str).length();
                    if (length > 10002432) {
                        length = 10002432;
                    }
                    byte[] bArr = new byte[4096];
                    while (length > 0 && (read = fileInputStream.read(bArr)) != -1) {
                        if (read > length) {
                            read = (int) length;
                        }
                        length -= read;
                        instance.update(bArr, 0, read);
                    }
                    fileInputStream.close();
                    String a = C3567e.m12126a(instance.digest());
                    try {
                        fileInputStream.close();
                    } catch (Exception unused) {
                    }
                    return a;
                } catch (FileNotFoundException e4) {
                    e2 = e4;
                    e2.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return null;
                } catch (IOException e5) {
                    e3 = e5;
                    e3.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (NoSuchAlgorithmException e6) {
                    e = e6;
                    e.printStackTrace();
                } catch (Throwable th2) {
                    th = th2;
                    th.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                }
            } catch (Throwable th3) {
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th3;
            }
        } catch (FileNotFoundException e7) {
            e2 = e7;
            fileInputStream = null;
        } catch (IOException e8) {
            e3 = e8;
            fileInputStream = null;
        } catch (NoSuchAlgorithmException e9) {
            e = e9;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }
}
