package com.umeng.socialize.net.dplus.cache;

import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: com.umeng.socialize.net.dplus.cache.c */
/* loaded from: classes5.dex */
public class C16419c {

    /* renamed from: a */
    private static final String f51413a = "c";

    /* renamed from: b */
    private final int f51414b = 32;

    /* renamed from: c */
    private final int f51415c = 5120;

    /* renamed from: d */
    private final int f51416d = 8;

    /* renamed from: e */
    private String f51417e;

    public C16419c(String str) {
        this.f51417e = null;
        this.f51417e = str;
    }

    /* renamed from: a */
    public double m22873a(String str) {
        File a = m22878a();
        double d = 0.0d;
        if (a != null && a.isDirectory()) {
            File[] listFiles = a.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i] != null && listFiles[i].getName().contains(str)) {
                    d += m22877a(listFiles[i].length());
                }
            }
        }
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.Writer, java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.umeng.socialize.net.dplus.cache.c] */
    /* renamed from: a */
    public boolean m22871a(String str, String str2) {
        FileOutputStream fileOutputStream;
        Throwable th;
        ?? e;
        IOException e2;
        BufferedWriter bufferedWriter;
        File b = m22869b(m22878a(), str2);
        boolean z = false;
        if (b == null) {
            return false;
        }
        C16417a aVar = new C16417a(b);
        BufferedWriter bufferedWriter2 = null;
        try {
            fileOutputStream = aVar.m22890a(true);
        } catch (IOException e3) {
            e = e3;
            e.printStackTrace();
            m22868b(b.getName());
            fileOutputStream = null;
        }
        try {
            if (fileOutputStream == null) {
                return false;
            }
            try {
            } catch (IOException e4) {
                e2 = e4;
                e = 0;
            } catch (Throwable th2) {
                th = th2;
                e = 0;
            }
            if (!TextUtils.isEmpty(str)) {
                e = new OutputStreamWriter(fileOutputStream);
                try {
                    bufferedWriter = new BufferedWriter(e);
                } catch (IOException e5) {
                    e2 = e5;
                }
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.newLine();
                    bufferedWriter.flush();
                    aVar.m22891a(fileOutputStream);
                    bufferedWriter2 = bufferedWriter;
                    z = true;
                    e = e;
                } catch (IOException e6) {
                    e2 = e6;
                    bufferedWriter2 = bufferedWriter;
                    aVar.m22888b(fileOutputStream);
                    e2.printStackTrace();
                    e = e;
                    m22876a(bufferedWriter2);
                    m22876a(e);
                    m22876a(fileOutputStream);
                    return z;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedWriter2 = bufferedWriter;
                    m22876a(bufferedWriter2);
                    m22876a(e);
                    m22876a(fileOutputStream);
                    throw th;
                }
                m22876a(bufferedWriter2);
                m22876a(e);
                m22876a(fileOutputStream);
                return z;
            }
            e = 0;
            m22876a(bufferedWriter2);
            m22876a(e);
            m22876a(fileOutputStream);
            return z;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    private File m22878a() {
        if (TextUtils.isEmpty(this.f51417e)) {
            Log.d(f51413a, "Couldn't create directory mDirPath is null");
            return null;
        }
        File file = new File(this.f51417e);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        String str = f51413a;
        Log.d(str, "Couldn't create directory" + this.f51417e);
        return null;
    }

    /* renamed from: a */
    private File m22874a(File file, String str) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        return new File(file, m22865c(str));
    }

    /* renamed from: c */
    private String m22865c(String str) {
        return String.valueOf(System.currentTimeMillis()) + str;
    }

    /* renamed from: b */
    private File m22869b(File file, String str) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        String[] list = file.list();
        if (list == null || list.length <= 0) {
            return m22874a(file, str);
        }
        File c = m22866c(file, str);
        return c == null ? m22874a(file, str) : c;
    }

    /* renamed from: c */
    private File m22866c(File file, String str) {
        File[] a = m22875a(file);
        if (a == null || a.length <= 0 || a.length <= 0) {
            return null;
        }
        File file2 = a[0];
        if (m22877a(file2.length()) > 32.0d) {
            return null;
        }
        return file2;
    }

    /* renamed from: a */
    private File[] m22875a(File file) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        File[] listFiles = file.listFiles();
        Arrays.sort(listFiles, m22870b());
        return listFiles;
    }

    /* renamed from: b */
    private Comparator<File> m22870b() {
        return new Comparator<File>() { // from class: com.umeng.socialize.net.dplus.cache.c.1
            /* renamed from: a */
            public int compare(File file, File file2) {
                return Long.valueOf(file.length()).compareTo(Long.valueOf(file2.length()));
            }
        };
    }

    /* renamed from: b */
    public boolean m22868b(String str) {
        File[] listFiles = m22878a().listFiles();
        boolean z = false;
        for (int i = 0; i < listFiles.length; i++) {
            if (listFiles[i] != null && listFiles[i].getName().contains(str)) {
                z = listFiles[i].delete();
            }
        }
        return z;
    }

    /* renamed from: a */
    private double m22877a(long j) {
        if (j <= 0) {
            return 0.0d;
        }
        double d = j;
        Double.isNaN(d);
        return d / 1024.0d;
    }

    /* renamed from: a */
    private void m22876a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public <T extends AbstractC16428f> T m22872a(String str, Class<T> cls) {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        Throwable th;
        BufferedReader bufferedReader;
        IOException e;
        T t;
        File d = m22864d(m22878a(), str);
        if (d == null) {
            return null;
        }
        try {
            fileInputStream = new C16417a(d).m22887c();
        } catch (IOException e2) {
            e2.printStackTrace();
            m22868b(d.getName());
            fileInputStream = null;
        }
        if (fileInputStream == null) {
            return null;
        }
        try {
            t = (T) m22867b(d.getName(), cls);
            inputStreamReader = new InputStreamReader(fileInputStream);
        } catch (IOException e3) {
            e = e3;
            inputStreamReader = null;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            inputStreamReader = null;
            bufferedReader = null;
        }
        try {
            bufferedReader = new BufferedReader(inputStreamReader);
            int i = 0;
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        i++;
                        Log.d(f51413a, "read file:" + i + readLine);
                        if (!TextUtils.isEmpty(readLine)) {
                            try {
                                sb.append(readLine);
                            } catch (Exception e4) {
                                e4.printStackTrace();
                                Log.e(f51413a, "read log decrypt error");
                            }
                        }
                    }
                    if (t != null) {
                        t.mo22836a(sb.toString());
                    }
                    m22876a(fileInputStream);
                    m22876a(inputStreamReader);
                    m22876a(bufferedReader);
                    return t;
                } catch (IOException e5) {
                    e = e5;
                    e.printStackTrace();
                    m22876a(fileInputStream);
                    m22876a(inputStreamReader);
                    m22876a(bufferedReader);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                m22876a(fileInputStream);
                m22876a(inputStreamReader);
                m22876a(bufferedReader);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            m22876a(fileInputStream);
            m22876a(inputStreamReader);
            m22876a(bufferedReader);
            throw th;
        }
    }

    /* renamed from: b */
    private <T extends AbstractC16428f> T m22867b(String str, Class<T> cls) {
        try {
            return cls.getConstructor(String.class).newInstance(str);
        } catch (IllegalAccessException e) {
            Log.e(f51413a, "IllegalAccessException", e);
            return null;
        } catch (IllegalArgumentException e2) {
            Log.e(f51413a, "IllegalArgumentException", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.e(f51413a, "InstantiationException", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.e(f51413a, "NoSuchMethodException", e4);
            return null;
        } catch (SecurityException e5) {
            Log.e(f51413a, "SecurityException", e5);
            return null;
        } catch (InvocationTargetException e6) {
            Log.e(f51413a, "InvocationTargetException", e6);
            return null;
        }
    }

    /* renamed from: d */
    private File m22864d(File file, String str) {
        String[] list;
        if (file == null || !file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            return null;
        }
        return m22863e(file, str);
    }

    /* renamed from: e */
    private File m22863e(File file, String str) {
        File[] a = m22875a(file);
        if (a != null && a.length > 0) {
            for (File file2 : a) {
                if (m22877a(file2.length()) <= 40 && file2.getName().endsWith(str)) {
                    return file2;
                }
                Log.e(f51413a, "getReadableFileFromFiles:file length don't legal" + file2.length());
                m22868b(file2.getName());
            }
        }
        return null;
    }
}
