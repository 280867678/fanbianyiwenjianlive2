package com.p381uc.crashsdk.p382a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.p381uc.crashsdk.C6402b;
import com.p381uc.crashsdk.C6411g;
import com.p381uc.crashsdk.JNIBridge;
import com.p381uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6510cb;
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
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.a.g */
/* loaded from: classes.dex */
public class C6399g {

    /* renamed from: a */
    static final /* synthetic */ boolean f23652a = true;

    /* renamed from: b */
    private static Context f23653b = null;

    /* renamed from: c */
    private static String f23654c = null;

    /* renamed from: d */
    private static String f23655d = null;

    /* renamed from: e */
    private static String f23656e = null;

    /* renamed from: f */
    private static String f23657f = null;

    /* renamed from: g */
    private static String f23658g = null;

    /* renamed from: h */
    private static boolean f23659h = false;

    /* renamed from: i */
    private static final Object f23660i = new Object();

    /* renamed from: j */
    private static final char[] f23661j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static long m27606a(String str, boolean z) {
        if (!m27621a(str)) {
            try {
                long parseLong = Long.parseLong(str.trim());
                if (parseLong >= 0) {
                    return parseLong;
                }
                return 0L;
            } catch (NumberFormatException e) {
                if (z) {
                    m27617a((Throwable) e, false);
                }
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public static Context m27607a() {
        return f23653b;
    }

    /* renamed from: a */
    public static String m27608a(File file, int i, boolean z) {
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
                        m27617a(th, false);
                    } finally {
                        m27614a(fileInputStream);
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
    public static String m27609a(String str, String str2, boolean z) {
        String str3 = null;
        if (new File(str).exists()) {
            String m27569a = C6394b.m27569a(str);
            if (!m27621a(m27569a)) {
                if (z) {
                    m27569a = m27569a.trim();
                }
                str3 = m27569a;
            }
        }
        return str3 == null ? str2 : str3;
    }

    /* renamed from: a */
    private static String m27610a(String[] strArr) {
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
                        m27617a(th, false);
                        return null;
                    } finally {
                        m27614a(bufferedReader);
                        m27614a(inputStreamReader);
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
    public static ArrayList<String> m27611a(File file, int i) {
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
                            m27617a(th, false);
                            m27614a(fileReader);
                            m27614a(bufferedReader);
                            return arrayList;
                        } catch (Throwable th2) {
                            m27614a(fileReader);
                            m27614a(bufferedReader);
                            throw th2;
                        }
                    }
                }
                m27614a(fileReader2);
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        m27614a(bufferedReader);
        return arrayList;
    }

    /* renamed from: a */
    public static void m27612a(int i) {
        if (i == 800) {
            m27640l();
        } else if (!f23652a) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public static void m27613a(Context context) {
        if (f23653b != null) {
            C6393a.m27565b("mContext is existed");
        }
        f23653b = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        f23654c = applicationInfo.dataDir;
        f23655d = applicationInfo.sourceDir;
        try {
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            f23656e = (String) obj;
        } catch (Throwable th) {
            m27617a(th, false);
        }
    }

    /* renamed from: a */
    public static void m27614a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                m27617a(th, true);
            }
        }
    }

    /* renamed from: a */
    public static void m27615a(File file, File file2) {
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
                            m27614a(fileInputStream2);
                            m27614a(fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        m27614a(fileInputStream);
                        m27614a(fileOutputStream);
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
    public static void m27616a(Throwable th) {
        m27617a(th, false);
    }

    /* renamed from: a */
    private static void m27617a(Throwable th, boolean z) {
        if (!z) {
            try {
                if (!C6411g.m27964M()) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        th.printStackTrace();
    }

    /* renamed from: a */
    public static boolean m27618a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!m27618a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: a */
    public static boolean m27619a(File file, String str) {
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
                    m27617a(th, false);
                    return false;
                } finally {
                    m27614a(fileWriter);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m27620a(File file, byte[] bArr) {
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
                    m27617a(th, false);
                    return false;
                } finally {
                    m27614a(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m27621a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: a */
    public static boolean m27622a(StringBuffer stringBuffer) {
        return stringBuffer == null || stringBuffer.length() == 0;
    }

    /* renamed from: b */
    public static String m27623b() {
        return f23654c;
    }

    /* renamed from: b */
    public static void m27624b(File file) {
        m27619a(file, "");
    }

    /* renamed from: b */
    public static void m27625b(Throwable th) {
        m27617a(th, true);
    }

    /* renamed from: b */
    public static boolean m27626b(String str) {
        return !m27621a(str);
    }

    /* renamed from: c */
    public static String m27627c() {
        return f23655d;
    }

    /* renamed from: c */
    public static String m27628c(File file) {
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
                    m27617a(th, false);
                    return str;
                } finally {
                    m27614a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }

    /* renamed from: c */
    public static String m27629c(String str) {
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
                char[] cArr = f23661j;
                char c = cArr[(b & 240) >> 4];
                char c2 = cArr[b & C6510cb.f24269m];
                sb.append(c);
                sb.append(c2);
            }
            return sb.toString();
        } catch (Exception e) {
            C6393a.m27564a("crashsdk", "getMD5: ", e);
            return null;
        }
    }

    /* renamed from: d */
    public static String m27630d() {
        String str = f23656e;
        return str != null ? str : "";
    }

    /* renamed from: d */
    public static String m27631d(File file) {
        return m27608a(file, 64, true);
    }

    /* renamed from: e */
    public static boolean m27632e() {
        if (m27635g()) {
            return true;
        }
        return m27634f();
    }

    /* renamed from: e */
    public static byte[] m27633e(File file) {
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
                    m27617a(th, false);
                    return null;
                } finally {
                    m27614a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    /* renamed from: f */
    public static boolean m27634f() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: g */
    public static boolean m27635g() {
        int indexOf;
        String m27637i = m27637i();
        if (!m27621a(m27637i) && (indexOf = m27637i.indexOf(" root ")) > 0) {
            String substring = m27637i.substring(0, indexOf);
            if (substring.contains("x") || substring.contains(C6448am.f23973aB)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static String m27636h() {
        m27640l();
        return m27621a(f23657f) ? "" : f23657f;
    }

    /* renamed from: i */
    public static String m27637i() {
        m27640l();
        return m27621a(f23658g) ? "" : f23658g;
    }

    /* renamed from: j */
    public static void m27638j() {
        C6398f.m27602a(0, new RunnableC6397e(800), 15000L);
    }

    /* renamed from: k */
    public static void m27639k() {
        if (!C6402b.f23720d || !f23659h) {
            return;
        }
        JNIBridge.set(123, f23657f);
        JNIBridge.set(124, f23658g);
    }

    /* renamed from: l */
    private static void m27640l() {
        String trim;
        int indexOf;
        int indexOf2;
        if (f23659h) {
            return;
        }
        synchronized (f23660i) {
            if (f23659h) {
                return;
            }
            String m27610a = m27610a(new String[]{"sh", "-c", "type su"});
            if (!m27621a(m27610a) && (indexOf = (trim = m27610a.trim()).indexOf(32)) > 0 && trim.contains("/su") && (indexOf2 = trim.indexOf(47, indexOf + 1)) > 0) {
                String substring = trim.substring(indexOf2);
                f23657f = substring;
                String m27610a2 = m27610a(new String[]{"ls", "-l", substring});
                if (!m27621a(m27610a2)) {
                    f23658g = m27610a2.trim();
                }
            }
            f23659h = true;
            m27639k();
        }
    }
}
