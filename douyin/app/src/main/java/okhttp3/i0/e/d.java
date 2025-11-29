package okhttp3.i0.e;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okio.o;
import okio.w;
import okio.x;

/* compiled from: DiskLruCache.java */
/* loaded from: classes2.dex */
public final class d implements Closeable, Flushable {
    static final String I0 = "journal";
    static final String J0 = "journal.tmp";
    static final String K0 = "journal.bkp";
    static final String L0 = "libcore.io.DiskLruCache";
    static final String M0 = "1";
    static final long N0 = -1;
    static final Pattern O0 = Pattern.compile("[a-z0-9_-]{1,120}");
    private static final String P0 = "CLEAN";
    private static final String Q0 = "DIRTY";
    private static final String R0 = "REMOVE";
    private static final String S0 = "READ";
    static final /* synthetic */ boolean T0 = false;
    boolean A0;
    boolean B0;
    boolean C0;
    boolean D0;
    boolean E0;
    private final Executor G0;
    final okhttp3.i0.i.a o0;
    final File p0;
    private final File q0;
    private final File r0;
    private final File s0;
    private final int t0;
    private long u0;
    final int v0;
    okio.d x0;
    int z0;
    private long w0 = 0;
    final LinkedHashMap<String, e> y0 = new LinkedHashMap<>(0, 0.75f, true);
    private long F0 = 0;
    private final Runnable H0 = new a();

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (d.this) {
                if (!(!d.this.B0) && !d.this.C0) {
                    try {
                        d.this.Z();
                    } catch (IOException unused) {
                        d.this.D0 = true;
                    }
                    try {
                        if (d.this.V()) {
                            d.this.W();
                            d.this.z0 = 0;
                        }
                    } catch (IOException unused2) {
                        d.this.E0 = true;
                        d.this.x0 = o.a(o.a());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes2.dex */
    public class b extends okhttp3.i0.e.e {
        static final /* synthetic */ boolean r0 = false;

        b(w wVar) {
            super(wVar);
        }

        @Override // okhttp3.i0.e.e
        protected void a(IOException iOException) {
            d.this.A0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes2.dex */
    public class c implements Iterator<f> {
        final Iterator<e> o0;
        f p0;
        f q0;

        c() {
            this.o0 = new ArrayList(d.this.y0.values()).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.p0 != null) {
                return true;
            }
            synchronized (d.this) {
                if (d.this.C0) {
                    return false;
                }
                while (this.o0.hasNext()) {
                    f a2 = this.o0.next().a();
                    if (a2 != null) {
                        this.p0 = a2;
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            f fVar = this.q0;
            if (fVar != null) {
                try {
                    d.this.g(fVar.o0);
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.q0 = null;
                    throw th;
                }
                this.q0 = null;
                return;
            }
            throw new IllegalStateException("remove() before next()");
        }

        @Override // java.util.Iterator
        public f next() {
            if (hasNext()) {
                this.q0 = this.p0;
                this.p0 = null;
                return this.q0;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes2.dex */
    public final class f implements Closeable {
        private final String o0;
        private final long p0;
        private final x[] q0;
        private final long[] r0;

        f(String str, long j, x[] xVarArr, long[] jArr) {
            this.o0 = str;
            this.p0 = j;
            this.q0 = xVarArr;
            this.r0 = jArr;
        }

        @Nullable
        public C0388d Q() throws IOException {
            return d.this.a(this.o0, this.p0);
        }

        public String R() {
            return this.o0;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (x xVar : this.q0) {
                okhttp3.i0.c.a(xVar);
            }
        }

        public long h(int i) {
            return this.r0[i];
        }

        public x i(int i) {
            return this.q0[i];
        }
    }

    d(okhttp3.i0.i.a aVar, File file, int i, int i2, long j, Executor executor) {
        this.o0 = aVar;
        this.p0 = file;
        this.t0 = i;
        this.q0 = new File(file, I0);
        this.r0 = new File(file, J0);
        this.s0 = new File(file, K0);
        this.v0 = i2;
        this.u0 = j;
        this.G0 = executor;
    }

    public static d a(okhttp3.i0.i.a aVar, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            return new d(aVar, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), okhttp3.i0.c.a("OkHttp DiskLruCache", true)));
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    private synchronized void a0() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private okio.d b0() throws FileNotFoundException {
        return o.a(new b(this.o0.f(this.q0)));
    }

    private void c0() throws IOException {
        this.o0.e(this.r0);
        Iterator<e> it = this.y0.values().iterator();
        while (it.hasNext()) {
            e next = it.next();
            int i = 0;
            if (next.f == null) {
                while (i < this.v0) {
                    this.w0 += next.f10364b[i];
                    i++;
                }
            } else {
                next.f = null;
                while (i < this.v0) {
                    this.o0.e(next.f10365c[i]);
                    this.o0.e(next.f10366d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    private void d0() throws IOException {
        okio.e a2 = o.a(this.o0.a(this.q0));
        try {
            String m = a2.m();
            String m2 = a2.m();
            String m3 = a2.m();
            String m4 = a2.m();
            String m5 = a2.m();
            if (!L0.equals(m) || !"1".equals(m2) || !Integer.toString(this.t0).equals(m3) || !Integer.toString(this.v0).equals(m4) || !"".equals(m5)) {
                throw new IOException("unexpected journal header: [" + m + ", " + m2 + ", " + m4 + ", " + m5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    h(a2.m());
                    i++;
                } catch (EOFException unused) {
                    this.z0 = i - this.y0.size();
                    if (!a2.h()) {
                        W();
                    } else {
                        this.x0 = b0();
                    }
                    okhttp3.i0.c.a(a2);
                    return;
                }
            }
        } catch (Throwable th) {
            okhttp3.i0.c.a(a2);
            throw th;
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
                if (indexOf == 6 && str.startsWith(R0)) {
                    this.y0.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            e eVar = this.y0.get(str2);
            if (eVar == null) {
                eVar = new e(str2);
                this.y0.put(str2, eVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(P0)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                eVar.e = true;
                eVar.f = null;
                eVar.a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(Q0)) {
                eVar.f = new C0388d(eVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(S0)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    private void i(String str) {
        if (!O0.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    public void Q() throws IOException {
        close();
        this.o0.c(this.p0);
    }

    public synchronized void R() throws IOException {
        U();
        for (e eVar : (e[]) this.y0.values().toArray(new e[this.y0.size()])) {
            a(eVar);
        }
        this.D0 = false;
    }

    public File S() {
        return this.p0;
    }

    public synchronized long T() {
        return this.u0;
    }

    public synchronized void U() throws IOException {
        if (!this.B0) {
            if (this.o0.d(this.s0)) {
                if (this.o0.d(this.q0)) {
                    this.o0.e(this.s0);
                } else {
                    this.o0.a(this.s0, this.q0);
                }
            }
            if (this.o0.d(this.q0)) {
                try {
                    d0();
                    c0();
                    this.B0 = true;
                    return;
                } catch (IOException e2) {
                    okhttp3.i0.j.f d2 = okhttp3.i0.j.f.d();
                    d2.a(5, "DiskLruCache " + this.p0 + " is corrupt: " + e2.getMessage() + ", removing", e2);
                    Q();
                    this.C0 = false;
                }
            }
            W();
            this.B0 = true;
        }
    }

    boolean V() {
        int i = this.z0;
        return i >= 2000 && i >= this.y0.size();
    }

    synchronized void W() throws IOException {
        if (this.x0 != null) {
            this.x0.close();
        }
        okio.d a2 = o.a(this.o0.b(this.r0));
        a2.a(L0).writeByte(10);
        a2.a("1").writeByte(10);
        a2.c(this.t0).writeByte(10);
        a2.c(this.v0).writeByte(10);
        a2.writeByte(10);
        for (e eVar : this.y0.values()) {
            if (eVar.f != null) {
                a2.a(Q0).writeByte(32);
                a2.a(eVar.f10363a);
                a2.writeByte(10);
            } else {
                a2.a(P0).writeByte(32);
                a2.a(eVar.f10363a);
                eVar.a(a2);
                a2.writeByte(10);
            }
        }
        a2.close();
        if (this.o0.d(this.q0)) {
            this.o0.a(this.q0, this.s0);
        }
        this.o0.a(this.r0, this.q0);
        this.o0.e(this.s0);
        this.x0 = b0();
        this.A0 = false;
        this.E0 = false;
    }

    public synchronized long X() throws IOException {
        U();
        return this.w0;
    }

    public synchronized Iterator<f> Y() throws IOException {
        U();
        return new c();
    }

    void Z() throws IOException {
        while (this.w0 > this.u0) {
            a(this.y0.values().iterator().next());
        }
        this.D0 = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        e[] eVarArr;
        if (this.B0 && !this.C0) {
            for (e eVar : (e[]) this.y0.values().toArray(new e[this.y0.size()])) {
                if (eVar.f != null) {
                    eVar.f.a();
                }
            }
            Z();
            this.x0.close();
            this.x0 = null;
            this.C0 = true;
            return;
        }
        this.C0 = true;
    }

    @Nullable
    public C0388d e(String str) throws IOException {
        return a(str, -1L);
    }

    public synchronized f f(String str) throws IOException {
        U();
        a0();
        i(str);
        e eVar = this.y0.get(str);
        if (eVar != null && eVar.e) {
            f a2 = eVar.a();
            if (a2 == null) {
                return null;
            }
            this.z0++;
            this.x0.a(S0).writeByte(32).a(str).writeByte(10);
            if (V()) {
                this.G0.execute(this.H0);
            }
            return a2;
        }
        return null;
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.B0) {
            a0();
            Z();
            this.x0.flush();
        }
    }

    public synchronized boolean g(String str) throws IOException {
        U();
        a0();
        i(str);
        e eVar = this.y0.get(str);
        if (eVar == null) {
            return false;
        }
        boolean a2 = a(eVar);
        if (a2 && this.w0 <= this.u0) {
            this.D0 = false;
        }
        return a2;
    }

    public synchronized boolean isClosed() {
        return this.C0;
    }

    public synchronized void m(long j) {
        this.u0 = j;
        if (this.B0) {
            this.G0.execute(this.H0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes2.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        final String f10363a;

        /* renamed from: b  reason: collision with root package name */
        final long[] f10364b;

        /* renamed from: c  reason: collision with root package name */
        final File[] f10365c;

        /* renamed from: d  reason: collision with root package name */
        final File[] f10366d;
        boolean e;
        C0388d f;
        long g;

        e(String str) {
            this.f10363a = str;
            int i = d.this.v0;
            this.f10364b = new long[i];
            this.f10365c = new File[i];
            this.f10366d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < d.this.v0; i2++) {
                sb.append(i2);
                this.f10365c[i2] = new File(d.this.p0, sb.toString());
                sb.append(".tmp");
                this.f10366d[i2] = new File(d.this.p0, sb.toString());
                sb.setLength(length);
            }
        }

        private IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        void a(String[] strArr) throws IOException {
            if (strArr.length == d.this.v0) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f10364b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw b(strArr);
                    }
                }
                return;
            }
            throw b(strArr);
        }

        void a(okio.d dVar) throws IOException {
            for (long j : this.f10364b) {
                dVar.writeByte(32).c(j);
            }
        }

        f a() {
            if (Thread.holdsLock(d.this)) {
                x[] xVarArr = new x[d.this.v0];
                long[] jArr = (long[]) this.f10364b.clone();
                for (int i = 0; i < d.this.v0; i++) {
                    try {
                        xVarArr[i] = d.this.o0.a(this.f10365c[i]);
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < d.this.v0 && xVarArr[i2] != null; i2++) {
                            okhttp3.i0.c.a(xVarArr[i2]);
                        }
                        try {
                            d.this.a(this);
                            return null;
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                }
                return new f(this.f10363a, this.g, xVarArr, jArr);
            }
            throw new AssertionError();
        }
    }

    synchronized C0388d a(String str, long j) throws IOException {
        U();
        a0();
        i(str);
        e eVar = this.y0.get(str);
        if (j != -1 && (eVar == null || eVar.g != j)) {
            return null;
        }
        if (eVar != null && eVar.f != null) {
            return null;
        }
        if (!this.D0 && !this.E0) {
            this.x0.a(Q0).writeByte(32).a(str).writeByte(10);
            this.x0.flush();
            if (this.A0) {
                return null;
            }
            if (eVar == null) {
                eVar = new e(str);
                this.y0.put(str, eVar);
            }
            C0388d dVar = new C0388d(eVar);
            eVar.f = dVar;
            return dVar;
        }
        this.G0.execute(this.H0);
        return null;
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: okhttp3.i0.e.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class C0388d {

        /* renamed from: a  reason: collision with root package name */
        final e f10359a;

        /* renamed from: b  reason: collision with root package name */
        final boolean[] f10360b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f10361c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DiskLruCache.java */
        /* renamed from: okhttp3.i0.e.d$d$a */
        /* loaded from: classes2.dex */
        public class a extends okhttp3.i0.e.e {
            a(w wVar) {
                super(wVar);
            }

            @Override // okhttp3.i0.e.e
            protected void a(IOException iOException) {
                synchronized (d.this) {
                    C0388d.this.d();
                }
            }
        }

        C0388d(e eVar) {
            this.f10359a = eVar;
            this.f10360b = eVar.e ? null : new boolean[d.this.v0];
        }

        public w a(int i) {
            synchronized (d.this) {
                if (this.f10361c) {
                    throw new IllegalStateException();
                } else if (this.f10359a.f != this) {
                    return o.a();
                } else {
                    if (!this.f10359a.e) {
                        this.f10360b[i] = true;
                    }
                    try {
                        return new a(d.this.o0.b(this.f10359a.f10366d[i]));
                    } catch (FileNotFoundException unused) {
                        return o.a();
                    }
                }
            }
        }

        public x b(int i) {
            synchronized (d.this) {
                if (this.f10361c) {
                    throw new IllegalStateException();
                } else if (!this.f10359a.e || this.f10359a.f != this) {
                    return null;
                } else {
                    try {
                        return d.this.o0.a(this.f10359a.f10365c[i]);
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        public void c() throws IOException {
            synchronized (d.this) {
                if (!this.f10361c) {
                    if (this.f10359a.f == this) {
                        d.this.a(this, true);
                    }
                    this.f10361c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        void d() {
            if (this.f10359a.f == this) {
                int i = 0;
                while (true) {
                    d dVar = d.this;
                    if (i < dVar.v0) {
                        try {
                            dVar.o0.e(this.f10359a.f10366d[i]);
                        } catch (IOException unused) {
                        }
                        i++;
                    } else {
                        this.f10359a.f = null;
                        return;
                    }
                }
            }
        }

        public void b() {
            synchronized (d.this) {
                if (!this.f10361c && this.f10359a.f == this) {
                    try {
                        d.this.a(this, false);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        public void a() throws IOException {
            synchronized (d.this) {
                if (!this.f10361c) {
                    if (this.f10359a.f == this) {
                        d.this.a(this, false);
                    }
                    this.f10361c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }
    }

    synchronized void a(C0388d dVar, boolean z) throws IOException {
        e eVar = dVar.f10359a;
        if (eVar.f == dVar) {
            if (z && !eVar.e) {
                for (int i = 0; i < this.v0; i++) {
                    if (!dVar.f10360b[i]) {
                        dVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!this.o0.d(eVar.f10366d[i])) {
                        dVar.a();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.v0; i2++) {
                File file = eVar.f10366d[i2];
                if (!z) {
                    this.o0.e(file);
                } else if (this.o0.d(file)) {
                    File file2 = eVar.f10365c[i2];
                    this.o0.a(file, file2);
                    long j = eVar.f10364b[i2];
                    long g = this.o0.g(file2);
                    eVar.f10364b[i2] = g;
                    this.w0 = (this.w0 - j) + g;
                }
            }
            this.z0++;
            eVar.f = null;
            if (eVar.e || z) {
                eVar.e = true;
                this.x0.a(P0).writeByte(32);
                this.x0.a(eVar.f10363a);
                eVar.a(this.x0);
                this.x0.writeByte(10);
                if (z) {
                    long j2 = this.F0;
                    this.F0 = 1 + j2;
                    eVar.g = j2;
                }
            } else {
                this.y0.remove(eVar.f10363a);
                this.x0.a(R0).writeByte(32);
                this.x0.a(eVar.f10363a);
                this.x0.writeByte(10);
            }
            this.x0.flush();
            if (this.w0 > this.u0 || V()) {
                this.G0.execute(this.H0);
            }
            return;
        }
        throw new IllegalStateException();
    }

    boolean a(e eVar) throws IOException {
        C0388d dVar = eVar.f;
        if (dVar != null) {
            dVar.d();
        }
        for (int i = 0; i < this.v0; i++) {
            this.o0.e(eVar.f10365c[i]);
            long j = this.w0;
            long[] jArr = eVar.f10364b;
            this.w0 = j - jArr[i];
            jArr[i] = 0;
        }
        this.z0++;
        this.x0.a(R0).writeByte(32).a(eVar.f10363a).writeByte(10);
        this.y0.remove(eVar.f10363a);
        if (V()) {
            this.G0.execute(this.H0);
        }
        return true;
    }
}
