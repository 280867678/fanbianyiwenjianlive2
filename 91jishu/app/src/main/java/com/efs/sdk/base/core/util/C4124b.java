package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.p298a.C4049a;
import com.efs.sdk.base.core.p303d.C4094b;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* renamed from: com.efs.sdk.base.core.util.b */
/* loaded from: classes.dex */
public final class C4124b {

    /* renamed from: a */
    private static final Random f15299a = new Random();

    /* renamed from: a */
    public static String m12547a(C4094b c4094b) {
        StringBuilder sb = new StringBuilder();
        sb.append(c4094b.f15256a.f15249a);
        sb.append("_");
        sb.append(c4094b.f15256a.f15252d);
        sb.append("_");
        sb.append(c4094b.f15256a.f15253e);
        sb.append("_");
        sb.append((int) c4094b.f15256a.f15250b);
        sb.append("_");
        sb.append(C4133d.m12514a());
        sb.append("_");
        sb.append(f15299a.nextInt(10000));
        sb.append("_");
        C4049a.m12693a();
        sb.append(C4049a.m12689b());
        return sb.toString();
    }

    /* renamed from: a */
    public static String m12545a(File file) {
        return m12536e(file);
    }

    /* renamed from: a */
    public static void m12546a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                Log.m12574e("efs.util.file", "safe close error", th);
            }
        }
    }

    /* renamed from: a */
    public static void m12544a(File file, File file2) {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[524288];
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (file2.isDirectory()) {
            file2 = new File(file2, file.getName());
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int read = fileInputStream2.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    } catch (Exception e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        try {
                            Log.m12574e("efs.util.file", "error when copy", e);
                            m12546a(fileInputStream);
                            m12546a(fileOutputStream);
                            m12540b(file);
                        } catch (Throwable th) {
                            th = th;
                            m12546a(fileInputStream);
                            m12546a(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        m12546a(fileInputStream);
                        m12546a(fileOutputStream);
                        throw th;
                    }
                }
                m12546a(fileInputStream2);
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        m12546a(fileOutputStream);
        m12540b(file);
    }

    /* renamed from: a */
    public static boolean m12543a(File file, String str) {
        return m12542a(file, str.getBytes());
    }

    /* renamed from: a */
    public static boolean m12542a(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                return true;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream;
                try {
                    Log.m12574e("efs.util.file", "write file error, filename is " + file.getName(), th);
                    m12546a(fileOutputStream);
                    return false;
                } finally {
                    m12546a(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static byte[] m12541a(String str) {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[0];
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            m12546a(fileInputStream);
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            Log.m12574e("efs.util.file", "read data error", e);
            m12546a(fileInputStream2);
            return bArr;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            m12546a(fileInputStream2);
            throw th;
        }
        return bArr;
    }

    /* renamed from: b */
    public static C4094b m12539b(String str) {
        String[] split = str.split("_");
        if (split.length != 7) {
            Log.m12563w("efs.util.file", "File name error, name is ".concat(str));
            return null;
        }
        String str2 = split[0];
        String str3 = split[1];
        byte byteValue = Byte.valueOf(split[2]).byteValue();
        C4094b c4094b = new C4094b(str2, Byte.valueOf(split[3]).byteValue());
        c4094b.m12605a(str3);
        c4094b.m12607a(byteValue);
        return c4094b;
    }

    /* renamed from: b */
    public static void m12540b(File file) {
        File[] listFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                m12540b(file2);
            }
        }
        file.delete();
    }

    /* renamed from: c */
    public static long m12538c(File file) {
        long j = 0;
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file2 : listFiles) {
                j += m12538c(file2);
            }
            return j;
        }
        return 0 + file.length();
    }

    /* renamed from: d */
    public static List<File> m12537d(File file) {
        if (file.isFile()) {
            return Collections.emptyList();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length <= 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : listFiles) {
            if (file2.isFile()) {
                arrayList.add(file2);
            } else {
                arrayList.addAll(m12537d(file2));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    private static String m12536e(File file) {
        String str = "";
        if (!file.exists()) {
            return str;
        }
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[1024];
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, read));
                }
                str = sb.toString();
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream;
                try {
                    Log.m12574e("efs.util.file", "read file error", th);
                    return str;
                } finally {
                    m12546a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }
}
