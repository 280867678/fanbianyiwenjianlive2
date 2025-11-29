package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TType;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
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
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.stateless.f */
/* loaded from: classes.dex */
public class UMSLUtils {

    /* renamed from: a */
    public static int f4565a;

    /* renamed from: b */
    private static final byte[] f4566b = {10, 1, 11, 5, 4, TType.f4285m, 7, 9, 23, 3, 1, 6, 8, 12, TType.f4283k, 91};

    /* renamed from: c */
    private static Object f4567c = new Object();

    /* renamed from: a */
    public static boolean m10394a(long j, long j2) {
        return j > j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* renamed from: a */
    public static boolean m10391a(Context context, String str, String str2, byte[] bArr) {
        boolean z;
        IOException e;
        Throwable th;
        Throwable th2;
        int i = 1;
        if (context == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                synchronized (f4567c) {
                    try {
                        ULog.m10325i("walle", "[stateless] begin write envelope, thread is " + Thread.currentThread());
                        File file = new File(context.getFilesDir() + "/" + UMSLConfig.f4490e);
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
                                StringBuilder T = outline.m3646T("[stateless] end write envelope, thread id ");
                                T.append(Thread.currentThread());
                                ULog.m10325i("walle", T.toString());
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
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                    }
                }
                Object[] objArr = new Object[i];
                StringBuilder T2 = outline.m3646T("[stateless] end write envelope, thread id ");
                T2.append(Thread.currentThread());
                objArr[0] = T2.toString();
                ULog.m10325i("walle", objArr);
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
            ULog.m10325i("walle", "[stateless] write envelope, e is " + e.getMessage());
            UMCrashManager.reportCrash(context, e);
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                }
            }
            StringBuilder T3 = outline.m3646T("[stateless] end write envelope, thread id ");
            T3.append(Thread.currentThread());
            ULog.m10325i("walle", T3.toString());
            i = z;
            return i;
        } catch (Throwable th9) {
            th = th9;
            ULog.m10325i("walle", "[stateless] write envelope, e is " + th.getMessage());
            UMCrashManager.reportCrash(context, th);
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
            }
            StringBuilder T4 = outline.m3646T("[stateless] end write envelope, thread id ");
            T4.append(Thread.currentThread());
            ULog.m10325i("walle", T4.toString());
            i = z;
            return i;
        }
    }

    /* renamed from: b */
    public static byte[] m10387b(byte[] bArr) {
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
    public static String m10386c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArr.length; i++) {
            stringBuffer.append(String.format("%02X", Byte.valueOf(bArr[i])));
        }
        return stringBuffer.toString().toLowerCase(Locale.US);
    }

    /* renamed from: a */
    public static byte[] m10390a(String str) {
        byte[] bArr;
        synchronized (f4567c) {
            ULog.m10325i("walle", "[stateless] begin read envelope, thread is " + Thread.currentThread());
            try {
                FileChannel channel = new RandomAccessFile(str, "r").getChannel();
                MappedByteBuffer load = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()).load();
                System.out.println(load.isLoaded());
                bArr = new byte[(int) channel.size()];
                if (load.remaining() > 0) {
                    load.get(bArr, 0, load.remaining());
                }
                ULog.m10325i("walle", "[stateless] end read envelope, thread id " + Thread.currentThread());
                try {
                    channel.close();
                } catch (IOException unused) {
                }
            } catch (IOException e) {
                ULog.m10325i("walle", "[stateless] write envelope, e is " + e.getMessage());
                throw e;
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static File m10393a(Context context) {
        File[] listFiles;
        File[] listFiles2;
        File file = null;
        try {
            synchronized (f4567c) {
                ULog.m10325i("walle", "get last envelope begin, thread is " + Thread.currentThread());
                if (!(context == null || context.getApplicationContext() == null)) {
                    String str = context.getApplicationContext().getFilesDir() + "/" + UMSLConfig.f4490e;
                    if (!TextUtils.isEmpty(str)) {
                        File file2 = new File(str);
                        if (file2.isDirectory() && (listFiles = file2.listFiles()) != null && listFiles.length > 0) {
                            for (File file3 : listFiles) {
                                if (file3 != null && file3.isDirectory() && (listFiles2 = file3.listFiles()) != null && listFiles2.length > 0) {
                                    Arrays.sort(listFiles2, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.f.1
                                        /* renamed from: a */
                                        public int compare(File file4, File file5) {
                                            int i = ((file4.lastModified() - file5.lastModified()) > 0L ? 1 : ((file4.lastModified() - file5.lastModified()) == 0L ? 0 : -1));
                                            if (i > 0) {
                                                return 1;
                                            }
                                            return i == 0 ? 0 : -1;
                                        }
                                    });
                                    File file4 = listFiles2[0];
                                    if (file4 != null && (file == null || file.lastModified() > file4.lastModified())) {
                                        file = file4;
                                    }
                                }
                            }
                        }
                    }
                }
                ULog.m10325i("walle", "get last envelope end, thread is " + Thread.currentThread());
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
        return file;
    }

    /* renamed from: a */
    public static void m10392a(Context context, String str, int i) {
        try {
            if (str == null) {
                ULog.m10325i("AmapLBS", "[lbs-build] fileDir not exist, thread is " + Thread.currentThread());
                return;
            }
            File file = new File(str);
            if (!file.isDirectory()) {
                ULog.m10325i("AmapLBS", "[lbs-build] fileDir not exist, thread is " + Thread.currentThread());
                return;
            }
            synchronized (f4567c) {
                File[] listFiles = file.listFiles();
                ULog.m10325i("AmapLBS", "[lbs-build] delete file begin " + listFiles.length + ", thread is " + Thread.currentThread());
                if (listFiles.length >= i) {
                    ULog.m10325i("AmapLBS", "[lbs-build] file size >= max");
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : listFiles) {
                        if (file2 != null) {
                            arrayList.add(file2);
                        }
                    }
                    if (arrayList.size() >= i) {
                        Collections.sort(arrayList, new Comparator<File>() { // from class: com.umeng.commonsdk.stateless.f.2
                            /* renamed from: a */
                            public int compare(File file3, File file4) {
                                if (file3 == null || file4 == null || file3.lastModified() >= file4.lastModified()) {
                                    return (file3 == null || file4 == null || file3.lastModified() != file4.lastModified()) ? 1 : 0;
                                }
                                return -1;
                            }
                        });
                        if (ULog.DEBUG) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                ULog.m10325i("AmapLBS", "[lbs-build] overrun native file is " + ((File) arrayList.get(i2)).getPath());
                            }
                        }
                        for (int i3 = 0; i3 <= arrayList.size() - i; i3++) {
                            if (arrayList.get(i3) != null) {
                                ULog.m10325i("AmapLBS", "[lbs-build] overrun remove file is " + ((File) arrayList.get(i3)).getPath());
                                try {
                                    ((File) arrayList.get(i3)).delete();
                                    arrayList.remove(i3);
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                } else {
                    ULog.m10325i("AmapLBS", "[lbs-build] file size < max");
                }
                ULog.m10325i("AmapLBS", "[lbs-build] delete file end " + listFiles.length + ", thread is " + Thread.currentThread());
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    /* renamed from: a */
    public static byte[] m10389a(byte[] bArr) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream = null;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST];
        f4565a = 0;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (!deflater.finished()) {
                try {
                    int deflate = deflater.deflate(bArr2);
                    f4565a += deflate;
                    byteArrayOutputStream2.write(bArr2, 0, deflate);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th;
                }
            }
            deflater.end();
            byteArrayOutputStream2.close();
            return byteArrayOutputStream2.toByteArray();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static byte[] m10388a(byte[] bArr, byte[] bArr2) {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(f4566b));
        return cipher.doFinal(bArr);
    }
}
