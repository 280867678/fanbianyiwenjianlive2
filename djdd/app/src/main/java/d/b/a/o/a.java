package d.b.a.o;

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
    static final String o = "journal";
    static final String p = "journal.tmp";
    static final String q = "journal.bkp";
    static final String r = "libcore.io.DiskLruCache";
    static final String s = "1";
    static final long t = -1;
    private static final String u = "CLEAN";
    private static final String v = "DIRTY";
    private static final String w = "REMOVE";
    private static final String x = "READ";

    /* renamed from: a  reason: collision with root package name */
    private final File f6321a;

    /* renamed from: b  reason: collision with root package name */
    private final File f6322b;

    /* renamed from: c  reason: collision with root package name */
    private final File f6323c;

    /* renamed from: d  reason: collision with root package name */
    private final File f6324d;

    /* renamed from: e  reason: collision with root package name */
    private final int f6325e;

    /* renamed from: f  reason: collision with root package name */
    private long f6326f;

    /* renamed from: g  reason: collision with root package name */
    private final int f6327g;

    /* renamed from: i  reason: collision with root package name */
    private Writer f6329i;

    /* renamed from: k  reason: collision with root package name */
    private int f6331k;

    /* renamed from: h  reason: collision with root package name */
    private long f6328h = 0;

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashMap<String, d> f6330j = new LinkedHashMap<>(0, 0.75f, true);
    private long l = 0;
    final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    private final Callable<Void> n = new CallableC0163a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: d.b.a.o.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class CallableC0163a implements Callable<Void> {
        CallableC0163a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (a.this) {
                if (a.this.f6329i == null) {
                    return null;
                }
                a.this.H();
                if (a.this.D()) {
                    a.this.G();
                    a.this.f6331k = 0;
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

        /* synthetic */ b(CallableC0163a aVar) {
            this();
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        private final d f6333a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean[] f6334b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f6335c;

        /* synthetic */ c(a aVar, d dVar, CallableC0163a aVar2) {
            this(dVar);
        }

        private InputStream c(int i2) throws IOException {
            synchronized (a.this) {
                if (this.f6333a.f6342f != this) {
                    throw new IllegalStateException();
                } else if (!this.f6333a.f6341e) {
                    return null;
                } else {
                    try {
                        return new FileInputStream(this.f6333a.a(i2));
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        private c(d dVar) {
            this.f6333a = dVar;
            this.f6334b = dVar.f6341e ? null : new boolean[a.this.f6327g];
        }

        public File a(int i2) throws IOException {
            File b2;
            synchronized (a.this) {
                if (this.f6333a.f6342f == this) {
                    if (!this.f6333a.f6341e) {
                        this.f6334b[i2] = true;
                    }
                    b2 = this.f6333a.b(i2);
                    if (!a.this.f6321a.exists()) {
                        a.this.f6321a.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return b2;
        }

        public String b(int i2) throws IOException {
            InputStream c2 = c(i2);
            if (c2 != null) {
                return a.b(c2);
            }
            return null;
        }

        public void b() {
            if (!this.f6335c) {
                try {
                    a();
                } catch (IOException unused) {
                }
            }
        }

        public void c() throws IOException {
            a.this.a(this, true);
            this.f6335c = true;
        }

        public void a(int i2, String str) throws IOException {
            Throwable th;
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(a(i2)), d.b.a.o.c.f6359b);
                try {
                    outputStreamWriter2.write(str);
                    d.b.a.o.c.a(outputStreamWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    d.b.a.o.c.a(outputStreamWriter);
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
        private final String f6337a;

        /* renamed from: b  reason: collision with root package name */
        private final long[] f6338b;

        /* renamed from: c  reason: collision with root package name */
        File[] f6339c;

        /* renamed from: d  reason: collision with root package name */
        File[] f6340d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f6341e;

        /* renamed from: f  reason: collision with root package name */
        private c f6342f;

        /* renamed from: g  reason: collision with root package name */
        private long f6343g;

        /* synthetic */ d(a aVar, String str, CallableC0163a aVar2) {
            this(str);
        }

        private d(String str) {
            this.f6337a = str;
            this.f6338b = new long[a.this.f6327g];
            this.f6339c = new File[a.this.f6327g];
            this.f6340d = new File[a.this.f6327g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < a.this.f6327g; i2++) {
                sb.append(i2);
                this.f6339c[i2] = new File(a.this.f6321a, sb.toString());
                sb.append(".tmp");
                this.f6340d[i2] = new File(a.this.f6321a, sb.toString());
                sb.setLength(length);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String[] strArr) throws IOException {
            if (strArr.length == a.this.f6327g) {
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    try {
                        this.f6338b[i2] = Long.parseLong(strArr[i2]);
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
            for (long j2 : this.f6338b) {
                sb.append(' ');
                sb.append(j2);
            }
            return sb.toString();
        }

        public File b(int i2) {
            return this.f6340d[i2];
        }

        private IOException a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File a(int i2) {
            return this.f6339c[i2];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        private final String f6345a;

        /* renamed from: b  reason: collision with root package name */
        private final long f6346b;

        /* renamed from: c  reason: collision with root package name */
        private final long[] f6347c;

        /* renamed from: d  reason: collision with root package name */
        private final File[] f6348d;

        /* synthetic */ e(a aVar, String str, long j2, File[] fileArr, long[] jArr, CallableC0163a aVar2) {
            this(str, j2, fileArr, jArr);
        }

        public c a() throws IOException {
            return a.this.a(this.f6345a, this.f6346b);
        }

        public long b(int i2) {
            return this.f6347c[i2];
        }

        public String c(int i2) throws IOException {
            return a.b(new FileInputStream(this.f6348d[i2]));
        }

        private e(String str, long j2, File[] fileArr, long[] jArr) {
            this.f6345a = str;
            this.f6346b = j2;
            this.f6348d = fileArr;
            this.f6347c = jArr;
        }

        public File a(int i2) {
            return this.f6348d[i2];
        }
    }

    private a(File file, int i2, int i3, long j2) {
        this.f6321a = file;
        this.f6325e = i2;
        this.f6322b = new File(file, o);
        this.f6323c = new File(file, p);
        this.f6324d = new File(file, q);
        this.f6327g = i3;
        this.f6326f = j2;
    }

    private void C() {
        if (this.f6329i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean D() {
        int i2 = this.f6331k;
        return i2 >= 2000 && i2 >= this.f6330j.size();
    }

    private void E() throws IOException {
        a(this.f6323c);
        Iterator<d> it = this.f6330j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i2 = 0;
            if (next.f6342f == null) {
                while (i2 < this.f6327g) {
                    this.f6328h += next.f6338b[i2];
                    i2++;
                }
            } else {
                next.f6342f = null;
                while (i2 < this.f6327g) {
                    a(next.a(i2));
                    a(next.b(i2));
                    i2++;
                }
                it.remove();
            }
        }
    }

    private void F() throws IOException {
        d.b.a.o.b bVar = new d.b.a.o.b(new FileInputStream(this.f6322b), d.b.a.o.c.f6358a);
        try {
            String A = bVar.A();
            String A2 = bVar.A();
            String A3 = bVar.A();
            String A4 = bVar.A();
            String A5 = bVar.A();
            if (!r.equals(A) || !"1".equals(A2) || !Integer.toString(this.f6325e).equals(A3) || !Integer.toString(this.f6327g).equals(A4) || !"".equals(A5)) {
                throw new IOException("unexpected journal header: [" + A + ", " + A2 + ", " + A4 + ", " + A5 + "]");
            }
            int i2 = 0;
            while (true) {
                try {
                    h(bVar.A());
                    i2++;
                } catch (EOFException unused) {
                    this.f6331k = i2 - this.f6330j.size();
                    if (bVar.z()) {
                        G();
                    } else {
                        this.f6329i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f6322b, true), d.b.a.o.c.f6358a));
                    }
                    d.b.a.o.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            d.b.a.o.c.a(bVar);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void G() throws IOException {
        if (this.f6329i != null) {
            this.f6329i.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f6323c), d.b.a.o.c.f6358a));
        bufferedWriter.write(r);
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f6325e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f6327g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (d dVar : this.f6330j.values()) {
            if (dVar.f6342f != null) {
                bufferedWriter.write("DIRTY " + dVar.f6337a + '\n');
            } else {
                bufferedWriter.write("CLEAN " + dVar.f6337a + dVar.a() + '\n');
            }
        }
        bufferedWriter.close();
        if (this.f6322b.exists()) {
            a(this.f6322b, this.f6324d, true);
        }
        a(this.f6323c, this.f6322b, false);
        this.f6324d.delete();
        this.f6329i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f6322b, true), d.b.a.o.c.f6358a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() throws IOException {
        while (this.f6328h > this.f6326f) {
            g(this.f6330j.entrySet().iterator().next().getKey());
        }
    }

    private void h(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i2 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i2);
            if (indexOf2 == -1) {
                str2 = str.substring(i2);
                if (indexOf == 6 && str.startsWith(w)) {
                    this.f6330j.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i2, indexOf2);
            }
            d dVar = this.f6330j.get(str2);
            if (dVar == null) {
                dVar = new d(this, str2, null);
                this.f6330j.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(u)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.f6341e = true;
                dVar.f6342f = null;
                dVar.b(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(v)) {
                dVar.f6342f = new c(this, dVar, null);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(x)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    public synchronized long A() {
        return this.f6326f;
    }

    public synchronized long B() {
        return this.f6328h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f6329i != null) {
            Iterator it = new ArrayList(this.f6330j.values()).iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar.f6342f != null) {
                    dVar.f6342f.a();
                }
            }
            H();
            this.f6329i.close();
            this.f6329i = null;
        }
    }

    public void delete() throws IOException {
        close();
        d.b.a.o.c.a(this.f6321a);
    }

    public synchronized void flush() throws IOException {
        C();
        H();
        this.f6329i.flush();
    }

    public synchronized boolean g(String str) throws IOException {
        C();
        d dVar = this.f6330j.get(str);
        if (dVar != null && dVar.f6342f == null) {
            for (int i2 = 0; i2 < this.f6327g; i2++) {
                File a2 = dVar.a(i2);
                if (a2.exists() && !a2.delete()) {
                    throw new IOException("failed to delete " + a2);
                }
                this.f6328h -= dVar.f6338b[i2];
                dVar.f6338b[i2] = 0;
            }
            this.f6331k++;
            this.f6329i.append((CharSequence) w);
            this.f6329i.append(' ');
            this.f6329i.append((CharSequence) str);
            this.f6329i.append('\n');
            this.f6330j.remove(str);
            if (D()) {
                this.m.submit(this.n);
            }
            return true;
        }
        return false;
    }

    public synchronized boolean isClosed() {
        return this.f6329i == null;
    }

    public synchronized void j(long j2) {
        this.f6326f = j2;
        this.m.submit(this.n);
    }

    public File z() {
        return this.f6321a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(InputStream inputStream) throws IOException {
        return d.b.a.o.c.a((Reader) new InputStreamReader(inputStream, d.b.a.o.c.f6359b));
    }

    public c e(String str) throws IOException {
        return a(str, -1L);
    }

    public synchronized e f(String str) throws IOException {
        C();
        d dVar = this.f6330j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f6341e) {
            return null;
        }
        for (File file : dVar.f6339c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f6331k++;
        this.f6329i.append((CharSequence) x);
        this.f6329i.append(' ');
        this.f6329i.append((CharSequence) str);
        this.f6329i.append('\n');
        if (D()) {
            this.m.submit(this.n);
        }
        return new e(this, str, dVar.f6343g, dVar.f6339c, dVar.f6338b, null);
    }

    public static a a(File file, int i2, int i3, long j2) throws IOException {
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i3 > 0) {
            File file2 = new File(file, q);
            if (file2.exists()) {
                File file3 = new File(file, o);
                if (file3.exists()) {
                    file2.delete();
                } else {
                    a(file2, file3, false);
                }
            }
            a aVar = new a(file, i2, i3, j2);
            if (aVar.f6322b.exists()) {
                try {
                    aVar.F();
                    aVar.E();
                    return aVar;
                } catch (IOException e2) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                    aVar.delete();
                }
            }
            file.mkdirs();
            a aVar2 = new a(file, i2, i3, j2);
            aVar2.G();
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
    public synchronized c a(String str, long j2) throws IOException {
        C();
        d dVar = this.f6330j.get(str);
        if (j2 != -1 && (dVar == null || dVar.f6343g != j2)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, null);
            this.f6330j.put(str, dVar);
        } else if (dVar.f6342f != null) {
            return null;
        }
        c cVar = new c(this, dVar, null);
        dVar.f6342f = cVar;
        this.f6329i.append((CharSequence) v);
        this.f6329i.append(' ');
        this.f6329i.append((CharSequence) str);
        this.f6329i.append('\n');
        this.f6329i.flush();
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(c cVar, boolean z) throws IOException {
        d dVar = cVar.f6333a;
        if (dVar.f6342f == cVar) {
            if (z && !dVar.f6341e) {
                for (int i2 = 0; i2 < this.f6327g; i2++) {
                    if (!cVar.f6334b[i2]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    } else if (!dVar.b(i2).exists()) {
                        cVar.a();
                        return;
                    }
                }
            }
            for (int i3 = 0; i3 < this.f6327g; i3++) {
                File b2 = dVar.b(i3);
                if (!z) {
                    a(b2);
                } else if (b2.exists()) {
                    File a2 = dVar.a(i3);
                    b2.renameTo(a2);
                    long j2 = dVar.f6338b[i3];
                    long length = a2.length();
                    dVar.f6338b[i3] = length;
                    this.f6328h = (this.f6328h - j2) + length;
                }
            }
            this.f6331k++;
            dVar.f6342f = null;
            if (dVar.f6341e || z) {
                dVar.f6341e = true;
                this.f6329i.append((CharSequence) u);
                this.f6329i.append(' ');
                this.f6329i.append((CharSequence) dVar.f6337a);
                this.f6329i.append((CharSequence) dVar.a());
                this.f6329i.append('\n');
                if (z) {
                    long j3 = this.l;
                    this.l = 1 + j3;
                    dVar.f6343g = j3;
                }
            } else {
                this.f6330j.remove(dVar.f6337a);
                this.f6329i.append((CharSequence) w);
                this.f6329i.append(' ');
                this.f6329i.append((CharSequence) dVar.f6337a);
                this.f6329i.append('\n');
            }
            this.f6329i.flush();
            if (this.f6328h > this.f6326f || D()) {
                this.m.submit(this.n);
            }
            return;
        }
        throw new IllegalStateException();
    }
}
