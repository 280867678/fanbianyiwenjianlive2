package cn.jiguang.p095ba;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p093az.C1001b;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.MessageDigest;

/* renamed from: cn.jiguang.ba.c */
/* loaded from: classes.dex */
public class C1018c {

    /* renamed from: a */
    private static final char[] f5537a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static String m20464a(Context context) {
        return context.getFilesDir() + File.separator + "p_an";
    }

    /* renamed from: a */
    public static String m20463a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return m20460a(new File(context.getFilesDir() + File.separator + "p_an" + File.separator + str));
        } catch (Throwable th) {
            C1001b.m20542g("FU", "[readFromFileDir] error:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.Closeable, java.lang.String] */
    /* renamed from: a */
    public static String m20460a(File file) {
        Throwable th;
        BufferedReader bufferedReader = 0;
        try {
            if (!file.exists()) {
                return bufferedReader;
            }
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                return bufferedReader.readLine();
            } catch (Throwable th2) {
                th = th2;
                try {
                    C1001b.m20542g("FU", "[readFile] error:" + th.getMessage());
                    return bufferedReader;
                } finally {
                    m20461a(bufferedReader);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = bufferedReader;
        }
    }

    /* renamed from: a */
    public static String m20458a(String str) {
        Exception e;
        FileInputStream fileInputStream;
        String str2 = "";
        FileInputStream fileInputStream2 = null;
        try {
            File file = new File(str);
            C1001b.m20547b("FU", str + "---- f ex = " + file.exists() + "  , l = " + file.length());
            fileInputStream = new FileInputStream(str);
        } catch (Exception e2) {
            e = e2;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                instance.update(bArr, 0, read);
            }
            fileInputStream.close();
            str2 = m20457a(instance.digest());
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            e.printStackTrace();
            C1001b.m20547b("FU", str + "---- m = " + str2);
            return str2;
        }
        C1001b.m20547b("FU", str + "---- m = " + str2);
        return str2;
    }

    /* renamed from: a */
    public static String m20457a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(f5537a[(bArr[i] & 240) >>> 4]);
            sb.append(f5537a[bArr[i] & 15]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m20462a(Context context, String str, String str2) {
        if (context != null) {
            try {
                m20459a(new File(context.getFilesDir() + File.separator + "p_an" + File.separator + str), str2);
            } catch (Throwable th) {
                C1001b.m20542g("FU", "saveToFileDir error:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static void m20461a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m20459a(File file, String str) {
        Throwable th;
        BufferedWriter bufferedWriter = null;
        try {
            if (!file.exists() || !TextUtils.isEmpty(str)) {
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                if (!file.exists()) {
                    file.createNewFile();
                }
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.flush();
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter;
                    try {
                        C1001b.m20542g("FU", "[saveToFile] error:" + th.getMessage());
                    } finally {
                        m20461a(bufferedWriter);
                    }
                }
            } else {
                file.delete();
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
