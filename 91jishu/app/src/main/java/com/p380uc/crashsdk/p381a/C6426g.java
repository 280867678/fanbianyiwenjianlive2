package com.p380uc.crashsdk.p381a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.p380uc.crashsdk.C6429b;
import com.p380uc.crashsdk.C6438g;
import com.p380uc.crashsdk.JNIBridge;
import com.p380uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6475am;
import com.umeng.analytics.pro.C6537cb;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.ArrayList;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.a.g */
/* loaded from: classes.dex */
public class C6426g {

    /* renamed from: a */
    static final /* synthetic */ boolean f25809a = true;

    /* renamed from: b */
    private static Context f25810b = null;

    /* renamed from: c */
    private static String f25811c = null;

    /* renamed from: d */
    private static String f25812d = null;

    /* renamed from: e */
    private static String f25813e = null;

    /* renamed from: f */
    private static String f25814f = null;

    /* renamed from: g */
    private static String f25815g = null;

    /* renamed from: h */
    private static boolean f25816h = false;

    /* renamed from: i */
    private static final Object f25817i = new Object();

    /* renamed from: j */
    private static final char[] f25818j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static long m4486a(String str, boolean z) {
        if (!m4488a(str)) {
            try {
                long parseLong = Long.parseLong(str.trim());
                if (parseLong >= 0) {
                    return parseLong;
                }
                return 0L;
            } catch (NumberFormatException e) {
                if (z) {
                    m4483a((Throwable) e, false);
                }
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public static Context m4498a() {
        return f25810b;
    }

    /* renamed from: a */
    public static String m4492a(File file, int i, boolean z) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[i];
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    return new String(bArr, 0, read);
                }
            } catch (Throwable th) {
                th = th;
                if (z) {
                    try {
                        m4483a(th, false);
                    } finally {
                        m4495a(fileInputStream);
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
        if (r2.toLowerCase().startsWith("http") != false) goto L8;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m4487a(String str, String str2, boolean z) {
        String str3 = null;
        if (new File(str).exists()) {
            String m4535a = C6421b.m4535a(str);
            if (!m4488a(m4535a)) {
                if (z) {
                    m4535a = m4535a.trim();
                }
                str3 = m4535a;
            }
        }
        return str3 == null ? str2 : str3;
    }

    /* renamed from: a */
    private static String m4482a(String[] strArr) {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        try {
            inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec(strArr).getInputStream());
            try {
                bufferedReader = new BufferedReader(inputStreamReader, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            return sb.toString().trim();
                        }
                        sb.append(readLine);
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        m4483a(th, false);
                        return null;
                    } finally {
                        m4495a(bufferedReader);
                        m4495a(inputStreamReader);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            inputStreamReader = null;
        }
    }

    /* renamed from: a */
    public static ArrayList<String> m4493a(File file, int i) {
        BufferedReader bufferedReader;
        ArrayList<String> arrayList = new ArrayList<>();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader2, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
                int i2 = 0;
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        arrayList.add(readLine);
                        i2++;
                        if (i > 0 && i2 >= i) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileReader = fileReader2;
                        try {
                            m4483a(th, false);
                            m4495a(fileReader);
                            m4495a(bufferedReader);
                            return arrayList;
                        } catch (Throwable th2) {
                            m4495a(fileReader);
                            m4495a(bufferedReader);
                            throw th2;
                        }
                    }
                }
                m4495a(fileReader2);
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        m4495a(bufferedReader);
        return arrayList;
    }

    /* renamed from: a */
    public static void m4497a(int i) {
        if (i == 800) {
            m4464l();
        } else if (!f25809a) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public static void m4496a(Context context) {
        if (f25810b != null) {
            C6420a.m4539b("mContext is existed");
        }
        f25810b = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        f25811c = applicationInfo.dataDir;
        f25812d = applicationInfo.sourceDir;
        try {
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            f25813e = (String) obj;
        } catch (Throwable th) {
            m4483a(th, false);
        }
    }

    /* renamed from: a */
    public static void m4495a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                m4483a(th, true);
            }
        }
    }

    /* renamed from: a */
    public static void m4491a(File file, File file2) {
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
                            m4495a(fileInputStream2);
                            m4495a(fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        m4495a(fileInputStream);
                        m4495a(fileOutputStream);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    /* renamed from: a */
    public static void m4484a(Throwable th) {
        m4483a(th, false);
    }

    /* renamed from: a */
    private static void m4483a(Throwable th, boolean z) {
        if (!z) {
            try {
                if (!C6438g.m4140M()) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        th.printStackTrace();
    }

    /* renamed from: a */
    public static boolean m4494a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!m4494a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: a */
    public static boolean m4490a(File file, String str) {
        FileWriter fileWriter = null;
        try {
            fileWriter = new FileWriter(file);
            try {
                fileWriter.write(str, 0, str.length());
                return true;
            } catch (Throwable th) {
                th = th;
                fileWriter = fileWriter;
                try {
                    m4483a(th, false);
                    return false;
                } finally {
                    m4495a(fileWriter);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m4489a(File file, byte[] bArr) {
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
                    m4483a(th, false);
                    return false;
                } finally {
                    m4495a(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m4488a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: a */
    public static boolean m4485a(StringBuffer stringBuffer) {
        return stringBuffer == null || stringBuffer.length() == 0;
    }

    /* renamed from: b */
    public static String m4481b() {
        return f25811c;
    }

    /* renamed from: b */
    public static void m4480b(File file) {
        m4490a(file, "");
    }

    /* renamed from: b */
    public static void m4478b(Throwable th) {
        m4483a(th, true);
    }

    /* renamed from: b */
    public static boolean m4479b(String str) {
        return !m4488a(str);
    }

    /* renamed from: c */
    public static String m4477c() {
        return f25812d;
    }

    /* renamed from: c */
    public static String m4476c(File file) {
        String str = "";
        if (!file.exists()) {
            return str;
        }
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[LogType.UNEXP];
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
                    m4483a(th, false);
                    return str;
                } finally {
                    m4495a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }

    /* renamed from: c */
    public static String m4475c(String str) {
        try {
            byte[] bytes = str.getBytes("utf-8");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] digest = messageDigest.digest();
            int length = digest.length;
            StringBuilder sb = new StringBuilder(length * 2);
            int i = length + 0;
            for (int i2 = 0; i2 < i; i2++) {
                byte b = digest[i2];
                char[] cArr = f25818j;
                char c = cArr[(b & 240) >> 4];
                char c2 = cArr[b & C6537cb.f26430m];
                sb.append(c);
                sb.append(c2);
            }
            return sb.toString();
        } catch (Exception e) {
            C6420a.m4540a("crashsdk", "getMD5: ", e);
            return null;
        }
    }

    /* renamed from: d */
    public static String m4474d() {
        String str = f25813e;
        return str != null ? str : "";
    }

    /* renamed from: d */
    public static String m4473d(File file) {
        return m4492a(file, 64, true);
    }

    /* renamed from: e */
    public static boolean m4472e() {
        if (m4469g()) {
            return true;
        }
        return m4470f();
    }

    /* renamed from: e */
    public static byte[] m4471e(File file) {
        FileInputStream fileInputStream;
        if (!file.exists()) {
            return null;
        }
        try {
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream = new FileInputStream(file);
            try {
                fileInputStream.read(bArr);
                return bArr;
            } catch (Throwable th) {
                th = th;
                try {
                    m4483a(th, false);
                    return null;
                } finally {
                    m4495a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    /* renamed from: f */
    public static boolean m4470f() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: g */
    public static boolean m4469g() {
        int indexOf;
        String m4467i = m4467i();
        if (!m4488a(m4467i) && (indexOf = m4467i.indexOf(" root ")) > 0) {
            String substring = m4467i.substring(0, indexOf);
            if (substring.contains("x") || substring.contains(C6475am.f26134aB)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static String m4468h() {
        m4464l();
        return m4488a(f25814f) ? "" : f25814f;
    }

    /* renamed from: i */
    public static String m4467i() {
        m4464l();
        return m4488a(f25815g) ? "" : f25815g;
    }

    /* renamed from: j */
    public static void m4466j() {
        C6425f.m4504a(0, new RunnableC6424e(800), 15000L);
    }

    /* renamed from: k */
    public static void m4465k() {
        if (!C6429b.f25877d || !f25816h) {
            return;
        }
        JNIBridge.set(123, f25814f);
        JNIBridge.set(124, f25815g);
    }

    /* renamed from: l */
    private static void m4464l() {
        String trim;
        int indexOf;
        int indexOf2;
        if (f25816h) {
            return;
        }
        synchronized (f25817i) {
            if (f25816h) {
                return;
            }
            String m4482a = m4482a(new String[]{"sh", "-c", "type su"});
            if (!m4488a(m4482a) && (indexOf = (trim = m4482a.trim()).indexOf(32)) > 0 && trim.contains("/su") && (indexOf2 = trim.indexOf(47, indexOf + 1)) > 0) {
                String substring = trim.substring(indexOf2);
                f25814f = substring;
                String m4482a2 = m4482a(new String[]{"ls", "-l", substring});
                if (!m4488a(m4482a2)) {
                    f25815g = m4482a2.trim();
                }
            }
            f25816h = true;
            m4465k();
        }
    }
}
