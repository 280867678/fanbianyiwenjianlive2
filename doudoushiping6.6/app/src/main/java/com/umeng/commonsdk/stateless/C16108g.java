package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.zip.Deflater;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.umeng.commonsdk.stateless.g */
/* loaded from: classes3.dex */
public class C16108g {

    /* renamed from: a */
    public static int f50117a;

    /* renamed from: b */
    private static final byte[] f50118b = {10, 1, 11, 5, 4, C16075n.f50006m, 7, 9, 23, 3, 1, 6, 8, 12, 13, 91};

    /* renamed from: c */
    private static Object f50119c = new Object();

    /* renamed from: a */
    public static boolean m24060a(long j, long j2) {
        return j > j2;
    }

    /* renamed from: a */
    public static boolean m24057a(Context context, String str, String str2, byte[] bArr) {
        boolean z;
        IOException e;
        Throwable th;
        Throwable th2;
        if (context == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                synchronized (f50119c) {
                    try {
                        C16138j.m23900a("walle", "[stateless] begin write envelope, thread is " + Thread.currentThread());
                        File file = new File(context.getFilesDir() + "/" + C16101c.f50080e);
                        if (!file.isDirectory()) {
                            file.mkdir();
                        }
                        File file2 = new File(file.getPath() + "/" + str);
                        if (!file2.isDirectory()) {
                            file2.mkdir();
                        }
                        File file3 = new File(file2.getPath() + "/" + str2);
                        if (!file3.exists()) {
                            file3.createNewFile();
                        }
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                        try {
                            fileOutputStream2.write(bArr);
                            fileOutputStream2.close();
                            try {
                                C16138j.m23900a("walle", "[stateless] end write envelope, thread id " + Thread.currentThread());
                                return true;
                            } catch (Throwable th3) {
                                th2 = th3;
                                z = true;
                                while (true) {
                                    try {
                                        break;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                    }
                                }
                                throw th2;
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            fileOutputStream = fileOutputStream2;
                            z = false;
                            while (true) {
                                break;
                                break;
                            }
                            throw th2;
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                    }
                }
            } catch (Throwable th7) {
                if (0 != 0) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                    }
                }
                C16138j.m23900a("walle", "[stateless] end write envelope, thread id " + Thread.currentThread());
                throw th7;
            }
        } catch (IOException e2) {
            e = e2;
            z = false;
        } catch (Throwable th8) {
            th = th8;
            z = false;
        }
        try {
            break;
            throw th2;
        } catch (IOException e3) {
            e = e3;
            C16138j.m23900a("walle", "[stateless] write envelope, e is " + e.getMessage());
            C16030ag.m24421a(context, e);
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                }
            }
            C16138j.m23900a("walle", "[stateless] end write envelope, thread id " + Thread.currentThread());
            return z;
        } catch (Throwable th9) {
            th = th9;
            C16138j.m23900a("walle", "[stateless] write envelope, e is " + th.getMessage());
            C16030ag.m24421a(context, th);
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
            C16138j.m23900a("walle", "[stateless] end write envelope, thread id " + Thread.currentThread());
            return z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m24056a(java.lang.String r13) throws java.io.IOException {
        /*
            java.lang.Object r0 = com.umeng.commonsdk.stateless.C16108g.f50119c
            monitor-enter(r0)
            java.lang.String r1 = "walle"
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> Lb3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb3
            r4.<init>()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r5 = "[stateless] begin read envelope, thread is "
            r4.append(r5)     // Catch: java.lang.Throwable -> Lb3
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Lb3
            r4.append(r5)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lb3
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.Throwable -> Lb3
            com.umeng.commonsdk.statistics.p407a.C16138j.m23900a(r1, r3)     // Catch: java.lang.Throwable -> Lb3
            r1 = 0
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L89
            java.lang.String r4 = "r"
            r3.<init>(r13, r4)     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L89
            java.nio.channels.FileChannel r13 = r3.getChannel()     // Catch: java.lang.Throwable -> L84 java.io.IOException -> L89
            java.nio.channels.FileChannel$MapMode r7 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            r8 = 0
            long r10 = r13.size()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            r6 = r13
            java.nio.MappedByteBuffer r1 = r6.map(r7, r8, r10)     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            java.nio.MappedByteBuffer r1 = r1.load()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            java.io.PrintStream r3 = java.lang.System.out     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            boolean r4 = r1.isLoaded()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            r3.println(r4)     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            long r3 = r13.size()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            int r4 = (int) r3     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            byte[] r3 = new byte[r4]     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            int r4 = r1.remaining()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            if (r4 <= 0) goto L5d
            int r4 = r1.remaining()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            r1.get(r3, r5, r4)     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
        L5d:
            java.lang.String r1 = "walle"
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            r6.<init>()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            java.lang.String r7 = "[stateless] end read envelope, thread id "
            r6.append(r7)     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            java.lang.Thread r7 = java.lang.Thread.currentThread()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            r6.append(r7)     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            java.lang.String r6 = r6.toString()     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            r4[r5] = r6     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            com.umeng.commonsdk.statistics.p407a.C16138j.m23900a(r1, r4)     // Catch: java.io.IOException -> L82 java.lang.Throwable -> Lac
            if (r13 == 0) goto L80
            r13.close()     // Catch: java.io.IOException -> L80 java.lang.Throwable -> Lb3
        L80:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb3
            return r3
        L82:
            r1 = move-exception
            goto L8d
        L84:
            r13 = move-exception
            r12 = r1
            r1 = r13
            r13 = r12
            goto Lad
        L89:
            r13 = move-exception
            r12 = r1
            r1 = r13
            r13 = r12
        L8d:
            java.lang.String r3 = "walle"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> Lac
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lac
            r4.<init>()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r6 = "[stateless] write envelope, e is "
            r4.append(r6)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r6 = r1.getMessage()     // Catch: java.lang.Throwable -> Lac
            r4.append(r6)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lac
            r2[r5] = r4     // Catch: java.lang.Throwable -> Lac
            com.umeng.commonsdk.statistics.p407a.C16138j.m23900a(r3, r2)     // Catch: java.lang.Throwable -> Lac
            throw r1     // Catch: java.lang.Throwable -> Lac
        Lac:
            r1 = move-exception
        Lad:
            if (r13 == 0) goto Lb2
            r13.close()     // Catch: java.io.IOException -> Lb2 java.lang.Throwable -> Lb3
        Lb2:
            throw r1     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r13 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb3
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.stateless.C16108g.m24056a(java.lang.String):byte[]");
    }

    /* renamed from: a */
    public static File m24059a(Context context) {
        Throwable th;
        File[] listFiles;
        File[] listFiles2;
        File file = null;
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            C16030ag.m24421a(context, th3);
        }
        synchronized (f50119c) {
            C16138j.m23900a("walle", "get last envelope begin, thread is " + Thread.currentThread());
            if (!(context == null || context.getApplicationContext() == null)) {
                String str = context.getApplicationContext().getFilesDir() + "/" + C16101c.f50080e;
                if (!TextUtils.isEmpty(str)) {
                    File file2 = new File(str);
                    if (file2.isDirectory() && (listFiles = file2.listFiles()) != null && listFiles.length > 0) {
                        File file3 = null;
                        for (File file4 : listFiles) {
                            try {
                                if (file4 != null && file4.isDirectory() && (listFiles2 = file4.listFiles()) != null && listFiles2.length > 0) {
                                    Arrays.sort(listFiles2, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.g.1
                                        /* renamed from: a */
                                        public int compare(File file5, File file6) {
                                            long lastModified = file5.lastModified() - file6.lastModified();
                                            if (lastModified > 0) {
                                                return 1;
                                            }
                                            return lastModified == 0 ? 0 : -1;
                                        }
                                    });
                                    File file5 = listFiles2[0];
                                    if (file5 != null && (file3 == null || file3.lastModified() > file5.lastModified())) {
                                        file3 = file5;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                file = file3;
                                throw th;
                            }
                        }
                        file = file3;
                    }
                }
            }
            C16138j.m23900a("walle", "get last envelope end, thread is " + Thread.currentThread());
            return file;
        }
    }

    /* renamed from: a */
    public static void m24058a(Context context, String str, int i) {
        try {
            if (str == null) {
                C16138j.m23900a("AmapLBS", "[lbs-build] fileDir not exist, thread is " + Thread.currentThread());
                return;
            }
            File file = new File(str);
            if (!file.isDirectory()) {
                C16138j.m23900a("AmapLBS", "[lbs-build] fileDir not exist, thread is " + Thread.currentThread());
                return;
            }
            synchronized (f50119c) {
                File[] listFiles = file.listFiles();
                C16138j.m23900a("AmapLBS", "[lbs-build] delete file begin " + listFiles.length + ", thread is " + Thread.currentThread());
                if (listFiles == null || listFiles.length < i) {
                    C16138j.m23900a("AmapLBS", "[lbs-build] file size < max");
                } else {
                    C16138j.m23900a("AmapLBS", "[lbs-build] file size >= max");
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : listFiles) {
                        if (file2 != null) {
                            arrayList.add(file2);
                        }
                    }
                    if (arrayList.size() >= i) {
                        Collections.sort(arrayList, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.g.2
                            /* renamed from: a */
                            public int compare(File file3, File file4) {
                                if (file3 == null || file4 == null || file3.lastModified() >= file4.lastModified()) {
                                    return (file3 == null || file4 == null || file3.lastModified() != file4.lastModified()) ? 1 : 0;
                                }
                                return -1;
                            }
                        });
                        if (C16138j.f50188a) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                C16138j.m23900a("AmapLBS", "[lbs-build] overrun native file is " + ((File) arrayList.get(i2)).getPath());
                            }
                        }
                        for (int i3 = 0; i3 <= arrayList.size() - i; i3++) {
                            if (arrayList.get(i3) != null) {
                                C16138j.m23900a("AmapLBS", "[lbs-build] overrun remove file is " + ((File) arrayList.get(i3)).getPath());
                                try {
                                    ((File) arrayList.get(i3)).delete();
                                    arrayList.remove(i3);
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
                C16138j.m23900a("AmapLBS", "[lbs-build] delete file end " + listFiles.length + ", thread is " + Thread.currentThread());
            }
        } catch (Throwable th) {
            C16030ag.m24421a(context, th);
        }
    }

    /* renamed from: a */
    public static byte[] m24055a(byte[] bArr) throws IOException {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        f50117a = 0;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            while (!deflater.finished()) {
                try {
                    int deflate = deflater.deflate(bArr2);
                    f50117a += deflate;
                    byteArrayOutputStream.write(bArr2, 0, deflate);
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th;
                }
            }
            deflater.end();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    /* renamed from: a */
    public static byte[] m24054a(byte[] bArr, byte[] bArr2) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, new SecretKeySpec(bArr2, JceEncryptionConstants.f8529a), new IvParameterSpec(f50118b));
        return cipher.doFinal(bArr);
    }

    /* renamed from: b */
    public static byte[] m24053b(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m24052c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArr.length; i++) {
            stringBuffer.append(String.format("%02X", Byte.valueOf(bArr[i])));
        }
        return stringBuffer.toString().toLowerCase(Locale.US);
    }
}
