package com.p385uc.crashsdk.p386a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.p385uc.crashsdk.C6771b;
import com.p385uc.crashsdk.C6780g;
import com.p385uc.crashsdk.JNIBridge;
import com.p385uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6879cb;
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
public class C6768g {

    /* renamed from: a */
    static final /* synthetic */ boolean f26567a = true;

    /* renamed from: b */
    private static Context f26568b = null;

    /* renamed from: c */
    private static String f26569c = null;

    /* renamed from: d */
    private static String f26570d = null;

    /* renamed from: e */
    private static String f26571e = null;

    /* renamed from: f */
    private static String f26572f = null;

    /* renamed from: g */
    private static String f26573g = null;

    /* renamed from: h */
    private static boolean f26574h = false;

    /* renamed from: i */
    private static final Object f26575i = new Object();

    /* renamed from: j */
    private static final char[] f26576j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static long m4615a(String str, boolean z) {
        if (!m4617a(str)) {
            try {
                long parseLong = Long.parseLong(str.trim());
                if (parseLong >= 0) {
                    return parseLong;
                }
                return 0L;
            } catch (NumberFormatException e) {
                if (z) {
                    m4612a((Throwable) e, false);
                }
            }
        }
        return 0L;
    }

    /* renamed from: a */
    public static Context m4627a() {
        return f26568b;
    }

    /* renamed from: a */
    public static String m4621a(File file, int i, boolean z) {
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
                        m4612a(th, false);
                    } finally {
                        m4624a(fileInputStream);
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
    public static String m4616a(String str, String str2, boolean z) {
        String str3 = null;
        if (new File(str).exists()) {
            String m4664a = C6763b.m4664a(str);
            if (!m4617a(m4664a)) {
                if (z) {
                    m4664a = m4664a.trim();
                }
                str3 = m4664a;
            }
        }
        return str3 == null ? str2 : str3;
    }

    /* renamed from: a */
    private static String m4611a(String[] strArr) {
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
                        m4612a(th, false);
                        return null;
                    } finally {
                        m4624a(bufferedReader);
                        m4624a(inputStreamReader);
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
    public static ArrayList<String> m4622a(File file, int i) {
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
                            m4612a(th, false);
                            m4624a(fileReader);
                            m4624a(bufferedReader);
                            return arrayList;
                        } catch (Throwable th2) {
                            m4624a(fileReader);
                            m4624a(bufferedReader);
                            throw th2;
                        }
                    }
                }
                m4624a(fileReader2);
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        m4624a(bufferedReader);
        return arrayList;
    }

    /* renamed from: a */
    public static void m4626a(int i) {
        if (i == 800) {
            m4593l();
        } else if (!f26567a) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public static void m4625a(Context context) {
        if (f26568b != null) {
            C6762a.m4668b("mContext is existed");
        }
        f26568b = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        f26569c = applicationInfo.dataDir;
        f26570d = applicationInfo.sourceDir;
        try {
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            f26571e = (String) obj;
        } catch (Throwable th) {
            m4612a(th, false);
        }
    }

    /* renamed from: a */
    public static void m4624a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                m4612a(th, true);
            }
        }
    }

    /* renamed from: a */
    public static void m4620a(File file, File file2) {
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
                            m4624a(fileInputStream2);
                            m4624a(fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        m4624a(fileInputStream);
                        m4624a(fileOutputStream);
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
    public static void m4613a(Throwable th) {
        m4612a(th, false);
    }

    /* renamed from: a */
    private static void m4612a(Throwable th, boolean z) {
        if (!z) {
            try {
                if (!C6780g.m4269M()) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        th.printStackTrace();
    }

    /* renamed from: a */
    public static boolean m4623a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!m4623a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: a */
    public static boolean m4619a(File file, String str) {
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
                    m4612a(th, false);
                    return false;
                } finally {
                    m4624a(fileWriter);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m4618a(File file, byte[] bArr) {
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
                    m4612a(th, false);
                    return false;
                } finally {
                    m4624a(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m4617a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: a */
    public static boolean m4614a(StringBuffer stringBuffer) {
        return stringBuffer == null || stringBuffer.length() == 0;
    }

    /* renamed from: b */
    public static String m4610b() {
        return f26569c;
    }

    /* renamed from: b */
    public static void m4609b(File file) {
        m4619a(file, "");
    }

    /* renamed from: b */
    public static void m4607b(Throwable th) {
        m4612a(th, true);
    }

    /* renamed from: b */
    public static boolean m4608b(String str) {
        return !m4617a(str);
    }

    /* renamed from: c */
    public static String m4606c() {
        return f26570d;
    }

    /* renamed from: c */
    public static String m4605c(File file) {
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
                    m4612a(th, false);
                    return str;
                } finally {
                    m4624a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }

    /* renamed from: c */
    public static String m4604c(String str) {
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
                char[] cArr = f26576j;
                char c = cArr[(b & 240) >> 4];
                char c2 = cArr[b & C6879cb.f27188m];
                sb.append(c);
                sb.append(c2);
            }
            return sb.toString();
        } catch (Exception e) {
            C6762a.m4669a("crashsdk", "getMD5: ", e);
            return null;
        }
    }

    /* renamed from: d */
    public static String m4603d() {
        String str = f26571e;
        return str != null ? str : "";
    }

    /* renamed from: d */
    public static String m4602d(File file) {
        return m4621a(file, 64, true);
    }

    /* renamed from: e */
    public static boolean m4601e() {
        if (m4598g()) {
            return true;
        }
        return m4599f();
    }

    /* renamed from: e */
    public static byte[] m4600e(File file) {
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
                    m4612a(th, false);
                    return null;
                } finally {
                    m4624a(fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    /* renamed from: f */
    public static boolean m4599f() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: g */
    public static boolean m4598g() {
        int indexOf;
        String m4596i = m4596i();
        if (!m4617a(m4596i) && (indexOf = m4596i.indexOf(" root ")) > 0) {
            String substring = m4596i.substring(0, indexOf);
            if (substring.contains("x") || substring.contains(C6817am.f26892aB)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static String m4597h() {
        m4593l();
        return m4617a(f26572f) ? "" : f26572f;
    }

    /* renamed from: i */
    public static String m4596i() {
        m4593l();
        return m4617a(f26573g) ? "" : f26573g;
    }

    /* renamed from: j */
    public static void m4595j() {
        C6767f.m4633a(0, new RunnableC6766e(800), 15000L);
    }

    /* renamed from: k */
    public static void m4594k() {
        if (!C6771b.f26635d || !f26574h) {
            return;
        }
        JNIBridge.set(123, f26572f);
        JNIBridge.set(124, f26573g);
    }

    /* renamed from: l */
    private static void m4593l() {
        String trim;
        int indexOf;
        int indexOf2;
        if (f26574h) {
            return;
        }
        synchronized (f26575i) {
            if (f26574h) {
                return;
            }
            String m4611a = m4611a(new String[]{"sh", "-c", "type su"});
            if (!m4617a(m4611a) && (indexOf = (trim = m4611a.trim()).indexOf(32)) > 0 && trim.contains("/su") && (indexOf2 = trim.indexOf(47, indexOf + 1)) > 0) {
                String substring = trim.substring(indexOf2);
                f26572f = substring;
                String m4611a2 = m4611a(new String[]{"ls", "-l", substring});
                if (!m4617a(m4611a2)) {
                    f26573g = m4611a2.trim();
                }
            }
            f26574h = true;
            m4594k();
        }
    }
}
