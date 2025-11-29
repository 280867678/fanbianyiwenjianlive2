package com.bumptech.glide.k;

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

/* compiled from: DiskLruCache.java */
/* loaded from: classes.dex */
public final class a implements Closeable {
    static final String C0 = "journal";
    static final String D0 = "journal.tmp";
    static final String E0 = "journal.bkp";
    static final String F0 = "libcore.io.DiskLruCache";
    static final String G0 = "1";
    static final long H0 = -1;
    private static final String I0 = "CLEAN";
    private static final String J0 = "DIRTY";
    private static final String K0 = "REMOVE";
    private static final String L0 = "READ";
    private final File o0;
    private final File p0;
    private final File q0;
    private final File r0;
    private final int s0;
    private long t0;
    private final int u0;
    private Writer w0;
    private int y0;
    private long v0 = 0;
    private final LinkedHashMap<String, d> x0 = new LinkedHashMap<>(0, 0.75f, true);
    private long z0 = 0;
    final ThreadPoolExecutor A0 = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    private final Callable<Void> B0 = new CallableC0137a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: com.bumptech.glide.k.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class CallableC0137a implements Callable<Void> {
        CallableC0137a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (a.this) {
                if (a.this.w0 == null) {
                    return null;
                }
                a.this.Z();
                if (a.this.V()) {
                    a.this.Y();
                    a.this.y0 = 0;
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0137a aVar) {
            this();
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        private final d f3699a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean[] f3700b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f3701c;

        /* synthetic */ c(a aVar, d dVar, CallableC0137a aVar2) {
            this(dVar);
        }

        private InputStream c(int i) throws IOException {
            synchronized (a.this) {
                if (this.f3699a.f != this) {
                    throw new IllegalStateException();
                } else if (!this.f3699a.e) {
                    return null;
                } else {
                    try {
                        return new FileInputStream(this.f3699a.a(i));
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        private c(d dVar) {
            this.f3699a = dVar;
            this.f3700b = dVar.e ? null : new boolean[a.this.u0];
        }

        public File a(int i) throws IOException {
            File b2;
            synchronized (a.this) {
                if (this.f3699a.f == this) {
                    if (!this.f3699a.e) {
                        this.f3700b[i] = true;
                    }
                    b2 = this.f3699a.b(i);
                    if (!a.this.o0.exists()) {
                        a.this.o0.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return b2;
        }

        public String b(int i) throws IOException {
            InputStream c2 = c(i);
            if (c2 != null) {
                return a.b(c2);
            }
            return null;
        }

        public void b() {
            if (!this.f3701c) {
                try {
                    a();
                } catch (IOException unused) {
                }
            }
        }

        public void c() throws IOException {
            a.this.a(this, true);
            this.f3701c = true;
        }

        public void a(int i, String str) throws IOException {
            Throwable th;
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(a(i)), com.bumptech.glide.k.c.f3712b);
                try {
                    outputStreamWriter2.write(str);
                    com.bumptech.glide.k.c.a(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    com.bumptech.glide.k.c.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public void a() throws IOException {
            a.this.a(this, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f3703a;

        /* renamed from: b  reason: collision with root package name */
        private final long[] f3704b;

        /* renamed from: c  reason: collision with root package name */
        File[] f3705c;

        /* renamed from: d  reason: collision with root package name */
        File[] f3706d;
        private boolean e;
        private c f;
        private long g;

        /* synthetic */ d(a aVar, String str, CallableC0137a aVar2) {
            this(str);
        }

        private d(String str) {
            this.f3703a = str;
            this.f3704b = new long[a.this.u0];
            this.f3705c = new File[a.this.u0];
            this.f3706d = new File[a.this.u0];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < a.this.u0; i++) {
                sb.append(i);
                this.f3705c[i] = new File(a.this.o0, sb.toString());
                sb.append(".tmp");
                this.f3706d[i] = new File(a.this.o0, sb.toString());
                sb.setLength(length);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String[] strArr) throws IOException {
            if (strArr.length == a.this.u0) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f3704b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw a(strArr);
                    }
                }
                return;
            }
            throw a(strArr);
        }

        public String a() throws IOException {
            long[] jArr;
            StringBuilder sb = new StringBuilder();
            for (long j : this.f3704b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public File b(int i) {
            return this.f3706d[i];
        }

        private IOException a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File a(int i) {
            return this.f3705c[i];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        private final String f3707a;

        /* renamed from: b  reason: collision with root package name */
        private final long f3708b;

        /* renamed from: c  reason: collision with root package name */
        private final long[] f3709c;

        /* renamed from: d  reason: collision with root package name */
        private final File[] f3710d;

        /* synthetic */ e(a aVar, String str, long j, File[] fileArr, long[] jArr, CallableC0137a aVar2) {
            this(str, j, fileArr, jArr);
        }

        public c a() throws IOException {
            return a.this.a(this.f3707a, this.f3708b);
        }

        public long b(int i) {
            return this.f3709c[i];
        }

        public String c(int i) throws IOException {
            return a.b(new FileInputStream(this.f3710d[i]));
        }

        private e(String str, long j, File[] fileArr, long[] jArr) {
            this.f3707a = str;
            this.f3708b = j;
            this.f3710d = fileArr;
            this.f3709c = jArr;
        }

        public File a(int i) {
            return this.f3710d[i];
        }
    }

    private a(File file, int i, int i2, long j) {
        this.o0 = file;
        this.s0 = i;
        this.p0 = new File(file, C0);
        this.q0 = new File(file, D0);
        this.r0 = new File(file, E0);
        this.u0 = i2;
        this.t0 = j;
    }

    private void U() {
        if (this.w0 == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean V() {
        int i = this.y0;
        return i >= 2000 && i >= this.x0.size();
    }

    private void W() throws IOException {
        a(this.q0);
        Iterator<d> it = this.x0.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.u0) {
                    this.v0 += next.f3704b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.u0) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void X() throws IOException {
        com.bumptech.glide.k.b bVar = new com.bumptech.glide.k.b(new FileInputStream(this.p0), com.bumptech.glide.k.c.f3711a);
        try {
            String R = bVar.R();
            String R2 = bVar.R();
            String R3 = bVar.R();
            String R4 = bVar.R();
            String R5 = bVar.R();
            if (!F0.equals(R) || !"1".equals(R2) || !Integer.toString(this.s0).equals(R3) || !Integer.toString(this.u0).equals(R4) || !"".equals(R5)) {
                throw new IOException("unexpected journal header: [" + R + ", " + R2 + ", " + R4 + ", " + R5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    h(bVar.R());
                    i++;
                } catch (EOFException unused) {
                    this.y0 = i - this.x0.size();
                    if (bVar.Q()) {
                        Y();
                    } else {
                        this.w0 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.p0, true), com.bumptech.glide.k.c.f3711a));
                    }
                    com.bumptech.glide.k.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bumptech.glide.k.c.a(bVar);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Y() throws IOException {
        if (this.w0 != null) {
            a(this.w0);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.q0), com.bumptech.glide.k.c.f3711a));
        bufferedWriter.write(F0);
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.s0));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.u0));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (d dVar : this.x0.values()) {
            if (dVar.f != null) {
                bufferedWriter.write("DIRTY " + dVar.f3703a + '\n');
            } else {
                bufferedWriter.write("CLEAN " + dVar.f3703a + dVar.a() + '\n');
            }
        }
        a(bufferedWriter);
        if (this.p0.exists()) {
            a(this.p0, this.r0, true);
        }
        a(this.q0, this.p0, false);
        this.r0.delete();
        this.w0 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.p0, true), com.bumptech.glide.k.c.f3711a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() throws IOException {
        while (this.v0 > this.t0) {
            g(this.x0.entrySet().iterator().next().getKey());
        }
    }

    private void h(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith(K0)) {
                    this.x0.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            d dVar = this.x0.get(str2);
            if (dVar == null) {
                dVar = new d(this, str2, null);
                this.x0.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(I0)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.e = true;
                dVar.f = null;
                dVar.b(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(J0)) {
                dVar.f = new c(this, dVar, null);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(L0)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    public void Q() throws IOException {
        close();
        com.bumptech.glide.k.c.a(this.o0);
    }

    public File R() {
        return this.o0;
    }

    public synchronized long S() {
        return this.t0;
    }

    public synchronized long T() {
        return this.v0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.w0 != null) {
            Iterator it = new ArrayList(this.x0.values()).iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.f != null) {
                    dVar.f.a();
                }
            }
            Z();
            a(this.w0);
            this.w0 = null;
        }
    }

    public synchronized void flush() throws IOException {
        U();
        Z();
        b(this.w0);
    }

    public synchronized boolean g(String str) throws IOException {
        U();
        d dVar = this.x0.get(str);
        if (dVar != null && dVar.f == null) {
            for (int i = 0; i < this.u0; i++) {
                File a2 = dVar.a(i);
                if (a2.exists() && !a2.delete()) {
                    throw new IOException("failed to delete " + a2);
                }
                this.v0 -= dVar.f3704b[i];
                dVar.f3704b[i] = 0;
            }
            this.y0++;
            this.w0.append((CharSequence) K0);
            this.w0.append(' ');
            this.w0.append((CharSequence) str);
            this.w0.append('\n');
            this.x0.remove(str);
            if (V()) {
                this.A0.submit(this.B0);
            }
            return true;
        }
        return false;
    }

    public synchronized boolean isClosed() {
        return this.w0 == null;
    }

    public synchronized void m(long j) {
        this.t0 = j;
        this.A0.submit(this.B0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(InputStream inputStream) throws IOException {
        return com.bumptech.glide.k.c.a((Reader) new InputStreamReader(inputStream, com.bumptech.glide.k.c.f3712b));
    }

    public c e(String str) throws IOException {
        return a(str, -1L);
    }

    public synchronized e f(String str) throws IOException {
        U();
        d dVar = this.x0.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.e) {
            return null;
        }
        for (File file : dVar.f3705c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.y0++;
        this.w0.append((CharSequence) L0);
        this.w0.append(' ');
        this.w0.append((CharSequence) str);
        this.w0.append('\n');
        if (V()) {
            this.A0.submit(this.B0);
        }
        return new e(this, str, dVar.g, dVar.f3705c, dVar.f3704b, null);
    }

    @TargetApi(26)
    private static void b(Writer writer) throws IOException {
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

    public static a a(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            File file2 = new File(file, E0);
            if (file2.exists()) {
                File file3 = new File(file, C0);
                if (file3.exists()) {
                    file2.delete();
                } else {
                    a(file2, file3, false);
                }
            }
            a aVar = new a(file, i, i2, j);
            if (aVar.p0.exists()) {
                try {
                    aVar.X();
                    aVar.W();
                    return aVar;
                } catch (IOException e2) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                    aVar.Q();
                }
            }
            file.mkdirs();
            a aVar2 = new a(file, i, i2, j);
            aVar2.Y();
            return aVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    private static void a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized c a(String str, long j) throws IOException {
        U();
        d dVar = this.x0.get(str);
        if (j != -1 && (dVar == null || dVar.g != j)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, null);
            this.x0.put(str, dVar);
        } else if (dVar.f != null) {
            return null;
        }
        c cVar = new c(this, dVar, null);
        dVar.f = cVar;
        this.w0.append((CharSequence) J0);
        this.w0.append(' ');
        this.w0.append((CharSequence) str);
        this.w0.append('\n');
        b(this.w0);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(c cVar, boolean z) throws IOException {
        d dVar = cVar.f3699a;
        if (dVar.f == cVar) {
            if (z && !dVar.e) {
                for (int i = 0; i < this.u0; i++) {
                    if (!cVar.f3700b[i]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!dVar.b(i).exists()) {
                        cVar.a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.u0; i2++) {
                File b2 = dVar.b(i2);
                if (!z) {
                    a(b2);
                } else if (b2.exists()) {
                    File a2 = dVar.a(i2);
                    b2.renameTo(a2);
                    long j = dVar.f3704b[i2];
                    long length = a2.length();
                    dVar.f3704b[i2] = length;
                    this.v0 = (this.v0 - j) + length;
                }
            }
            this.y0++;
            dVar.f = null;
            if (dVar.e || z) {
                dVar.e = true;
                this.w0.append((CharSequence) I0);
                this.w0.append(' ');
                this.w0.append((CharSequence) dVar.f3703a);
                this.w0.append((CharSequence) dVar.a());
                this.w0.append('\n');
                if (z) {
                    long j2 = this.z0;
                    this.z0 = 1 + j2;
                    dVar.g = j2;
                }
            } else {
                this.x0.remove(dVar.f3703a);
                this.w0.append((CharSequence) K0);
                this.w0.append(' ');
                this.w0.append((CharSequence) dVar.f3703a);
                this.w0.append('\n');
            }
            b(this.w0);
            if (this.v0 > this.t0 || V()) {
                this.A0.submit(this.B0);
            }
            return;
        }
        throw new IllegalStateException();
    }

    @TargetApi(26)
    private static void a(Writer writer) throws IOException {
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
}
