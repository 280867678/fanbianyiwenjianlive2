package com.one.cucumber.retrofit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Process;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.retrofit.a */
/* loaded from: classes4.dex */
public class C9298a {

    /* renamed from: a */
    public static final int f30922a = 3600;

    /* renamed from: b */
    public static final int f30923b = 86400;

    /* renamed from: c */
    private static final int f30924c = 50000000;

    /* renamed from: d */
    private static final int f30925d = Integer.MAX_VALUE;

    /* renamed from: e */
    private static Map<String, C9298a> f30926e = new HashMap();

    /* renamed from: f */
    private C9300a f30927f;

    /* renamed from: a */
    public static C9298a m40518a(Context context) {
        return m40516a(context, "ACache");
    }

    /* renamed from: a */
    public static C9298a m40516a(Context context, String str) {
        return m40514a(new File(context.getCacheDir(), str), 50000000L, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static C9298a m40515a(File file) {
        return m40514a(file, 50000000L, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static C9298a m40517a(Context context, long j, int i) {
        return m40514a(new File(context.getCacheDir(), "ACache"), j, i);
    }

    /* renamed from: a */
    public static C9298a m40514a(File file, long j, int i) {
        Map<String, C9298a> map = f30926e;
        C9298a aVar = map.get(file.getAbsoluteFile() + m40498b());
        if (aVar != null) {
            return aVar;
        }
        C9298a aVar2 = new C9298a(file, j, i);
        Map<String, C9298a> map2 = f30926e;
        map2.put(file.getAbsolutePath() + m40498b(), aVar2);
        return aVar2;
    }

    /* renamed from: b */
    private static String m40498b() {
        return AbstractC17582d.f55805a + Process.myPid();
    }

    private C9298a(File file, long j, int i) {
        if (file.exists() || file.mkdirs()) {
            this.f30927f = new C9300a(file, j, i);
            return;
        }
        throw new RuntimeException("can't make dirs in " + file.getAbsolutePath());
    }

    /* renamed from: a */
    public void m40506a(String str, String str2) {
        Throwable th;
        IOException e;
        IOException e2;
        BufferedWriter bufferedWriter;
        File b = this.f30927f.m40478b(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(b), 1024);
            } catch (IOException e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(str2);
            try {
                bufferedWriter.flush();
                bufferedWriter.close();
            } catch (IOException e4) {
                e = e4;
                e.printStackTrace();
                this.f30927f.m40485a(b);
            }
        } catch (IOException e5) {
            e2 = e5;
            bufferedWriter2 = bufferedWriter;
            e2.printStackTrace();
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.flush();
                    bufferedWriter2.close();
                } catch (IOException e6) {
                    e = e6;
                    e.printStackTrace();
                    this.f30927f.m40485a(b);
                }
            }
            this.f30927f.m40485a(b);
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.flush();
                    bufferedWriter2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            this.f30927f.m40485a(b);
            throw th;
        }
        this.f30927f.m40485a(b);
    }

    /* renamed from: a */
    public void m40505a(String str, String str2, int i) {
        m40506a(str, C9302b.m40463b(i, str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* renamed from: a */
    public String m40513a(String str) {
        Throwable th;
        IOException e;
        BufferedReader bufferedReader;
        File a = this.f30927f.m40484a(str);
        ?? exists = a.exists();
        try {
            if (exists == 0) {
                return null;
            }
            try {
                bufferedReader = new BufferedReader(new FileReader(a));
                String str2 = "";
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        str2 = str2 + readLine;
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        return null;
                    }
                }
                if (!C9302b.m40456c(str2)) {
                    String d = C9302b.m40453d(str2);
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    return d;
                }
                try {
                    bufferedReader.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
                m40490i(str);
                return null;
            } catch (IOException e6) {
                e = e6;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                exists = 0;
                if (exists != 0) {
                    try {
                        exists.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public void m40502a(String str, JSONObject jSONObject) {
        m40506a(str, jSONObject.toString());
    }

    /* renamed from: a */
    public void m40501a(String str, JSONObject jSONObject, int i) {
        m40505a(str, jSONObject.toString(), i);
    }

    /* renamed from: b */
    public JSONObject m40497b(String str) {
        try {
            return new JSONObject(m40513a(str));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m40504a(String str, JSONArray jSONArray) {
        m40506a(str, jSONArray.toString());
    }

    /* renamed from: a */
    public void m40503a(String str, JSONArray jSONArray, int i) {
        m40505a(str, jSONArray.toString(), i);
    }

    /* renamed from: c */
    public JSONArray m40496c(String str) {
        try {
            return new JSONArray(m40513a(str));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m40500a(String str, byte[] bArr) {
        Throwable th;
        IOException e;
        Exception e2;
        FileOutputStream fileOutputStream;
        File b = this.f30927f.m40478b(str);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(b);
            } catch (Exception e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(bArr);
            try {
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e4) {
                e = e4;
                e.printStackTrace();
                this.f30927f.m40485a(b);
            }
        } catch (Exception e5) {
            e2 = e5;
            fileOutputStream2 = fileOutputStream;
            e2.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e6) {
                    e = e6;
                    e.printStackTrace();
                    this.f30927f.m40485a(b);
                }
            }
            this.f30927f.m40485a(b);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            this.f30927f.m40485a(b);
            throw th;
        }
        this.f30927f.m40485a(b);
    }

    /* renamed from: a */
    public void m40499a(String str, byte[] bArr, int i) {
        m40500a(str, C9302b.m40462b(i, bArr));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0053: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:30:0x0053 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] m40495d(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            com.one.cucumber.retrofit.a$a r1 = r5.f30927f     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            java.io.File r1 = com.one.cucumber.retrofit.C9298a.C9300a.m40480b(r1, r6)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            if (r2 != 0) goto Le
            return r0
        Le:
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            java.lang.String r3 = "r"
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            long r3 = r2.length()     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L52
            int r1 = (int) r3     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L52
            byte[] r1 = new byte[r1]     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L52
            r2.read(r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L52
            boolean r3 = com.one.cucumber.retrofit.C9298a.C9302b.m40466a(r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L52
            if (r3 != 0) goto L32
            byte[] r6 = com.one.cucumber.retrofit.C9298a.C9302b.m40458b(r1)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L52
            r2.close()     // Catch: java.io.IOException -> L2d
            goto L31
        L2d:
            r0 = move-exception
            r0.printStackTrace()
        L31:
            return r6
        L32:
            r2.close()     // Catch: java.io.IOException -> L36
            goto L3a
        L36:
            r1 = move-exception
            r1.printStackTrace()
        L3a:
            r5.m40490i(r6)
            return r0
        L3e:
            r6 = move-exception
            goto L44
        L40:
            r6 = move-exception
            goto L54
        L42:
            r6 = move-exception
            r2 = r0
        L44:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L51
            r2.close()     // Catch: java.io.IOException -> L4d
            goto L51
        L4d:
            r6 = move-exception
            r6.printStackTrace()
        L51:
            return r0
        L52:
            r6 = move-exception
            r0 = r2
        L54:
            if (r0 == 0) goto L5e
            r0.close()     // Catch: java.io.IOException -> L5a
            goto L5e
        L5a:
            r0 = move-exception
            r0.printStackTrace()
        L5e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.retrofit.C9298a.m40495d(java.lang.String):byte[]");
    }

    /* renamed from: a */
    public void m40508a(String str, Serializable serializable) {
        m40507a(str, serializable, -1);
    }

    /* renamed from: a */
    public void m40507a(String str, Serializable serializable, int i) {
        Throwable th;
        Exception e;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                objectOutputStream.writeObject(serializable);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (i != -1) {
                    m40499a(str, byteArray, i);
                } else {
                    m40500a(str, byteArray);
                }
                objectOutputStream.close();
            } catch (Exception e3) {
                e = e3;
                objectOutputStream2 = objectOutputStream;
                e.printStackTrace();
                objectOutputStream2.close();
            } catch (Throwable th3) {
                th = th3;
                objectOutputStream2 = objectOutputStream;
                try {
                    objectOutputStream2.close();
                } catch (IOException unused) {
                }
                throw th;
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m40494e(java.lang.String r5) {
        /*
            r4 = this;
            byte[] r5 = r4.m40495d(r5)
            r0 = 0
            if (r5 == 0) goto L64
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            java.io.ObjectInputStream r5 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.lang.Object r0 = r5.readObject()     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L4b
            r1.close()     // Catch: java.io.IOException -> L19
            goto L1d
        L19:
            r1 = move-exception
            r1.printStackTrace()
        L1d:
            r5.close()     // Catch: java.io.IOException -> L21
            goto L25
        L21:
            r5 = move-exception
            r5.printStackTrace()
        L25:
            return r0
        L26:
            r2 = move-exception
            goto L33
        L28:
            r5 = move-exception
            goto L4f
        L2a:
            r2 = move-exception
            r5 = r0
            goto L33
        L2d:
            r5 = move-exception
            r1 = r0
            goto L4f
        L30:
            r2 = move-exception
            r5 = r0
            r1 = r5
        L33:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L40
            r1.close()     // Catch: java.io.IOException -> L3c
            goto L40
        L3c:
            r1 = move-exception
            r1.printStackTrace()
        L40:
            if (r5 == 0) goto L4a
            r5.close()     // Catch: java.io.IOException -> L46
            goto L4a
        L46:
            r5 = move-exception
            r5.printStackTrace()
        L4a:
            return r0
        L4b:
            r0 = move-exception
            r3 = r0
            r0 = r5
            r5 = r3
        L4f:
            if (r1 == 0) goto L59
            r1.close()     // Catch: java.io.IOException -> L55
            goto L59
        L55:
            r1 = move-exception
            r1.printStackTrace()
        L59:
            if (r0 == 0) goto L63
            r0.close()     // Catch: java.io.IOException -> L5f
            goto L63
        L5f:
            r0 = move-exception
            r0.printStackTrace()
        L63:
            throw r5
        L64:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.retrofit.C9298a.m40494e(java.lang.String):java.lang.Object");
    }

    /* renamed from: a */
    public void m40512a(String str, Bitmap bitmap) {
        m40500a(str, C9302b.m40457c(bitmap));
    }

    /* renamed from: a */
    public void m40511a(String str, Bitmap bitmap, int i) {
        m40499a(str, C9302b.m40457c(bitmap), i);
    }

    /* renamed from: f */
    public Bitmap m40493f(String str) {
        if (m40495d(str) == null) {
            return null;
        }
        return C9302b.m40448h(m40495d(str));
    }

    /* renamed from: a */
    public void m40510a(String str, Drawable drawable) {
        m40512a(str, C9302b.m40460b(drawable));
    }

    /* renamed from: a */
    public void m40509a(String str, Drawable drawable, int i) {
        m40511a(str, C9302b.m40460b(drawable), i);
    }

    /* renamed from: g */
    public Drawable m40492g(String str) {
        if (m40495d(str) == null) {
            return null;
        }
        return C9302b.m40454d(C9302b.m40448h(m40495d(str)));
    }

    /* renamed from: h */
    public File m40491h(String str) {
        File b = this.f30927f.m40478b(str);
        if (b.exists()) {
            return b;
        }
        return null;
    }

    /* renamed from: i */
    public boolean m40490i(String str) {
        return this.f30927f.m40474c(str);
    }

    /* renamed from: a */
    public void m40519a() {
        this.f30927f.m40483b();
    }

    /* renamed from: com.one.cucumber.retrofit.a$a */
    /* loaded from: classes4.dex */
    public class C9300a {

        /* renamed from: a */
        protected File f30928a;

        /* renamed from: c */
        private final AtomicLong f30930c;

        /* renamed from: d */
        private final AtomicInteger f30931d;

        /* renamed from: e */
        private final long f30932e;

        /* renamed from: f */
        private final int f30933f;

        /* renamed from: g */
        private final Map<File, Long> f30934g;

        private C9300a(File file, long j, int i) {
            this.f30934g = Collections.synchronizedMap(new HashMap());
            this.f30928a = file;
            this.f30932e = j;
            this.f30933f = i;
            this.f30930c = new AtomicLong();
            this.f30931d = new AtomicInteger();
            m40489a();
        }

        /* renamed from: a */
        private void m40489a() {
            new Thread(new Runnable() { // from class: com.one.cucumber.retrofit.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles = C9300a.this.f30928a.listFiles();
                    if (listFiles != null) {
                        int i = 0;
                        int i2 = 0;
                        for (File file : listFiles) {
                            i = (int) (i + C9300a.this.m40479b(file));
                            i2++;
                            C9300a.this.f30934g.put(file, Long.valueOf(file.lastModified()));
                        }
                        C9300a.this.f30930c.set(i);
                        C9300a.this.f30931d.set(i2);
                    }
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m40485a(File file) {
            int i = this.f30931d.get();
            while (i + 1 > this.f30933f) {
                this.f30930c.addAndGet(-m40477c());
                i = this.f30931d.addAndGet(-1);
            }
            this.f30931d.addAndGet(1);
            long b = m40479b(file);
            long j = this.f30930c.get();
            while (j + b > this.f30932e) {
                j = this.f30930c.addAndGet(-m40477c());
            }
            this.f30930c.addAndGet(b);
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            file.setLastModified(valueOf.longValue());
            this.f30934g.put(file, valueOf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public File m40484a(String str) {
            File b = m40478b(str);
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            b.setLastModified(valueOf.longValue());
            this.f30934g.put(b, valueOf);
            return b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public File m40478b(String str) {
            File file = this.f30928a;
            return new File(file, str.hashCode() + "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public boolean m40474c(String str) {
            return m40484a(str).delete();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m40483b() {
            this.f30934g.clear();
            this.f30930c.set(0L);
            File[] listFiles = this.f30928a.listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    file.delete();
                }
            }
        }

        /* renamed from: c */
        private long m40477c() {
            File file;
            if (this.f30934g.isEmpty()) {
                return 0L;
            }
            Set<Map.Entry<File, Long>> entrySet = this.f30934g.entrySet();
            synchronized (this.f30934g) {
                file = null;
                Long l = null;
                for (Map.Entry<File, Long> entry : entrySet) {
                    if (file == null) {
                        file = entry.getKey();
                        l = entry.getValue();
                    } else {
                        Long value = entry.getValue();
                        if (value.longValue() < l.longValue()) {
                            file = entry.getKey();
                            l = value;
                        }
                    }
                }
            }
            long b = m40479b(file);
            if (file.delete()) {
                this.f30934g.remove(file);
            }
            return b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public long m40479b(File file) {
            return file.length();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.retrofit.a$b */
    /* loaded from: classes4.dex */
    public static class C9302b {

        /* renamed from: a */
        private static final char f30936a = ' ';

        private C9302b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static boolean m40456c(String str) {
            return m40452d(str.getBytes());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static boolean m40452d(byte[] bArr) {
            String[] g = m40449g(bArr);
            if (g != null && g.length == 2) {
                String str = g[0];
                while (str.startsWith("0")) {
                    str = str.substring(1, str.length());
                }
                if (System.currentTimeMillis() > Long.valueOf(str).longValue() + (Long.valueOf(g[1]).longValue() * 1000)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static String m40463b(int i, String str) {
            return m40472a(i) + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static byte[] m40462b(int i, byte[] bArr) {
            byte[] bytes = m40472a(i).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static String m40453d(String str) {
            return (str == null || !m40450f(str.getBytes())) ? str : str.substring(str.indexOf(32) + 1, str.length());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public static byte[] m40451e(byte[] bArr) {
            return m40450f(bArr) ? m40464a(bArr, m40465a(bArr, (char) f30936a) + 1, bArr.length) : bArr;
        }

        /* renamed from: f */
        private static boolean m40450f(byte[] bArr) {
            return bArr != null && bArr.length > 15 && bArr[13] == 45 && m40465a(bArr, (char) f30936a) > 14;
        }

        /* renamed from: g */
        private static String[] m40449g(byte[] bArr) {
            if (m40450f(bArr)) {
                return new String[]{new String(m40464a(bArr, 0, 13)), new String(m40464a(bArr, 14, m40465a(bArr, (char) f30936a)))};
            }
            return null;
        }

        /* renamed from: a */
        private static int m40465a(byte[] bArr, char c) {
            for (int i = 0; i < bArr.length; i++) {
                if (bArr[i] == c) {
                    return i;
                }
            }
            return -1;
        }

        /* renamed from: a */
        private static byte[] m40464a(byte[] bArr, int i, int i2) {
            int i3 = i2 - i;
            if (i3 >= 0) {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
                return bArr2;
            }
            throw new IllegalArgumentException(i + " > " + i2);
        }

        /* renamed from: a */
        private static String m40472a(int i) {
            String str = System.currentTimeMillis() + "";
            while (str.length() < 13) {
                str = "0" + str;
            }
            return str + C16737c.f52603s + i + f30936a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static byte[] m40457c(Bitmap bitmap) {
            if (bitmap == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static Bitmap m40448h(byte[] bArr) {
            if (bArr.length == 0) {
                return null;
            }
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static Bitmap m40460b(Drawable drawable) {
            if (drawable == null) {
                return null;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return createBitmap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static Drawable m40454d(Bitmap bitmap) {
            if (bitmap == null) {
                return null;
            }
            return new BitmapDrawable(bitmap);
        }
    }
}
