package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.AbstractC3098b;
import com.android.volley.C3117m;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.android.volley.toolbox.f */
/* loaded from: classes2.dex */
public class C3128f implements AbstractC3098b {

    /* renamed from: e */
    private static final int f9377e = 5242880;

    /* renamed from: f */
    private static final float f9378f = 0.9f;

    /* renamed from: g */
    private static final int f9379g = 538183203;

    /* renamed from: a */
    private final Map<String, C3130a> f9380a;

    /* renamed from: b */
    private long f9381b;

    /* renamed from: c */
    private final File f9382c;

    /* renamed from: d */
    private final int f9383d;

    public C3128f(File file, int i) {
        this.f9380a = new LinkedHashMap(16, 0.75f, true);
        this.f9381b = 0L;
        this.f9382c = file;
        this.f9383d = i;
    }

    public C3128f(File file) {
        this(file, 5242880);
    }

    @Override // com.android.volley.AbstractC3098b
    /* renamed from: b */
    public synchronized void mo61595b() {
        File[] listFiles = this.f9382c.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        this.f9380a.clear();
        this.f9381b = 0L;
        C3117m.m61699b("Cache cleared.", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.android.volley.AbstractC3098b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.android.volley.AbstractC3098b.C3099a mo61598a(java.lang.String r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.util.Map<java.lang.String, com.android.volley.toolbox.f$a> r0 = r8.f9380a     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L6d
            com.android.volley.toolbox.f$a r0 = (com.android.volley.toolbox.C3128f.C3130a) r0     // Catch: java.lang.Throwable -> L6d
            r1 = 0
            if (r0 != 0) goto Le
            monitor-exit(r8)
            return r1
        Le:
            java.io.File r2 = r8.m61662c(r9)     // Catch: java.lang.Throwable -> L6d
            com.android.volley.toolbox.f$b r3 = new com.android.volley.toolbox.f$b     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3e
            com.android.volley.toolbox.C3128f.C3130a.m61657a(r3)     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L63
            long r4 = r2.length()     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L63
            int r6 = com.android.volley.toolbox.C3128f.C3131b.m61654a(r3)     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L63
            long r6 = (long) r6     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L63
            long r4 = r4 - r6
            int r5 = (int) r4     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L63
            byte[] r4 = m61670a(r3, r5)     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L63
            com.android.volley.b$a r9 = r0.m61655a(r4)     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L63
            r3.close()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L6d
            monitor-exit(r8)
            return r9
        L37:
            monitor-exit(r8)
            return r1
        L39:
            r0 = move-exception
            goto L40
        L3b:
            r9 = move-exception
            r3 = r1
            goto L64
        L3e:
            r0 = move-exception
            r3 = r1
        L40:
            java.lang.String r4 = "%s: %s"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L63
            r6 = 0
            java.lang.String r2 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L63
            r5[r6] = r2     // Catch: java.lang.Throwable -> L63
            r2 = 1
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L63
            r5[r2] = r0     // Catch: java.lang.Throwable -> L63
            com.android.volley.C3117m.m61699b(r4, r5)     // Catch: java.lang.Throwable -> L63
            r8.mo61594b(r9)     // Catch: java.lang.Throwable -> L63
            if (r3 == 0) goto L61
            r3.close()     // Catch: java.io.IOException -> L5f java.lang.Throwable -> L6d
            goto L61
        L5f:
            monitor-exit(r8)
            return r1
        L61:
            monitor-exit(r8)
            return r1
        L63:
            r9 = move-exception
        L64:
            if (r3 == 0) goto L6c
            r3.close()     // Catch: java.io.IOException -> L6a java.lang.Throwable -> L6d
            goto L6c
        L6a:
            monitor-exit(r8)
            return r1
        L6c:
            throw r9     // Catch: java.lang.Throwable -> L6d
        L6d:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.volley.toolbox.C3128f.mo61598a(java.lang.String):com.android.volley.b$a");
    }

    @Override // com.android.volley.AbstractC3098b
    /* renamed from: a */
    public synchronized void mo61599a() {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        if (!this.f9382c.exists()) {
            if (!this.f9382c.mkdirs()) {
                C3117m.m61697c("Unable to create cache dir %s", this.f9382c.getAbsolutePath());
            }
            return;
        }
        File[] listFiles = this.f9382c.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                BufferedInputStream bufferedInputStream2 = null;
                try {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    } catch (IOException unused) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    C3130a a = C3130a.m61657a(bufferedInputStream);
                    a.f9384a = file.length();
                    m61666a(a.f9385b, a);
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused2) {
                    }
                } catch (IOException unused3) {
                    bufferedInputStream2 = bufferedInputStream;
                    if (file != null) {
                        file.delete();
                    }
                    if (bufferedInputStream2 != null) {
                        bufferedInputStream2.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream2 = bufferedInputStream;
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            }
        }
    }

    @Override // com.android.volley.AbstractC3098b
    /* renamed from: a */
    public synchronized void mo61596a(String str, boolean z) {
        AbstractC3098b.C3099a a = mo61598a(str);
        if (a != null) {
            a.f9292e = 0L;
            if (z) {
                a.f9291d = 0L;
            }
            mo61597a(str, a);
        }
    }

    @Override // com.android.volley.AbstractC3098b
    /* renamed from: a */
    public synchronized void mo61597a(String str, AbstractC3098b.C3099a aVar) {
        m61672a(aVar.f9288a.length);
        File c = m61662c(str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(c);
            C3130a aVar2 = new C3130a(str, aVar);
            if (aVar2.m61656a(fileOutputStream)) {
                fileOutputStream.write(aVar.f9288a);
                fileOutputStream.close();
                m61666a(str, aVar2);
            } else {
                fileOutputStream.close();
                C3117m.m61699b("Failed to write header for %s", c.getAbsolutePath());
                throw new IOException();
            }
        } catch (IOException unused) {
            if (!c.delete()) {
                C3117m.m61699b("Could not clean up file %s", c.getAbsolutePath());
            }
        }
    }

    @Override // com.android.volley.AbstractC3098b
    /* renamed from: b */
    public synchronized void mo61594b(String str) {
        boolean delete = m61662c(str).delete();
        m61658e(str);
        if (!delete) {
            C3117m.m61699b("Could not delete cache entry for key=%s, filename=%s", str, m61660d(str));
        }
    }

    /* renamed from: d */
    private String m61660d(String str) {
        int length = str.length() / 2;
        String valueOf = String.valueOf(str.substring(0, length).hashCode());
        return valueOf + String.valueOf(str.substring(length).hashCode());
    }

    /* renamed from: c */
    public File m61662c(String str) {
        return new File(this.f9382c, m61660d(str));
    }

    /* renamed from: a */
    private void m61672a(int i) {
        long j;
        long j2 = i;
        if (this.f9381b + j2 >= this.f9383d) {
            if (C3117m.f9344b) {
                C3117m.m61701a("Pruning old cache entries.", new Object[0]);
            }
            long j3 = this.f9381b;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Iterator<Map.Entry<String, C3130a>> it2 = this.f9380a.entrySet().iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                C3130a value = it2.next().getValue();
                if (m61662c(value.f9385b).delete()) {
                    j = j2;
                    this.f9381b -= value.f9384a;
                } else {
                    j = j2;
                    C3117m.m61699b("Could not delete cache entry for key=%s, filename=%s", value.f9385b, m61660d(value.f9385b));
                }
                it2.remove();
                i2++;
                if (((float) (this.f9381b + j)) < this.f9383d * f9378f) {
                    break;
                }
                j2 = j;
            }
            if (C3117m.f9344b) {
                C3117m.m61701a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.f9381b - j3), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            }
        }
    }

    /* renamed from: a */
    private void m61666a(String str, C3130a aVar) {
        if (!this.f9380a.containsKey(str)) {
            this.f9381b += aVar.f9384a;
        } else {
            this.f9381b += aVar.f9384a - this.f9380a.get(str).f9384a;
        }
        this.f9380a.put(str, aVar);
    }

    /* renamed from: e */
    private void m61658e(String str) {
        C3130a aVar = this.f9380a.get(str);
        if (aVar != null) {
            this.f9381b -= aVar.f9384a;
            this.f9380a.remove(str);
        }
    }

    /* renamed from: a */
    private static byte[] m61670a(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read == -1) {
                break;
            }
            i2 += read;
        }
        if (i2 == i) {
            return bArr;
        }
        throw new IOException("Expected " + i + " bytes, read " + i2 + " bytes");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.volley.toolbox.f$a */
    /* loaded from: classes2.dex */
    public static class C3130a {

        /* renamed from: a */
        public long f9384a;

        /* renamed from: b */
        public String f9385b;

        /* renamed from: c */
        public String f9386c;

        /* renamed from: d */
        public long f9387d;

        /* renamed from: e */
        public long f9388e;

        /* renamed from: f */
        public long f9389f;

        /* renamed from: g */
        public Map<String, String> f9390g;

        private C3130a() {
        }

        public C3130a(String str, AbstractC3098b.C3099a aVar) {
            this.f9385b = str;
            this.f9384a = aVar.f9288a.length;
            this.f9386c = aVar.f9289b;
            this.f9387d = aVar.f9290c;
            this.f9388e = aVar.f9291d;
            this.f9389f = aVar.f9292e;
            this.f9390g = aVar.f9293f;
        }

        /* renamed from: a */
        public static C3130a m61657a(InputStream inputStream) throws IOException {
            C3130a aVar = new C3130a();
            if (C3128f.m61671a(inputStream) == C3128f.f9379g) {
                aVar.f9385b = C3128f.m61663c(inputStream);
                aVar.f9386c = C3128f.m61663c(inputStream);
                if (aVar.f9386c.equals("")) {
                    aVar.f9386c = null;
                }
                aVar.f9387d = C3128f.m61664b(inputStream);
                aVar.f9388e = C3128f.m61664b(inputStream);
                aVar.f9389f = C3128f.m61664b(inputStream);
                aVar.f9390g = C3128f.m61661d(inputStream);
                return aVar;
            }
            throw new IOException();
        }

        /* renamed from: a */
        public AbstractC3098b.C3099a m61655a(byte[] bArr) {
            AbstractC3098b.C3099a aVar = new AbstractC3098b.C3099a();
            aVar.f9288a = bArr;
            aVar.f9289b = this.f9386c;
            aVar.f9290c = this.f9387d;
            aVar.f9291d = this.f9388e;
            aVar.f9292e = this.f9389f;
            aVar.f9293f = this.f9390g;
            return aVar;
        }

        /* renamed from: a */
        public boolean m61656a(OutputStream outputStream) {
            try {
                C3128f.m61669a(outputStream, (int) C3128f.f9379g);
                C3128f.m61667a(outputStream, this.f9385b);
                C3128f.m61667a(outputStream, this.f9386c == null ? "" : this.f9386c);
                C3128f.m61668a(outputStream, this.f9387d);
                C3128f.m61668a(outputStream, this.f9388e);
                C3128f.m61668a(outputStream, this.f9389f);
                C3128f.m61665a(this.f9390g, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e) {
                C3117m.m61699b("%s", e.toString());
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.volley.toolbox.f$b */
    /* loaded from: classes2.dex */
    public static class C3131b extends FilterInputStream {

        /* renamed from: a */
        private int f9391a;

        private C3131b(InputStream inputStream) {
            super(inputStream);
            this.f9391a = 0;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int read = super.read();
            if (read != -1) {
                this.f9391a++;
            }
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int read = super.read(bArr, i, i2);
            if (read != -1) {
                this.f9391a += read;
            }
            return read;
        }
    }

    /* renamed from: e */
    private static int m61659e(InputStream inputStream) throws IOException {
        int read = inputStream.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    /* renamed from: a */
    static void m61669a(OutputStream outputStream, int i) throws IOException {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    /* renamed from: a */
    static int m61671a(InputStream inputStream) throws IOException {
        return (m61659e(inputStream) << 24) | (m61659e(inputStream) << 0) | 0 | (m61659e(inputStream) << 8) | (m61659e(inputStream) << 16);
    }

    /* renamed from: a */
    static void m61668a(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) (j >>> 0));
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    /* renamed from: b */
    static long m61664b(InputStream inputStream) throws IOException {
        return ((m61659e(inputStream) & 255) << 0) | 0 | ((m61659e(inputStream) & 255) << 8) | ((m61659e(inputStream) & 255) << 16) | ((m61659e(inputStream) & 255) << 24) | ((m61659e(inputStream) & 255) << 32) | ((m61659e(inputStream) & 255) << 40) | ((m61659e(inputStream) & 255) << 48) | ((255 & m61659e(inputStream)) << 56);
    }

    /* renamed from: a */
    static void m61667a(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m61668a(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    /* renamed from: c */
    static String m61663c(InputStream inputStream) throws IOException {
        return new String(m61670a(inputStream, (int) m61664b(inputStream)), "UTF-8");
    }

    /* renamed from: a */
    static void m61665a(Map<String, String> map, OutputStream outputStream) throws IOException {
        if (map != null) {
            m61669a(outputStream, map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m61667a(outputStream, entry.getKey());
                m61667a(outputStream, entry.getValue());
            }
            return;
        }
        m61669a(outputStream, 0);
    }

    /* renamed from: d */
    static Map<String, String> m61661d(InputStream inputStream) throws IOException {
        int a = m61671a(inputStream);
        Map<String, String> emptyMap = a == 0 ? Collections.emptyMap() : new HashMap<>(a);
        for (int i = 0; i < a; i++) {
            emptyMap.put(m61663c(inputStream).intern(), m61663c(inputStream).intern());
        }
        return emptyMap;
    }
}
