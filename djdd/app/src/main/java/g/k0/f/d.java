package g.k0.f;

import h.p;
import h.x;
import h.y;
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

/* compiled from: DiskLruCache.java */
/* loaded from: classes.dex */
public final class d implements Closeable, Flushable {
    static final Pattern A = Pattern.compile("[a-z0-9_-]{1,120}");
    private static final String B = "CLEAN";
    private static final String C = "DIRTY";
    private static final String D = "REMOVE";
    private static final String E = "READ";
    static final /* synthetic */ boolean F = false;
    static final String u = "journal";
    static final String v = "journal.tmp";
    static final String w = "journal.bkp";
    static final String x = "libcore.io.DiskLruCache";
    static final String y = "1";
    static final long z = -1;

    /* renamed from: a  reason: collision with root package name */
    final g.k0.l.a f11910a;

    /* renamed from: b  reason: collision with root package name */
    final File f11911b;

    /* renamed from: c  reason: collision with root package name */
    private final File f11912c;

    /* renamed from: d  reason: collision with root package name */
    private final File f11913d;

    /* renamed from: e  reason: collision with root package name */
    private final File f11914e;

    /* renamed from: f  reason: collision with root package name */
    private final int f11915f;

    /* renamed from: g  reason: collision with root package name */
    private long f11916g;

    /* renamed from: h  reason: collision with root package name */
    final int f11917h;

    /* renamed from: j  reason: collision with root package name */
    h.d f11919j;
    int l;
    boolean m;
    boolean n;
    boolean o;
    boolean p;
    boolean q;
    private final Executor s;

    /* renamed from: i  reason: collision with root package name */
    private long f11918i = 0;

    /* renamed from: k  reason: collision with root package name */
    final LinkedHashMap<String, e> f11920k = new LinkedHashMap<>(0, 0.75f, true);
    private long r = 0;
    private final Runnable t = new a();

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (d.this) {
                if (!(!d.this.n) && !d.this.o) {
                    try {
                        d.this.H();
                    } catch (IOException unused) {
                        d.this.p = true;
                    }
                    try {
                        if (d.this.D()) {
                            d.this.E();
                            d.this.l = 0;
                        }
                    } catch (IOException unused2) {
                        d.this.q = true;
                        d.this.f11919j = p.a(p.a());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public class b extends g.k0.f.e {

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ boolean f11922d = false;

        b(x xVar) {
            super(xVar);
        }

        @Override // g.k0.f.e
        protected void a(IOException iOException) {
            d.this.m = true;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    class c implements Iterator<f> {

        /* renamed from: a  reason: collision with root package name */
        final Iterator<e> f11924a;

        /* renamed from: b  reason: collision with root package name */
        f f11925b;

        /* renamed from: c  reason: collision with root package name */
        f f11926c;

        c() {
            this.f11924a = new ArrayList(d.this.f11920k.values()).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            f a2;
            if (this.f11925b != null) {
                return true;
            }
            synchronized (d.this) {
                if (d.this.o) {
                    return false;
                }
                while (this.f11924a.hasNext()) {
                    e next = this.f11924a.next();
                    if (next.f11937e && (a2 = next.a()) != null) {
                        this.f11925b = a2;
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            f fVar = this.f11926c;
            if (fVar != null) {
                try {
                    d.this.g(fVar.f11941a);
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.f11926c = null;
                    throw th;
                }
                this.f11926c = null;
                return;
            }
            throw new IllegalStateException("remove() before next()");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public f next() {
            if (hasNext()) {
                this.f11926c = this.f11925b;
                this.f11925b = null;
                return this.f11926c;
            }
            throw new NoSuchElementException();
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class f implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        private final String f11941a;

        /* renamed from: b  reason: collision with root package name */
        private final long f11942b;

        /* renamed from: c  reason: collision with root package name */
        private final y[] f11943c;

        /* renamed from: d  reason: collision with root package name */
        private final long[] f11944d;

        f(String str, long j2, y[] yVarArr, long[] jArr) {
            this.f11941a = str;
            this.f11942b = j2;
            this.f11943c = yVarArr;
            this.f11944d = jArr;
        }

        public String A() {
            return this.f11941a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (y yVar : this.f11943c) {
                g.k0.c.a(yVar);
            }
        }

        public long d(int i2) {
            return this.f11944d[i2];
        }

        public y e(int i2) {
            return this.f11943c[i2];
        }

        @Nullable
        public C0333d z() throws IOException {
            return d.this.a(this.f11941a, this.f11942b);
        }
    }

    d(g.k0.l.a aVar, File file, int i2, int i3, long j2, Executor executor) {
        this.f11910a = aVar;
        this.f11911b = file;
        this.f11915f = i2;
        this.f11912c = new File(file, u);
        this.f11913d = new File(file, v);
        this.f11914e = new File(file, w);
        this.f11917h = i3;
        this.f11916g = j2;
        this.s = executor;
    }

    private synchronized void I() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private h.d J() throws FileNotFoundException {
        return p.a(new b(this.f11910a.f(this.f11912c)));
    }

    private void K() throws IOException {
        this.f11910a.e(this.f11913d);
        Iterator<e> it = this.f11920k.values().iterator();
        while (it.hasNext()) {
            e next = it.next();
            int i2 = 0;
            if (next.f11938f == null) {
                while (i2 < this.f11917h) {
                    this.f11918i += next.f11934b[i2];
                    i2++;
                }
            } else {
                next.f11938f = null;
                while (i2 < this.f11917h) {
                    this.f11910a.e(next.f11935c[i2]);
                    this.f11910a.e(next.f11936d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    private void L() throws IOException {
        h.e a2 = p.a(this.f11910a.a(this.f11912c));
        try {
            String k2 = a2.k();
            String k3 = a2.k();
            String k4 = a2.k();
            String k5 = a2.k();
            String k6 = a2.k();
            if (!x.equals(k2) || !"1".equals(k3) || !Integer.toString(this.f11915f).equals(k4) || !Integer.toString(this.f11917h).equals(k5) || !"".equals(k6)) {
                throw new IOException("unexpected journal header: [" + k2 + ", " + k3 + ", " + k5 + ", " + k6 + "]");
            }
            int i2 = 0;
            while (true) {
                try {
                    h(a2.k());
                    i2++;
                } catch (EOFException unused) {
                    this.l = i2 - this.f11920k.size();
                    if (!a2.f()) {
                        E();
                    } else {
                        this.f11919j = J();
                    }
                    g.k0.c.a(a2);
                    return;
                }
            }
        } catch (Throwable th) {
            g.k0.c.a(a2);
            throw th;
        }
    }

    public static d a(g.k0.l.a aVar, File file, int i2, int i3, long j2) {
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i3 > 0) {
            return new d(aVar, file, i2, i3, j2, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), g.k0.c.a("OkHttp DiskLruCache", true)));
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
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
                if (indexOf == 6 && str.startsWith(D)) {
                    this.f11920k.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i2, indexOf2);
            }
            e eVar = this.f11920k.get(str2);
            if (eVar == null) {
                eVar = new e(str2);
                this.f11920k.put(str2, eVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(B)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                eVar.f11937e = true;
                eVar.f11938f = null;
                eVar.a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(C)) {
                eVar.f11938f = new C0333d(eVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(E)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    private void i(String str) {
        if (!A.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    public File A() {
        return this.f11911b;
    }

    public synchronized long B() {
        return this.f11916g;
    }

    public synchronized void C() throws IOException {
        if (!this.n) {
            if (this.f11910a.d(this.f11914e)) {
                if (this.f11910a.d(this.f11912c)) {
                    this.f11910a.e(this.f11914e);
                } else {
                    this.f11910a.a(this.f11914e, this.f11912c);
                }
            }
            if (this.f11910a.d(this.f11912c)) {
                try {
                    L();
                    K();
                    this.n = true;
                    return;
                } catch (IOException e2) {
                    g.k0.m.f d2 = g.k0.m.f.d();
                    d2.a(5, "DiskLruCache " + this.f11911b + " is corrupt: " + e2.getMessage() + ", removing", e2);
                    delete();
                    this.o = false;
                }
            }
            E();
            this.n = true;
        }
    }

    boolean D() {
        int i2 = this.l;
        return i2 >= 2000 && i2 >= this.f11920k.size();
    }

    synchronized void E() throws IOException {
        if (this.f11919j != null) {
            this.f11919j.close();
        }
        h.d a2 = p.a(this.f11910a.b(this.f11913d));
        a2.a(x).writeByte(10);
        a2.a("1").writeByte(10);
        a2.c(this.f11915f).writeByte(10);
        a2.c(this.f11917h).writeByte(10);
        a2.writeByte(10);
        for (e eVar : this.f11920k.values()) {
            if (eVar.f11938f != null) {
                a2.a(C).writeByte(32);
                a2.a(eVar.f11933a);
                a2.writeByte(10);
            } else {
                a2.a(B).writeByte(32);
                a2.a(eVar.f11933a);
                eVar.a(a2);
                a2.writeByte(10);
            }
        }
        a2.close();
        if (this.f11910a.d(this.f11912c)) {
            this.f11910a.a(this.f11912c, this.f11914e);
        }
        this.f11910a.a(this.f11913d, this.f11912c);
        this.f11910a.e(this.f11914e);
        this.f11919j = J();
        this.m = false;
        this.q = false;
    }

    public synchronized long F() throws IOException {
        C();
        return this.f11918i;
    }

    public synchronized Iterator<f> G() throws IOException {
        C();
        return new c();
    }

    void H() throws IOException {
        while (this.f11918i > this.f11916g) {
            a(this.f11920k.values().iterator().next());
        }
        this.p = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        e[] eVarArr;
        if (this.n && !this.o) {
            for (e eVar : (e[]) this.f11920k.values().toArray(new e[this.f11920k.size()])) {
                if (eVar.f11938f != null) {
                    eVar.f11938f.a();
                }
            }
            H();
            this.f11919j.close();
            this.f11919j = null;
            this.o = true;
            return;
        }
        this.o = true;
    }

    public void delete() throws IOException {
        close();
        this.f11910a.c(this.f11911b);
    }

    @Nullable
    public C0333d e(String str) throws IOException {
        return a(str, -1L);
    }

    public synchronized f f(String str) throws IOException {
        C();
        I();
        i(str);
        e eVar = this.f11920k.get(str);
        if (eVar != null && eVar.f11937e) {
            f a2 = eVar.a();
            if (a2 == null) {
                return null;
            }
            this.l++;
            this.f11919j.a(E).writeByte(32).a(str).writeByte(10);
            if (D()) {
                this.s.execute(this.t);
            }
            return a2;
        }
        return null;
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.n) {
            I();
            H();
            this.f11919j.flush();
        }
    }

    public synchronized boolean g(String str) throws IOException {
        C();
        I();
        i(str);
        e eVar = this.f11920k.get(str);
        if (eVar == null) {
            return false;
        }
        boolean a2 = a(eVar);
        if (a2 && this.f11918i <= this.f11916g) {
            this.p = false;
        }
        return a2;
    }

    public synchronized boolean isClosed() {
        return this.o;
    }

    public synchronized void j(long j2) {
        this.f11916g = j2;
        if (this.n) {
            this.s.execute(this.t);
        }
    }

    public synchronized void z() throws IOException {
        C();
        for (e eVar : (e[]) this.f11920k.values().toArray(new e[this.f11920k.size()])) {
            a(eVar);
        }
        this.p = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        final String f11933a;

        /* renamed from: b  reason: collision with root package name */
        final long[] f11934b;

        /* renamed from: c  reason: collision with root package name */
        final File[] f11935c;

        /* renamed from: d  reason: collision with root package name */
        final File[] f11936d;

        /* renamed from: e  reason: collision with root package name */
        boolean f11937e;

        /* renamed from: f  reason: collision with root package name */
        C0333d f11938f;

        /* renamed from: g  reason: collision with root package name */
        long f11939g;

        e(String str) {
            this.f11933a = str;
            int i2 = d.this.f11917h;
            this.f11934b = new long[i2];
            this.f11935c = new File[i2];
            this.f11936d = new File[i2];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i3 = 0; i3 < d.this.f11917h; i3++) {
                sb.append(i3);
                this.f11935c[i3] = new File(d.this.f11911b, sb.toString());
                sb.append(".tmp");
                this.f11936d[i3] = new File(d.this.f11911b, sb.toString());
                sb.setLength(length);
            }
        }

        private IOException b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        void a(String[] strArr) throws IOException {
            if (strArr.length == d.this.f11917h) {
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    try {
                        this.f11934b[i2] = Long.parseLong(strArr[i2]);
                    } catch (NumberFormatException unused) {
                        throw b(strArr);
                    }
                }
                return;
            }
            throw b(strArr);
        }

        void a(h.d dVar) throws IOException {
            for (long j2 : this.f11934b) {
                dVar.writeByte(32).c(j2);
            }
        }

        f a() {
            if (Thread.holdsLock(d.this)) {
                y[] yVarArr = new y[d.this.f11917h];
                long[] jArr = (long[]) this.f11934b.clone();
                for (int i2 = 0; i2 < d.this.f11917h; i2++) {
                    try {
                        yVarArr[i2] = d.this.f11910a.a(this.f11935c[i2]);
                    } catch (FileNotFoundException unused) {
                        for (int i3 = 0; i3 < d.this.f11917h && yVarArr[i3] != null; i3++) {
                            g.k0.c.a(yVarArr[i3]);
                        }
                        try {
                            d.this.a(this);
                            return null;
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                }
                return new f(this.f11933a, this.f11939g, yVarArr, jArr);
            }
            throw new AssertionError();
        }
    }

    synchronized C0333d a(String str, long j2) throws IOException {
        C();
        I();
        i(str);
        e eVar = this.f11920k.get(str);
        if (j2 != -1 && (eVar == null || eVar.f11939g != j2)) {
            return null;
        }
        if (eVar != null && eVar.f11938f != null) {
            return null;
        }
        if (!this.p && !this.q) {
            this.f11919j.a(C).writeByte(32).a(str).writeByte(10);
            this.f11919j.flush();
            if (this.m) {
                return null;
            }
            if (eVar == null) {
                eVar = new e(str);
                this.f11920k.put(str, eVar);
            }
            C0333d dVar = new C0333d(eVar);
            eVar.f11938f = dVar;
            return dVar;
        }
        this.s.execute(this.t);
        return null;
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: g.k0.f.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0333d {

        /* renamed from: a  reason: collision with root package name */
        final e f11928a;

        /* renamed from: b  reason: collision with root package name */
        final boolean[] f11929b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f11930c;

        /* compiled from: DiskLruCache.java */
        /* renamed from: g.k0.f.d$d$a */
        /* loaded from: classes.dex */
        class a extends g.k0.f.e {
            a(x xVar) {
                super(xVar);
            }

            @Override // g.k0.f.e
            protected void a(IOException iOException) {
                synchronized (d.this) {
                    C0333d.this.d();
                }
            }
        }

        C0333d(e eVar) {
            this.f11928a = eVar;
            this.f11929b = eVar.f11937e ? null : new boolean[d.this.f11917h];
        }

        public x a(int i2) {
            synchronized (d.this) {
                if (this.f11930c) {
                    throw new IllegalStateException();
                } else if (this.f11928a.f11938f != this) {
                    return p.a();
                } else {
                    if (!this.f11928a.f11937e) {
                        this.f11929b[i2] = true;
                    }
                    try {
                        return new a(d.this.f11910a.b(this.f11928a.f11936d[i2]));
                    } catch (FileNotFoundException unused) {
                        return p.a();
                    }
                }
            }
        }

        public y b(int i2) {
            synchronized (d.this) {
                if (this.f11930c) {
                    throw new IllegalStateException();
                } else if (!this.f11928a.f11937e || this.f11928a.f11938f != this) {
                    return null;
                } else {
                    try {
                        return d.this.f11910a.a(this.f11928a.f11935c[i2]);
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        public void c() throws IOException {
            synchronized (d.this) {
                if (!this.f11930c) {
                    if (this.f11928a.f11938f == this) {
                        d.this.a(this, true);
                    }
                    this.f11930c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        void d() {
            if (this.f11928a.f11938f == this) {
                int i2 = 0;
                while (true) {
                    d dVar = d.this;
                    if (i2 < dVar.f11917h) {
                        try {
                            dVar.f11910a.e(this.f11928a.f11936d[i2]);
                        } catch (IOException unused) {
                        }
                        i2++;
                    } else {
                        this.f11928a.f11938f = null;
                        return;
                    }
                }
            }
        }

        public void b() {
            synchronized (d.this) {
                if (!this.f11930c && this.f11928a.f11938f == this) {
                    try {
                        d.this.a(this, false);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        public void a() throws IOException {
            synchronized (d.this) {
                if (!this.f11930c) {
                    if (this.f11928a.f11938f == this) {
                        d.this.a(this, false);
                    }
                    this.f11930c = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }
    }

    synchronized void a(C0333d dVar, boolean z2) throws IOException {
        e eVar = dVar.f11928a;
        if (eVar.f11938f == dVar) {
            if (z2 && !eVar.f11937e) {
                for (int i2 = 0; i2 < this.f11917h; i2++) {
                    if (!dVar.f11929b[i2]) {
                        dVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    } else if (!this.f11910a.d(eVar.f11936d[i2])) {
                        dVar.a();
                        return;
                    }
                }
            }
            for (int i3 = 0; i3 < this.f11917h; i3++) {
                File file = eVar.f11936d[i3];
                if (!z2) {
                    this.f11910a.e(file);
                } else if (this.f11910a.d(file)) {
                    File file2 = eVar.f11935c[i3];
                    this.f11910a.a(file, file2);
                    long j2 = eVar.f11934b[i3];
                    long g2 = this.f11910a.g(file2);
                    eVar.f11934b[i3] = g2;
                    this.f11918i = (this.f11918i - j2) + g2;
                }
            }
            this.l++;
            eVar.f11938f = null;
            if (eVar.f11937e || z2) {
                eVar.f11937e = true;
                this.f11919j.a(B).writeByte(32);
                this.f11919j.a(eVar.f11933a);
                eVar.a(this.f11919j);
                this.f11919j.writeByte(10);
                if (z2) {
                    long j3 = this.r;
                    this.r = 1 + j3;
                    eVar.f11939g = j3;
                }
            } else {
                this.f11920k.remove(eVar.f11933a);
                this.f11919j.a(D).writeByte(32);
                this.f11919j.a(eVar.f11933a);
                this.f11919j.writeByte(10);
            }
            this.f11919j.flush();
            if (this.f11918i > this.f11916g || D()) {
                this.s.execute(this.t);
            }
            return;
        }
        throw new IllegalStateException();
    }

    boolean a(e eVar) throws IOException {
        C0333d dVar = eVar.f11938f;
        if (dVar != null) {
            dVar.d();
        }
        for (int i2 = 0; i2 < this.f11917h; i2++) {
            this.f11910a.e(eVar.f11935c[i2]);
            long j2 = this.f11918i;
            long[] jArr = eVar.f11934b;
            this.f11918i = j2 - jArr[i2];
            jArr[i2] = 0;
        }
        this.l++;
        this.f11919j.a(D).writeByte(32).a(eVar.f11933a).writeByte(10);
        this.f11920k.remove(eVar.f11933a);
        if (D()) {
            this.s.execute(this.t);
        }
        return true;
    }
}
