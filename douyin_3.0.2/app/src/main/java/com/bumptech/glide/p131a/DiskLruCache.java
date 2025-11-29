package com.bumptech.glide.p131a;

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
    static final String f11181a = "journal";

    /* renamed from: b */
    static final String f11182b = "journal.tmp";

    /* renamed from: c */
    static final String f11183c = "journal.bkp";

    /* renamed from: d */
    static final String f11184d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    static final String f11185e = "1";

    /* renamed from: f */
    static final long f11186f = -1;

    /* renamed from: h */
    private static final String f11187h = "CLEAN";

    /* renamed from: i */
    private static final String f11188i = "DIRTY";

    /* renamed from: j */
    private static final String f11189j = "REMOVE";

    /* renamed from: k */
    private static final String f11190k = "READ";

    /* renamed from: l */
    private final File f11192l;

    /* renamed from: m */
    private final File f11193m;

    /* renamed from: n */
    private final File f11194n;

    /* renamed from: o */
    private final File f11195o;

    /* renamed from: p */
    private final int f11196p;

    /* renamed from: q */
    private long f11197q;

    /* renamed from: r */
    private final int f11198r;

    /* renamed from: t */
    private Writer f11200t;

    /* renamed from: v */
    private int f11202v;

    /* renamed from: s */
    private long f11199s = 0;

    /* renamed from: u */
    private final LinkedHashMap<String, C1738c> f11201u = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: w */
    private long f11203w = 0;

    /* renamed from: g */
    final ThreadPoolExecutor f11191g = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1736a());

    /* renamed from: x */
    private final Callable<Void> f11204x = new Callable<Void>() { // from class: com.bumptech.glide.a.a.1
        /* renamed from: a */
        public Void call() throws Exception {
            synchronized (DiskLruCache.this) {
                if (DiskLruCache.this.f11200t == null) {
                    return null;
                }
                DiskLruCache.this.m25569l();
                if (DiskLruCache.this.m25571j()) {
                    DiskLruCache.this.m25572i();
                    DiskLruCache.this.f11202v = 0;
                }
                return null;
            }
        }
    };

    private DiskLruCache(File file, int i, int i2, long j) {
        this.f11192l = file;
        this.f11196p = i;
        this.f11193m = new File(file, f11181a);
        this.f11194n = new File(file, f11182b);
        this.f11195o = new File(file, f11183c);
        this.f11198r = i2;
        this.f11197q = j;
    }

    /* renamed from: a */
    public static DiskLruCache m25595a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, f11183c);
            if (file2.exists()) {
                File file3 = new File(file, f11181a);
                if (file3.exists()) {
                    file2.delete();
                } else {
                    m25594a(file2, file3, false);
                }
            }
            DiskLruCache aVar = new DiskLruCache(file, i, i2, j);
            if (aVar.f11193m.exists()) {
                try {
                    aVar.m25574g();
                    aVar.m25573h();
                    return aVar;
                } catch (IOException e) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    aVar.m25576f();
                }
            }
            file.mkdirs();
            DiskLruCache aVar2 = new DiskLruCache(file, i, i2, j);
            aVar2.m25572i();
            return aVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: g */
    private void m25574g() throws IOException {
        StrictLineReader bVar = new StrictLineReader(new FileInputStream(this.f11193m), C1741c.f11231a);
        try {
            String a = bVar.m25540a();
            String a2 = bVar.m25540a();
            String a3 = bVar.m25540a();
            String a4 = bVar.m25540a();
            String a5 = bVar.m25540a();
            if (!f11184d.equals(a) || !"1".equals(a2) || !Integer.toString(this.f11196p).equals(a3) || !Integer.toString(this.f11198r).equals(a4) || !"".equals(a5)) {
                throw new IOException("unexpected journal header: [" + a + ", " + a2 + ", " + a4 + ", " + a5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m25579d(bVar.m25540a());
                    i++;
                } catch (EOFException unused) {
                    this.f11202v = i - this.f11201u.size();
                    if (bVar.m25538b()) {
                        m25572i();
                    } else {
                        this.f11200t = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11193m, true), C1741c.f11231a));
                    }
                    C1741c.m25536a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            C1741c.m25536a(bVar);
            throw th;
        }
    }

    /* renamed from: d */
    private void m25579d(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith(f11189j)) {
                    this.f11201u.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C1738c cVar = this.f11201u.get(str2);
            if (cVar == null) {
                cVar = new C1738c(str2);
                this.f11201u.put(str2, cVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(f11187h)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                cVar.f11215f = true;
                cVar.f11216g = null;
                cVar.m25551a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(f11188i)) {
                cVar.f11216g = new C1737b(cVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(f11190k)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: h */
    private void m25573h() throws IOException {
        m25596a(this.f11194n);
        Iterator<C1738c> it = this.f11201u.values().iterator();
        while (it.hasNext()) {
            C1738c next = it.next();
            int i = 0;
            if (next.f11216g == null) {
                while (i < this.f11198r) {
                    this.f11199s += next.f11214e[i];
                    i++;
                }
            } else {
                next.f11216g = null;
                while (i < this.f11198r) {
                    m25596a(next.m25557a(i));
                    m25596a(next.m25550b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public synchronized void m25572i() throws IOException {
        if (this.f11200t != null) {
            m25592a(this.f11200t);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11194n), C1741c.f11231a));
        bufferedWriter.write(f11184d);
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f11196p));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f11198r));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (C1738c cVar : this.f11201u.values()) {
            if (cVar.f11216g != null) {
                bufferedWriter.write("DIRTY " + cVar.f11213d + '\n');
            } else {
                bufferedWriter.write("CLEAN " + cVar.f11213d + cVar.m25558a() + '\n');
            }
        }
        m25592a(bufferedWriter);
        if (this.f11193m.exists()) {
            m25594a(this.f11193m, this.f11195o, true);
        }
        m25594a(this.f11194n, this.f11193m, false);
        this.f11195o.delete();
        this.f11200t = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f11193m, true), C1741c.f11231a));
    }

    /* renamed from: a */
    private static void m25596a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    private static void m25594a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m25596a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* renamed from: a */
    public synchronized C1739d m25591a(String str) throws IOException {
        m25570k();
        C1738c cVar = this.f11201u.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f11215f) {
            return null;
        }
        for (File file : cVar.f11210a) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f11202v++;
        this.f11200t.append((CharSequence) f11190k);
        this.f11200t.append(' ');
        this.f11200t.append((CharSequence) str);
        this.f11200t.append('\n');
        if (m25571j()) {
            this.f11191g.submit(this.f11204x);
        }
        return new C1739d(str, cVar.f11217h, cVar.f11210a, cVar.f11214e);
    }

    /* renamed from: b */
    public C1737b m25585b(String str) throws IOException {
        return m25590a(str, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized C1737b m25590a(String str, long j) throws IOException {
        m25570k();
        C1738c cVar = this.f11201u.get(str);
        if (j != -1 && (cVar == null || cVar.f11217h != j)) {
            return null;
        }
        if (cVar == null) {
            cVar = new C1738c(str);
            this.f11201u.put(str, cVar);
        } else if (cVar.f11216g != null) {
            return null;
        }
        C1737b bVar = new C1737b(cVar);
        cVar.f11216g = bVar;
        this.f11200t.append((CharSequence) f11188i);
        this.f11200t.append(' ');
        this.f11200t.append((CharSequence) str);
        this.f11200t.append('\n');
        m25586b(this.f11200t);
        return bVar;
    }

    /* renamed from: a */
    public File m25603a() {
        return this.f11192l;
    }

    /* renamed from: b */
    public synchronized long m25589b() {
        return this.f11197q;
    }

    /* renamed from: a */
    public synchronized void m25602a(long j) {
        this.f11197q = j;
        this.f11191g.submit(this.f11204x);
    }

    /* renamed from: c */
    public synchronized long m25584c() {
        return this.f11199s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m25601a(C1737b bVar, boolean z) throws IOException {
        C1738c cVar = bVar.f11207b;
        if (cVar.f11216g == bVar) {
            if (z && !cVar.f11215f) {
                for (int i = 0; i < this.f11198r; i++) {
                    if (!bVar.f11208c[i]) {
                        bVar.m25563b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!cVar.m25550b(i).exists()) {
                        bVar.m25563b();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f11198r; i2++) {
                File b = cVar.m25550b(i2);
                if (!z) {
                    m25596a(b);
                } else if (b.exists()) {
                    File a = cVar.m25557a(i2);
                    b.renameTo(a);
                    long j = cVar.f11214e[i2];
                    long length = a.length();
                    cVar.f11214e[i2] = length;
                    this.f11199s = (this.f11199s - j) + length;
                }
            }
            this.f11202v++;
            cVar.f11216g = null;
            if (cVar.f11215f || z) {
                cVar.f11215f = true;
                this.f11200t.append((CharSequence) f11187h);
                this.f11200t.append(' ');
                this.f11200t.append((CharSequence) cVar.f11213d);
                this.f11200t.append((CharSequence) cVar.m25558a());
                this.f11200t.append('\n');
                if (z) {
                    long j2 = this.f11203w;
                    this.f11203w = 1 + j2;
                    cVar.f11217h = j2;
                }
            } else {
                this.f11201u.remove(cVar.f11213d);
                this.f11200t.append((CharSequence) f11189j);
                this.f11200t.append(' ');
                this.f11200t.append((CharSequence) cVar.f11213d);
                this.f11200t.append('\n');
            }
            m25586b(this.f11200t);
            if (this.f11199s > this.f11197q || m25571j()) {
                this.f11191g.submit(this.f11204x);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public boolean m25571j() {
        int i = this.f11202v;
        return i >= 2000 && i >= this.f11201u.size();
    }

    /* renamed from: c */
    public synchronized boolean m25582c(String str) throws IOException {
        m25570k();
        C1738c cVar = this.f11201u.get(str);
        if (cVar != null && cVar.f11216g == null) {
            for (int i = 0; i < this.f11198r; i++) {
                File a = cVar.m25557a(i);
                if (a.exists() && !a.delete()) {
                    throw new IOException("failed to delete " + a);
                }
                this.f11199s -= cVar.f11214e[i];
                cVar.f11214e[i] = 0;
            }
            this.f11202v++;
            this.f11200t.append((CharSequence) f11189j);
            this.f11200t.append(' ');
            this.f11200t.append((CharSequence) str);
            this.f11200t.append('\n');
            this.f11201u.remove(str);
            if (m25571j()) {
                this.f11191g.submit(this.f11204x);
            }
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public synchronized boolean m25581d() {
        return this.f11200t == null;
    }

    /* renamed from: k */
    private void m25570k() {
        if (this.f11200t == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* renamed from: e */
    public synchronized void m25578e() throws IOException {
        m25570k();
        m25569l();
        m25586b(this.f11200t);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f11200t != null) {
            Iterator it = new ArrayList(this.f11201u.values()).iterator();
            while (it.hasNext()) {
                C1738c cVar = (C1738c) it.next();
                if (cVar.f11216g != null) {
                    cVar.f11216g.m25563b();
                }
            }
            m25569l();
            m25592a(this.f11200t);
            this.f11200t = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m25569l() throws IOException {
        while (this.f11199s > this.f11197q) {
            m25582c(this.f11201u.entrySet().iterator().next().getKey());
        }
    }

    /* renamed from: f */
    public void m25576f() throws IOException {
        close();
        C1741c.m25535a(this.f11192l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m25587b(InputStream inputStream) throws IOException {
        return C1741c.m25534a((Reader) new InputStreamReader(inputStream, C1741c.f11232b));
    }

    @TargetApi(26)
    /* renamed from: a */
    private static void m25592a(Writer writer) throws IOException {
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
    private static void m25586b(Writer writer) throws IOException {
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
    public final class C1739d {

        /* renamed from: b */
        private final String f11219b;

        /* renamed from: c */
        private final long f11220c;

        /* renamed from: d */
        private final long[] f11221d;

        /* renamed from: e */
        private final File[] f11222e;

        private C1739d(String str, long j, File[] fileArr, long[] jArr) {
            this.f11219b = str;
            this.f11220c = j;
            this.f11222e = fileArr;
            this.f11221d = jArr;
        }

        /* renamed from: a */
        public C1737b m25544a() throws IOException {
            return DiskLruCache.this.m25590a(this.f11219b, this.f11220c);
        }

        /* renamed from: a */
        public File m25543a(int i) {
            return this.f11222e[i];
        }

        /* renamed from: b */
        public String m25542b(int i) throws IOException {
            return DiskLruCache.m25587b(new FileInputStream(this.f11222e[i]));
        }

        /* renamed from: c */
        public long m25541c(int i) {
            return this.f11221d[i];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$b */
    /* loaded from: classes.dex */
    public final class C1737b {

        /* renamed from: b */
        private final C1738c f11207b;

        /* renamed from: c */
        private final boolean[] f11208c;

        /* renamed from: d */
        private boolean f11209d;

        private C1737b(C1738c cVar) {
            this.f11207b = cVar;
            this.f11208c = cVar.f11215f ? null : new boolean[DiskLruCache.this.f11198r];
        }

        /* renamed from: c */
        private InputStream m25559c(int i) throws IOException {
            synchronized (DiskLruCache.this) {
                if (this.f11207b.f11216g != this) {
                    throw new IllegalStateException();
                } else if (!this.f11207b.f11215f) {
                    return null;
                } else {
                    try {
                        return new FileInputStream(this.f11207b.m25557a(i));
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        /* renamed from: a */
        public String m25566a(int i) throws IOException {
            InputStream c = m25559c(i);
            if (c != null) {
                return DiskLruCache.m25587b(c);
            }
            return null;
        }

        /* renamed from: b */
        public File m25562b(int i) throws IOException {
            File b;
            synchronized (DiskLruCache.this) {
                if (this.f11207b.f11216g == this) {
                    if (!this.f11207b.f11215f) {
                        this.f11208c[i] = true;
                    }
                    b = this.f11207b.m25550b(i);
                    if (!DiskLruCache.this.f11192l.exists()) {
                        DiskLruCache.this.f11192l.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return b;
        }

        /* renamed from: a */
        public void m25565a(int i, String str) throws IOException {
            Throwable th;
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(m25562b(i)), C1741c.f11232b);
                try {
                    outputStreamWriter2.write(str);
                    C1741c.m25536a(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    C1741c.m25536a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* renamed from: a */
        public void m25567a() throws IOException {
            DiskLruCache.this.m25601a(this, true);
            this.f11209d = true;
        }

        /* renamed from: b */
        public void m25563b() throws IOException {
            DiskLruCache.this.m25601a(this, false);
        }

        /* renamed from: c */
        public void m25560c() {
            if (!this.f11209d) {
                try {
                    m25563b();
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$c */
    /* loaded from: classes.dex */
    public final class C1738c {

        /* renamed from: a */
        File[] f11210a;

        /* renamed from: b */
        File[] f11211b;

        /* renamed from: d */
        private final String f11213d;

        /* renamed from: e */
        private final long[] f11214e;

        /* renamed from: f */
        private boolean f11215f;

        /* renamed from: g */
        private C1737b f11216g;

        /* renamed from: h */
        private long f11217h;

        private C1738c(String str) {
            this.f11213d = str;
            this.f11214e = new long[DiskLruCache.this.f11198r];
            this.f11210a = new File[DiskLruCache.this.f11198r];
            this.f11211b = new File[DiskLruCache.this.f11198r];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < DiskLruCache.this.f11198r; i++) {
                sb.append(i);
                this.f11210a[i] = new File(DiskLruCache.this.f11192l, sb.toString());
                sb.append(".tmp");
                this.f11211b[i] = new File(DiskLruCache.this.f11192l, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        public String m25558a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f11214e) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m25551a(String[] strArr) throws IOException {
            if (strArr.length == DiskLruCache.this.f11198r) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f11214e[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m25548b(strArr);
                    }
                }
                return;
            }
            throw m25548b(strArr);
        }

        /* renamed from: b */
        private IOException m25548b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        public File m25557a(int i) {
            return this.f11210a[i];
        }

        /* renamed from: b */
        public File m25550b(int i) {
            return this.f11211b[i];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.a.a$a */
    /* loaded from: classes.dex */
    private static final class ThreadFactoryC1736a implements ThreadFactory {
        private ThreadFactoryC1736a() {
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
