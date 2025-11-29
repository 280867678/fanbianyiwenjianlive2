package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.p299a.C4028a;
import com.efs.sdk.base.core.p304d.C4073b;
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
public final class C4103b {

    /* renamed from: a */
    private static final Random f15288a = new Random();

    /* renamed from: a */
    public static String m17889a(C4073b c4073b) {
        StringBuilder sb = new StringBuilder();
        sb.append(c4073b.f15245a.f15238a);
        sb.append("_");
        sb.append(c4073b.f15245a.f15241d);
        sb.append("_");
        sb.append(c4073b.f15245a.f15242e);
        sb.append("_");
        sb.append((int) c4073b.f15245a.f15239b);
        sb.append("_");
        sb.append(C4112d.m17922a());
        sb.append("_");
        sb.append(f15288a.nextInt(10000));
        sb.append("_");
        C4028a.m17721a();
        sb.append(C4028a.m17724b());
        return sb.toString();
    }

    /* renamed from: a */
    public static String m17890a(File file) {
        return m17900e(file);
    }

    /* renamed from: a */
    public static void m17891a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                Log.m17861e("efs.util.file", "safe close error", th);
            }
        }
    }

    /* renamed from: a */
    public static void m17892a(File file, File file2) {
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
                            Log.m17861e("efs.util.file", "error when copy", e);
                            m17891a(fileInputStream);
                            m17891a(fileOutputStream);
                            m17897b(file);
                        } catch (Throwable th) {
                            th = th;
                            m17891a(fileInputStream);
                            m17891a(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        m17891a(fileInputStream);
                        m17891a(fileOutputStream);
                        throw th;
                    }
                }
                m17891a(fileInputStream2);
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
        m17891a(fileOutputStream);
        m17897b(file);
    }

    /* renamed from: a */
    public static boolean m17893a(File file, String str) {
        return m17894a(file, str.getBytes());
    }

    /* renamed from: a */
    public static boolean m17894a(File file, byte[] bArr) {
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
                    Log.m17861e("efs.util.file", "write file error, filename is " + file.getName(), th);
                    m17891a(fileOutputStream);
                    return false;
                } finally {
                    m17891a(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static byte[] m17895a(String str) {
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
            m17891a(fileInputStream);
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            Log.m17861e("efs.util.file", "read data error", e);
            m17891a(fileInputStream2);
            return bArr;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            m17891a(fileInputStream2);
            throw th;
        }
        return bArr;
    }

    /* renamed from: b */
    public static C4073b m17896b(String str) {
        String[] split = str.split("_");
        if (split.length != 7) {
            Log.m17872w("efs.util.file", "File name error, name is ".concat(str));
            return null;
        }
        String str2 = split[0];
        String str3 = split[1];
        byte byteValue = Byte.valueOf(split[2]).byteValue();
        C4073b c4073b = new C4073b(str2, Byte.valueOf(split[3]).byteValue());
        c4073b.mo14485a(str3);
        c4073b.mo14484a(byteValue);
        return c4073b;
    }

    /* renamed from: b */
    public static void m17897b(File file) {
        File[] listFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                m17897b(file2);
            }
        }
        file.delete();
    }

    /* renamed from: c */
    public static long m17898c(File file) {
        long j = 0;
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file2 : listFiles) {
                j += m17898c(file2);
            }
            return j;
        }
        return 0 + file.length();
    }

    /* renamed from: d */
    public static List<File> m17899d(File file) {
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
                arrayList.addAll(m17899d(file2));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    private static String m17900e(File file) {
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
                    Log.m17861e("efs.util.file", "read file error", th);
                    return str;
                } finally {
                    m17891a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }
}
