package com.bumptech.glide.p138a;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.bumptech.glide.a.a */
/* loaded from: classes.dex */
public final class DiskLruCache implements Closeable {

    /* renamed from: a */
    static final String f12925a = "journal";

    /* renamed from: b */
    static final String f12926b = "journal.tmp";

    /* renamed from: c */
    static final String f12927c = "journal.bkp";

    /* renamed from: d */
    static final String f12928d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    static final String f12929e = "1";

    /* renamed from: f */
    static final long f12930f = -1;

    /* renamed from: h */
    private static final String f12931h = "CLEAN";

    /* renamed from: i */
    private static final String f12932i = "DIRTY";

    /* renamed from: j */
    private static final String f12933j = "REMOVE";

    /* renamed from: k */
    private static final String f12934k = "READ";

    /* renamed from: l */
    private final File f12936l;

    /* renamed from: m */
    private final File f12937m;

    /* renamed from: n */
    private final File f12938n;

    /* renamed from: o */
    private final File f12939o;

    /* renamed from: p */
    private final int f12940p;

    /* renamed from: q */
    private long f12941q;

    /* renamed from: r */
    private final int f12942r;

    /* renamed from: t */
    private Writer f12944t;

    /* renamed from: v */
    private int f12946v;

    /* renamed from: s */
    private long f12943s = 0;

    /* renamed from: u */
    private final LinkedHashMap<String, C2022c> f12945u = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: w */
    private long f12947w = 0;

    /* renamed from: g */
    final ThreadPoolExecutor f12935g = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC2020a());

    /* renamed from: x */
    private final Callable<Void> f12948x = new Callable<Void>() { // from class: com.bumptech.glide.a.a.1
        /* renamed from: a */
        public Void call() throws Exception {
            synchronized (DiskLruCache.this) {
                if (DiskLruCache.this.f12944t == null) {
                    return null;
                }
                DiskLruCache.this.m28702l();
                if (DiskLruCache.this.m28704j()) {
                    DiskLruCache.this.m28705i();
                    DiskLruCache.this.f12946v = 0;
                }
                return null;
            }
        }
    };

    private DiskLruCache(File file, int i, int i2, long j) {
        this.f12936l = file;
        this.f12940p = i;
        this.f12937m = new File(file, f12925a);
        this.f12938n = new File(file, f12926b);
        this.f12939o = new File(file, f12927c);
        this.f12942r = i2;
        this.f12941q = j;
    }

    /* renamed from: a */
    public static DiskLruCache m28728a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, f12927c);
            if (file2.exists()) {
                File file3 = new File(file, f12925a);
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m28727a(file2, file3, false);
                }
            }
            DiskLruCache aVar = new DiskLruCache(file, i, i2, j);
            if (aVar.f12937m.exists()) {
                try {
                    aVar.m28707g();
                    aVar.m28706h();
                    return aVar;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    aVar.m28709f();
                }
            }
            file.mkdirs();
            DiskLruCache aVar2 = new DiskLruCache(file, i, i2, j);
            aVar2.m28705i();
            return aVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: g */
    private void m28707g() throws IOException {
        StrictLineReader bVar = new StrictLineReader(new FileInputStream(this.f12937m), C2025c.f12975a);
        try {
            String a = bVar.m28673a();
            String a2 = bVar.m28673a();
            String a3 = bVar.m28673a();
            String a4 = bVar.m28673a();
            String a5 = bVar.m28673a();
            if (!f12928d.equals(a) || !"1".equals(a2) || !Integer.toString(this.f12940p).equals(a3) || !Integer.toString(this.f12942r).equals(a4) || !"".equals(a5)) {
                throw new IOException("unexpected journal header: [" + a + ", " + a2 + ", " + a4 + ", " + a5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m28712d(bVar.m28673a());
                    i++;
                } catch (EOFException unused) {
                    this.f12946v = i - this.f12945u.size();
                    if (bVar.m28671b()) {
                        m28705i();
                    } else {
                        this.f12944t = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f12937m, true), C2025c.f12975a));
                    }
                    C2025c.m28669a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            C2025c.m28669a(bVar);
            throw th;
        }
    }

    /* renamed from: d */
    private void m28712d(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith(f12933j)) {
                    this.f12945u.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C2022c cVar = this.f12945u.get(str2);
            if (cVar == null) {
                cVar = new C2022c(str2);
                this.f12945u.put(str2, cVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(f12931h)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                cVar.f12959f = true;
                cVar.f12960g = null;
                cVar.m28684a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(f12932i)) {
                cVar.f12960g = new C2021b(cVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(f12934k)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: h */
    private void m28706h() throws IOException {
        m28729a(this.f12938n);
        Iterator<C2022c> it = this.f12945u.values().iterator();
        while (it.hasNext()) {
            C2022c next = it.next();
            int i = 0;
            if (next.f12960g == null) {
                while (i < this.f12942r) {
                    this.f12943s += next.f12958e[i];
                    i++;
                }
            } else {
                next.f12960g = null;
                while (i < this.f12942r) {
                    m28729a(next.m28690a(i));
                    m28729a(next.m28683b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public synchronized void m28705i() throws IOException {
        if (this.f12944t != null) {
            m28725a(this.f12944t);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f12938n), C2025c.f12975a));
        bufferedWriter.write(f12928d);
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f12940p));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f12942r));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (C2022c cVar : this.f12945u.values()) {
            if (cVar.f12960g != null) {
                bufferedWriter.write("DIRTY " + cVar.f12957d + '\n');
            } else {
                bufferedWriter.write("CLEAN " + cVar.f12957d + cVar.m28691a() + '\n');
            }
        }
        m28725a(bufferedWriter);
        if (this.f12937m.exists()) {
            m28727a(this.f12937m, this.f12939o, true);
        }
        m28727a(this.f12938n, this.f12937m, false);
        this.f12939o.delete();
        this.f12944t = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f12937m, true), C2025c.f12975a));
    }

    /* renamed from: a */
    private static void m28729a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    private static void m28727a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m28729a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public synchronized C2023d m28724a(String str) throws IOException {
        m28703k();
        C2022c cVar = this.f12945u.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f12959f) {
            return null;
        }
        for (File file : cVar.f12954a) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f12946v++;
        this.f12944t.append((CharSequence) f12934k);
        this.f12944t.append(' ');
        this.f12944t.append((CharSequence) str);
        this.f12944t.append('\n');
        if (m28704j()) {
            this.f12935g.submit(this.f12948x);
        }
        return new C2023d(str, cVar.f12961h, cVar.f12954a, cVar.f12958e);
    }

    /* renamed from: b */
    public C2021b m28718b(String str) throws IOException {
        return m28723a(str, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized C2021b m28723a(String str, long j) throws IOException {
        m28703k();
        C2022c cVar = this.f12945u.get(str);
        if (j != -1 && (cVar == null || cVar.f12961h != j)) {
            return null;
        }
        if (cVar == null) {
            cVar = new C2022c(str);
            this.f12945u.put(str, cVar);
        } else if (cVar.f12960g != null) {
            return null;
        }
        C2021b bVar = new C2021b(cVar);
        cVar.f12960g = bVar;
        this.f12944t.append((CharSequence) f12932i);
        this.f12944t.append(' ');
        this.f12944t.append((CharSequence) str);
        this.f12944t.append('\n');
        m28719b(this.f12944t);
        return bVar;
    }

    /* renamed from: a */
    public File m28736a() {
        return this.f12936l;
    }

    /* renamed from: b */
    public synchronized long m28722b() {
        return this.f12941q;
    }

    /* renamed from: a */
    public synchronized void m28735a(long j) {
        this.f12941q = j;
        this.f12935g.submit(this.f12948x);
    }

    /* renamed from: c */
    public synchronized long m28717c() {
        return this.f12943s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m28734a(C2021b bVar, boolean z) throws IOException {
        C2022c cVar = bVar.f12951b;
        if (cVar.f12960g == bVar) {
            if (z && !cVar.f12959f) {
                for (int i = 0; i < this.f12942r; i++) {
                    if (!bVar.f12952c[i]) {
                        bVar.m28696b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!cVar.m28683b(i).exists()) {
                        bVar.m28696b();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f12942r; i2++) {
                File b = cVar.m28683b(i2);
                if (!z) {
                    m28729a(b);
                } else if (b.exists()) {
                    File a = cVar.m28690a(i2);
                    b.renameTo(a);
                    long j = cVar.f12958e[i2];
                    long length = a.length();
                    cVar.f12958e[i2] = length;
                    this.f12943s = (this.f12943s - j) + length;
                }
            }
            this.f12946v++;
            cVar.f12960g = null;
            if (cVar.f12959f || z) {
                cVar.f12959f = true;
                this.f12944t.append((CharSequence) f12931h);
                this.f12944t.append(' ');
                this.f12944t.append((CharSequence) cVar.f12957d);
                this.f12944t.append((CharSequence) cVar.m28691a());
                this.f12944t.append('\n');
                if (z) {
                    long j2 = this.f12947w;
                    this.f12947w = 1 + j2;
                    cVar.f12961h = j2;
                }
            } else {
                this.f12945u.remove(cVar.f12957d);
                this.f12944t.append((CharSequence) f12933j);
                this.f12944t.append(' ');
                this.f12944t.append((CharSequence) cVar.f12957d);
                this.f12944t.append('\n');
            }
            m28719b(this.f12944t);
            if (this.f12943s > this.f12941q || m28704j()) {
                this.f12935g.submit(this.f12948x);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public boolean m28704j() {
        int i = this.f12946v;
        return i >= 2000 && i >= this.f12945u.size();
    }

    /* renamed from: c */
    public synchronized boolean m28715c(String str) throws IOException {
        m28703k();
        C2022c cVar = this.f12945u.get(str);
        if (cVar != null && cVar.f12960g == null) {
            for (int i = 0; i < this.f12942r; i++) {
                File a = cVar.m28690a(i);
                if (a.exists() && !a.delete()) {
                    throw new IOException("failed to delete " + a);
                }
                this.f12943s -= cVar.f12958e[i];
                cVar.f12958e[i] = 0;
            }
            this.f12946v++;
            this.f12944t.append((CharSequence) f12933j);
            this.f12944t.append(' ');
            this.f12944t.append((CharSequence) str);
            this.f12944t.append('\n');
            this.f12945u.remove(str);
            if (m28704j()) {
                this.f12935g.submit(this.f12948x);
            }
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public synchronized boolean m28714d() {
        return this.f12944t == null;
    }

    /* renamed from: k */
    private void m28703k() {
        if (this.f12944t == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: e */
    public synchronized void m28711e() throws IOException {
        m28703k();
        m28702l();
        m28719b(this.f12944t);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f12944t != null) {
            Iterator it = new ArrayList(this.f12945u.values()).iterator();
            while (it.hasNext()) {
                C2022c cVar = (C2022c) it.next();
                if (cVar.f12960g != null) {
                    cVar.f12960g.m28696b();
                }
            }
            m28702l();
            m28725a(this.f12944t);
            this.f12944t = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m28702l() throws IOException {
        while (this.f12943s > this.f12941q) {
            m28715c(this.f12945u.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: f */
    public void m28709f() throws IOException {
        close();
        C2025c.m28668a(this.f12936l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m28720b(InputStream inputStream) throws IOException {
        return C2025c.m28667a((Reader) new InputStreamReader(inputStream, C2025c.f12976b));
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m28725a(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @TargetApi(26)
    /* renamed from: b */
    private static void m28719b(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$d */
    /* loaded from: classes.dex */
    public final class C2023d {

        /* renamed from: b */
        private final String f12963b;

        /* renamed from: c */
        private final long f12964c;

        /* renamed from: d */
        private final long[] f12965d;

        /* renamed from: e */
        private final File[] f12966e;

        private C2023d(String str, long j, File[] fileArr, long[] jArr) {
            this.f12963b = str;
            this.f12964c = j;
            this.f12966e = fileArr;
            this.f12965d = jArr;
        }

        /* renamed from: a */
        public C2021b m28677a() throws IOException {
            return DiskLruCache.this.m28723a(this.f12963b, this.f12964c);
        }

        /* renamed from: a */
        public File m28676a(int i) {
            return this.f12966e[i];
        }

        /* renamed from: b */
        public String m28675b(int i) throws IOException {
            return DiskLruCache.m28720b(new FileInputStream(this.f12966e[i]));
        }

        /* renamed from: c */
        public long m28674c(int i) {
            return this.f12965d[i];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$b */
    /* loaded from: classes.dex */
    public final class C2021b {

        /* renamed from: b */
        private final C2022c f12951b;

        /* renamed from: c */
        private final boolean[] f12952c;

        /* renamed from: d */
        private boolean f12953d;

        private C2021b(C2022c cVar) {
            this.f12951b = cVar;
            this.f12952c = cVar.f12959f ? null : new boolean[DiskLruCache.this.f12942r];
        }

        /* renamed from: c */
        private InputStream m28692c(int i) throws IOException {
            synchronized (DiskLruCache.this) {
                if (this.f12951b.f12960g != this) {
                    throw new IllegalStateException();
                } else if (!this.f12951b.f12959f) {
                    return null;
                } else {
                    try {
                        return new FileInputStream(this.f12951b.m28690a(i));
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        /* renamed from: a */
        public String m28699a(int i) throws IOException {
            InputStream c = m28692c(i);
            if (c != null) {
                return DiskLruCache.m28720b(c);
            }
            return null;
        }

        /* renamed from: b */
        public File m28695b(int i) throws IOException {
            File b;
            synchronized (DiskLruCache.this) {
                if (this.f12951b.f12960g == this) {
                    if (!this.f12951b.f12959f) {
                        this.f12952c[i] = true;
                    }
                    b = this.f12951b.m28683b(i);
                    if (!DiskLruCache.this.f12936l.exists()) {
                        DiskLruCache.this.f12936l.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return b;
        }

        /* renamed from: a */
        public void m28698a(int i, String str) throws IOException {
            Throwable th;
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(m28695b(i)), C2025c.f12976b);
                try {
                    outputStreamWriter2.write(str);
                    C2025c.m28669a(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    C2025c.m28669a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* renamed from: a */
        public void m28700a() throws IOException {
            DiskLruCache.this.m28734a(this, true);
            this.f12953d = true;
        }

        /* renamed from: b */
        public void m28696b() throws IOException {
            DiskLruCache.this.m28734a(this, false);
        }

        /* renamed from: c */
        public void m28693c() {
            if (!this.f12953d) {
                try {
                    m28696b();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$c */
    /* loaded from: classes.dex */
    public final class C2022c {

        /* renamed from: a */
        File[] f12954a;

        /* renamed from: b */
        File[] f12955b;

        /* renamed from: d */
        private final String f12957d;

        /* renamed from: e */
        private final long[] f12958e;

        /* renamed from: f */
        private boolean f12959f;

        /* renamed from: g */
        private C2021b f12960g;

        /* renamed from: h */
        private long f12961h;

        private C2022c(String str) {
            this.f12957d = str;
            this.f12958e = new long[DiskLruCache.this.f12942r];
            this.f12954a = new File[DiskLruCache.this.f12942r];
            this.f12955b = new File[DiskLruCache.this.f12942r];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < DiskLruCache.this.f12942r; i++) {
                sb.append(i);
                this.f12954a[i] = new File(DiskLruCache.this.f12936l, sb.toString());
                sb.append(".tmp");
                this.f12955b[i] = new File(DiskLruCache.this.f12936l, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        public String m28691a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f12958e) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m28684a(String[] strArr) throws IOException {
            if (strArr.length == DiskLruCache.this.f12942r) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f12958e[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m28681b(strArr);
                    }
                }
                return;
            }
            throw m28681b(strArr);
        }

        /* renamed from: b */
        private IOException m28681b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m28690a(int i) {
            return this.f12954a[i];
        }

        /* renamed from: b */
        public File m28683b(int i) {
            return this.f12955b[i];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$a */
    /* loaded from: classes.dex */
    private static final class ThreadFactoryC2020a implements ThreadFactory {
        private ThreadFactoryC2020a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }
}
