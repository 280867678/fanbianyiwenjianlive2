package com.p380uc.crashsdk.p381a;

import com.arialyy.aria.core.command.NormalCmdFactory;
import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.uc.crashsdk.a.b */
/* loaded from: classes.dex */
public final class C6421b {

    /* renamed from: a */
    private static final int[] f25783a = {126, 147, 115, 241, 101, 198, 215, PatchStatus.CODE_LOAD_LIB_LOST};

    /* renamed from: b */
    private static final int[] f25784b = {125, NormalCmdFactory.TASK_CANCEL_ALL, 233, 226, 129, 142, 151, 176};

    /* renamed from: c */
    private static final int[] f25785c = {238, NormalCmdFactory.TASK_CANCEL_ALL, 233, 179, 129, 142, 151, ISchedulers.SUB_COMPLETE};

    /* renamed from: a */
    public static String m4535a(String str) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        File file = new File(str);
        FileInputStream fileInputStream3 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            fileInputStream2 = new FileInputStream(file);
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream2.read(bArr);
            C6426g.m4495a(fileInputStream2);
            byte[] m4532a = m4532a(bArr, f25783a);
            if (m4532a == null || m4532a.length <= 0) {
                C6426g.m4495a((Closeable) null);
                return null;
            }
            int length = m4532a.length - 1;
            String str2 = m4532a[length] == 10 ? new String(m4532a, 0, length) : new String(m4532a);
            C6426g.m4495a((Closeable) null);
            return str2;
        } catch (Exception e2) {
            fileInputStream = fileInputStream2;
            e = e2;
            try {
                C6426g.m4484a(e);
                C6426g.m4495a(fileInputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream3 = fileInputStream;
                C6426g.m4495a(fileInputStream3);
                throw th;
            }
        } catch (Throwable th3) {
            fileInputStream3 = fileInputStream2;
            th = th3;
            C6426g.m4495a(fileInputStream3);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        r1 = com.p380uc.crashsdk.p381a.C6426g.m4471e(r0);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m4533a(String str, String str2, boolean z) {
        byte[] m4471e;
        String str3;
        boolean z2;
        String str4;
        boolean z3;
        GZIPOutputStream gZIPOutputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        boolean z4;
        if (z && !C6426g.m4488a(str)) {
            File file = new File(str);
            if (file.exists() && file.length() <= 3145728 && m4471e != null && m4471e.length > 0) {
                boolean z5 = true;
                if (z) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                gZIPOutputStream.write(m4471e);
                                byteArrayOutputStream.flush();
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    C6426g.m4484a(th);
                                    m4471e = byteArrayOutputStream.toByteArray();
                                    z4 = true;
                                    if (z4) {
                                    }
                                    return str;
                                } finally {
                                    C6426g.m4495a(byteArrayOutputStream);
                                    C6426g.m4495a(gZIPOutputStream);
                                }
                            }
                        } catch (Throwable th3) {
                            gZIPOutputStream = null;
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        gZIPOutputStream = null;
                        th = th4;
                        byteArrayOutputStream = null;
                    }
                    try {
                        m4471e = byteArrayOutputStream.toByteArray();
                        z4 = true;
                    } catch (Throwable th5) {
                        C6426g.m4484a(th5);
                        z4 = false;
                    }
                    if (z4 || m4471e == null || m4471e.length <= 0) {
                        return str;
                    }
                    str3 = str + str2;
                    z2 = true;
                } else {
                    str3 = str;
                    z2 = false;
                }
                if (z2) {
                    if (str3.equals(file.getName())) {
                        str4 = str3 + ".tmp";
                        z3 = true;
                    } else {
                        str4 = str3;
                        z3 = false;
                    }
                    File file2 = new File(str4);
                    if (!C6426g.m4489a(file2, m4471e)) {
                        z5 = false;
                    } else if (z3) {
                        file.delete();
                        file2.renameTo(file);
                    }
                    if (z5) {
                        return str3;
                    }
                }
            }
            return str;
        }
        return str;
    }

    /* renamed from: a */
    public static boolean m4534a(String str, String str2) {
        FileOutputStream fileOutputStream;
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            C6426g.m4484a(th);
            fileOutputStream = null;
        }
        boolean z = false;
        if (fileOutputStream == null) {
            return false;
        }
        byte[] m4531b = m4531b(str2.getBytes(), f25783a);
        if (m4531b == null) {
            return false;
        }
        try {
            fileOutputStream.write(m4531b);
            z = true;
        } finally {
            try {
                return z;
            } finally {
            }
        }
        return z;
    }

    /* renamed from: a */
    private static byte[] m4532a(byte[] bArr, int[] iArr) {
        if (bArr.length - 0 >= 2 && iArr != null && iArr.length == 8) {
            int length = (bArr.length - 2) - 0;
            try {
                byte[] bArr2 = new byte[length];
                byte b = 0;
                for (int i = 0; i < length; i++) {
                    byte b2 = (byte) (bArr[i + 0] ^ iArr[i % 8]);
                    bArr2[i] = b2;
                    b = (byte) (b ^ b2);
                }
                if (bArr[length + 0] != ((byte) ((iArr[0] ^ b) & 255)) || bArr[length + 1 + 0] != ((byte) ((iArr[1] ^ b) & 255))) {
                    return null;
                }
                return bArr2;
            } catch (Exception e) {
                C6426g.m4484a(e);
            }
        }
        return null;
    }

    /* renamed from: b */
    private static byte[] m4531b(byte[] bArr, int[] iArr) {
        if (bArr != null && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            try {
                byte[] bArr2 = new byte[length + 2];
                byte b = 0;
                for (int i = 0; i < length; i++) {
                    byte b2 = bArr[i];
                    bArr2[i] = (byte) (iArr[i % 8] ^ b2);
                    b = (byte) (b ^ b2);
                }
                bArr2[length] = (byte) (iArr[0] ^ b);
                bArr2[length + 1] = (byte) (iArr[1] ^ b);
                return bArr2;
            } catch (Exception e) {
                C6426g.m4484a(e);
            }
        }
        return null;
    }
}
