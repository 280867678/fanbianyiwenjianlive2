package okhttp3.internal.p320a;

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
import okhttp3.internal.C6448c;
import okhttp3.internal.p324e.FileSystem;
import okhttp3.internal.p325f.Platform;
import okio.AbstractC6539x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;

/* compiled from: DiskLruCache.java */
/* renamed from: okhttp3.internal.a.d */
/* loaded from: classes2.dex */
public final class C6439d implements Closeable, Flushable {

    /* renamed from: a */
    static final String f33148a = "journal";

    /* renamed from: b */
    static final String f33149b = "journal.tmp";

    /* renamed from: c */
    static final String f33150c = "journal.bkp";

    /* renamed from: d */
    static final String f33151d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    static final String f33152e = "1";

    /* renamed from: f */
    static final long f33153f = -1;

    /* renamed from: t */
    private static final String f33156t = "CLEAN";

    /* renamed from: u */
    private static final String f33157u = "DIRTY";

    /* renamed from: v */
    private static final String f33158v = "REMOVE";

    /* renamed from: w */
    private static final String f33159w = "READ";

    /* renamed from: A */
    private final int f33160A;

    /* renamed from: B */
    private long f33161B;

    /* renamed from: E */
    private final Executor f33164E;

    /* renamed from: h */
    final FileSystem f33166h;

    /* renamed from: i */
    final File f33167i;

    /* renamed from: j */
    final int f33168j;

    /* renamed from: k */
    BufferedSink f33169k;

    /* renamed from: m */
    int f33171m;

    /* renamed from: n */
    boolean f33172n;

    /* renamed from: o */
    boolean f33173o;

    /* renamed from: p */
    boolean f33174p;

    /* renamed from: q */
    boolean f33175q;

    /* renamed from: r */
    boolean f33176r;

    /* renamed from: x */
    private final File f33177x;

    /* renamed from: y */
    private final File f33178y;

    /* renamed from: z */
    private final File f33179z;

    /* renamed from: s */
    static final /* synthetic */ boolean f33155s = !C6439d.class.desiredAssertionStatus();

    /* renamed from: g */
    static final Pattern f33154g = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: C */
    private long f33162C = 0;

    /* renamed from: l */
    final LinkedHashMap<String, C6445b> f33170l = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: D */
    private long f33163D = 0;

    /* renamed from: F */
    private final Runnable f33165F = new Runnable() { // from class: okhttp3.internal.a.d.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (C6439d.this) {
                if (!(!C6439d.this.f33173o) && !C6439d.this.f33174p) {
                    try {
                        C6439d.this.m1685h();
                    } catch (IOException unused) {
                        C6439d.this.f33175q = true;
                    }
                    try {
                        if (C6439d.this.m1687f()) {
                            C6439d.this.m1695b();
                            C6439d.this.f33171m = 0;
                        }
                    } catch (IOException unused2) {
                        C6439d.this.f33176r = true;
                        C6439d.this.f33169k = Okio.m708a(Okio.m717a());
                    }
                }
            }
        }
    };

    C6439d(FileSystem aVar, File file, int i, int i2, long j, Executor executor) {
        this.f33166h = aVar;
        this.f33167i = file;
        this.f33160A = i;
        this.f33177x = new File(file, f33148a);
        this.f33178y = new File(file, f33149b);
        this.f33179z = new File(file, f33150c);
        this.f33168j = i2;
        this.f33161B = j;
        this.f33164E = executor;
    }

    /* renamed from: a */
    public synchronized void m1702a() throws IOException {
        if (!f33155s && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.f33173o) {
            if (this.f33166h.mo1484e(this.f33179z)) {
                if (this.f33166h.mo1484e(this.f33177x)) {
                    this.f33166h.mo1485d(this.f33179z);
                } else {
                    this.f33166h.mo1488a(this.f33179z, this.f33177x);
                }
            }
            if (this.f33166h.mo1484e(this.f33177x)) {
                try {
                    m1681l();
                    m1679n();
                    this.f33173o = true;
                    return;
                } catch (IOException e) {
                    Platform c = Platform.m1446c();
                    c.mo1462a(5, "DiskLruCache " + this.f33167i + " is corrupt: " + e.getMessage() + ", removing", e);
                    m1684i();
                    this.f33174p = false;
                }
            }
            m1695b();
            this.f33173o = true;
        }
    }

    /* renamed from: a */
    public static C6439d m1696a(FileSystem aVar, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            return new C6439d(aVar, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C6448c.m1631a("OkHttp DiskLruCache", true)));
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: l */
    private void m1681l() throws IOException {
        BufferedSource a = Okio.m707a(this.f33166h.mo1489a(this.f33177x));
        try {
            String v = a.mo632v();
            String v2 = a.mo632v();
            String v3 = a.mo632v();
            String v4 = a.mo632v();
            String v5 = a.mo632v();
            if (!f33151d.equals(v) || !"1".equals(v2) || !Integer.toString(this.f33160A).equals(v3) || !Integer.toString(this.f33168j).equals(v4) || !"".equals(v5)) {
                throw new IOException("unexpected journal header: [" + v + ", " + v2 + ", " + v4 + ", " + v5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m1690d(a.mo632v());
                    i++;
                } catch (EOFException unused) {
                    this.f33171m = i - this.f33170l.size();
                    if (!a.mo648g()) {
                        m1695b();
                    } else {
                        this.f33169k = m1680m();
                    }
                    C6448c.m1641a(a);
                    return;
                }
            }
        } catch (Throwable th) {
            C6448c.m1641a(a);
            throw th;
        }
    }

    /* renamed from: m */
    private BufferedSink m1680m() throws FileNotFoundException {
        return Okio.m708a(new FaultHidingSink(this.f33166h.mo1486c(this.f33177x)) { // from class: okhttp3.internal.a.d.2

            /* renamed from: a */
            static final /* synthetic */ boolean f33181a = !C6439d.class.desiredAssertionStatus();

            @Override // okhttp3.internal.p320a.FaultHidingSink
            /* renamed from: a */
            protected void mo1661a(IOException iOException) {
                if (f33181a || Thread.holdsLock(C6439d.this)) {
                    C6439d.this.f33172n = true;
                    return;
                }
                throw new AssertionError();
            }
        });
    }

    /* renamed from: d */
    private void m1690d(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith(f33158v)) {
                    this.f33170l.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C6445b bVar = this.f33170l.get(str2);
            if (bVar == null) {
                bVar = new C6445b(str2);
                this.f33170l.put(str2, bVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(f33156t)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                bVar.f33196e = true;
                bVar.f33197f = null;
                bVar.m1668a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(f33157u)) {
                bVar.f33197f = new C6443a(bVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(f33159w)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: n */
    private void m1679n() throws IOException {
        this.f33166h.mo1485d(this.f33178y);
        Iterator<C6445b> it = this.f33170l.values().iterator();
        while (it.hasNext()) {
            C6445b next = it.next();
            int i = 0;
            if (next.f33197f == null) {
                while (i < this.f33168j) {
                    this.f33162C += next.f33193b[i];
                    i++;
                }
            } else {
                next.f33197f = null;
                while (i < this.f33168j) {
                    this.f33166h.mo1485d(next.f33194c[i]);
                    this.f33166h.mo1485d(next.f33195d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: b */
    synchronized void m1695b() throws IOException {
        if (this.f33169k != null) {
            this.f33169k.close();
        }
        BufferedSink a = Okio.m708a(this.f33166h.mo1487b(this.f33178y));
        a.mo690b(f33151d).mo677m(10);
        a.mo690b("1").mo677m(10);
        a.mo674o(this.f33160A).mo677m(10);
        a.mo674o(this.f33168j).mo677m(10);
        a.mo677m(10);
        for (C6445b bVar : this.f33170l.values()) {
            if (bVar.f33197f != null) {
                a.mo690b(f33157u).mo677m(32);
                a.mo690b(bVar.f33192a);
                a.mo677m(10);
            } else {
                a.mo690b(f33156t).mo677m(32);
                a.mo690b(bVar.f33192a);
                bVar.m1669a(a);
                a.mo677m(10);
            }
        }
        a.close();
        if (this.f33166h.mo1484e(this.f33177x)) {
            this.f33166h.mo1488a(this.f33177x, this.f33179z);
        }
        this.f33166h.mo1488a(this.f33178y, this.f33177x);
        this.f33166h.mo1485d(this.f33179z);
        this.f33169k = m1680m();
        this.f33172n = false;
        this.f33176r = false;
    }

    /* renamed from: a */
    public synchronized C6446c m1700a(String str) throws IOException {
        m1702a();
        m1678o();
        m1688e(str);
        C6445b bVar = this.f33170l.get(str);
        if (bVar != null && bVar.f33196e) {
            C6446c a = bVar.m1670a();
            if (a == null) {
                return null;
            }
            this.f33171m++;
            this.f33169k.mo690b(f33159w).mo677m(32).mo690b(str).mo677m(10);
            if (m1687f()) {
                this.f33164E.execute(this.f33165F);
            }
            return a;
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public C6443a m1694b(String str) throws IOException {
        return m1699a(str, -1L);
    }

    /* renamed from: a */
    synchronized C6443a m1699a(String str, long j) throws IOException {
        m1702a();
        m1678o();
        m1688e(str);
        C6445b bVar = this.f33170l.get(str);
        if (j != -1 && (bVar == null || bVar.f33198g != j)) {
            return null;
        }
        if (bVar != null && bVar.f33197f != null) {
            return null;
        }
        if (!this.f33175q && !this.f33176r) {
            this.f33169k.mo690b(f33157u).mo677m(32).mo690b(str).mo677m(10);
            this.f33169k.flush();
            if (this.f33172n) {
                return null;
            }
            if (bVar == null) {
                bVar = new C6445b(str);
                this.f33170l.put(str, bVar);
            }
            C6443a aVar = new C6443a(bVar);
            bVar.f33197f = aVar;
            return aVar;
        }
        this.f33164E.execute(this.f33165F);
        return null;
    }

    /* renamed from: c */
    public File m1693c() {
        return this.f33167i;
    }

    /* renamed from: d */
    public synchronized long m1691d() {
        return this.f33161B;
    }

    /* renamed from: a */
    public synchronized void m1701a(long j) {
        this.f33161B = j;
        if (this.f33173o) {
            this.f33164E.execute(this.f33165F);
        }
    }

    /* renamed from: e */
    public synchronized long m1689e() throws IOException {
        m1702a();
        return this.f33162C;
    }

    /* renamed from: a */
    synchronized void m1698a(C6443a aVar, boolean z) throws IOException {
        C6445b bVar = aVar.f33187a;
        if (bVar.f33197f == aVar) {
            if (z && !bVar.f33196e) {
                for (int i = 0; i < this.f33168j; i++) {
                    if (!aVar.f33188b[i]) {
                        aVar.m1672c();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!this.f33166h.mo1484e(bVar.f33195d[i])) {
                        aVar.m1672c();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f33168j; i2++) {
                File file = bVar.f33195d[i2];
                if (!z) {
                    this.f33166h.mo1485d(file);
                } else if (this.f33166h.mo1484e(file)) {
                    File file2 = bVar.f33194c[i2];
                    this.f33166h.mo1488a(file, file2);
                    long j = bVar.f33193b[i2];
                    long f = this.f33166h.mo1483f(file2);
                    bVar.f33193b[i2] = f;
                    this.f33162C = (this.f33162C - j) + f;
                }
            }
            this.f33171m++;
            bVar.f33197f = null;
            if (bVar.f33196e || z) {
                bVar.f33196e = true;
                this.f33169k.mo690b(f33156t).mo677m(32);
                this.f33169k.mo690b(bVar.f33192a);
                bVar.m1669a(this.f33169k);
                this.f33169k.mo677m(10);
                if (z) {
                    long j2 = this.f33163D;
                    this.f33163D = 1 + j2;
                    bVar.f33198g = j2;
                }
            } else {
                this.f33170l.remove(bVar.f33192a);
                this.f33169k.mo690b(f33158v).mo677m(32);
                this.f33169k.mo690b(bVar.f33192a);
                this.f33169k.mo677m(10);
            }
            this.f33169k.flush();
            if (this.f33162C > this.f33161B || m1687f()) {
                this.f33164E.execute(this.f33165F);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: f */
    boolean m1687f() {
        int i = this.f33171m;
        return i >= 2000 && i >= this.f33170l.size();
    }

    /* renamed from: c */
    public synchronized boolean m1692c(String str) throws IOException {
        m1702a();
        m1678o();
        m1688e(str);
        C6445b bVar = this.f33170l.get(str);
        if (bVar == null) {
            return false;
        }
        boolean a = m1697a(bVar);
        if (a && this.f33162C <= this.f33161B) {
            this.f33175q = false;
        }
        return a;
    }

    /* renamed from: a */
    boolean m1697a(C6445b bVar) throws IOException {
        if (bVar.f33197f != null) {
            bVar.f33197f.m1676a();
        }
        for (int i = 0; i < this.f33168j; i++) {
            this.f33166h.mo1485d(bVar.f33194c[i]);
            this.f33162C -= bVar.f33193b[i];
            bVar.f33193b[i] = 0;
        }
        this.f33171m++;
        this.f33169k.mo690b(f33158v).mo677m(32).mo690b(bVar.f33192a).mo677m(10);
        this.f33170l.remove(bVar.f33192a);
        if (m1687f()) {
            this.f33164E.execute(this.f33165F);
        }
        return true;
    }

    /* renamed from: g */
    public synchronized boolean m1686g() {
        return this.f33174p;
    }

    /* renamed from: o */
    private synchronized void m1678o() {
        if (m1686g()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.f33173o) {
            m1678o();
            m1685h();
            this.f33169k.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        C6445b[] bVarArr;
        if (this.f33173o && !this.f33174p) {
            for (C6445b bVar : (C6445b[]) this.f33170l.values().toArray(new C6445b[this.f33170l.size()])) {
                if (bVar.f33197f != null) {
                    bVar.f33197f.m1672c();
                }
            }
            m1685h();
            this.f33169k.close();
            this.f33169k = null;
            this.f33174p = true;
            return;
        }
        this.f33174p = true;
    }

    /* renamed from: h */
    void m1685h() throws IOException {
        while (this.f33162C > this.f33161B) {
            m1697a(this.f33170l.values().iterator().next());
        }
        this.f33175q = false;
    }

    /* renamed from: i */
    public void m1684i() throws IOException {
        close();
        this.f33166h.mo1482g(this.f33167i);
    }

    /* renamed from: j */
    public synchronized void m1683j() throws IOException {
        m1702a();
        for (C6445b bVar : (C6445b[]) this.f33170l.values().toArray(new C6445b[this.f33170l.size()])) {
            m1697a(bVar);
        }
        this.f33175q = false;
    }

    /* renamed from: e */
    private void m1688e(String str) {
        if (!f33154g.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    /* renamed from: k */
    public synchronized Iterator<C6446c> m1682k() throws IOException {
        m1702a();
        return new Iterator<C6446c>() { // from class: okhttp3.internal.a.d.3

            /* renamed from: a */
            final Iterator<C6445b> f33183a;

            /* renamed from: b */
            C6446c f33184b;

            /* renamed from: c */
            C6446c f33185c;

            {
                this.f33183a = new ArrayList(C6439d.this.f33170l.values()).iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f33184b != null) {
                    return true;
                }
                synchronized (C6439d.this) {
                    if (C6439d.this.f33174p) {
                        return false;
                    }
                    while (this.f33183a.hasNext()) {
                        C6446c a = this.f33183a.next().m1670a();
                        if (a != null) {
                            this.f33184b = a;
                            return true;
                        }
                    }
                    return false;
                }
            }

            /* renamed from: a */
            public C6446c next() {
                if (hasNext()) {
                    this.f33185c = this.f33184b;
                    this.f33184b = null;
                    return this.f33185c;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                C6446c cVar = this.f33185c;
                if (cVar != null) {
                    try {
                        C6439d.this.m1692c(cVar.f33201b);
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        this.f33185c = null;
                        throw th;
                    }
                    this.f33185c = null;
                    return;
                }
                throw new IllegalStateException("remove() before next()");
            }
        };
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: okhttp3.internal.a.d$c */
    /* loaded from: classes2.dex */
    public final class C6446c implements Closeable {

        /* renamed from: b */
        private final String f33201b;

        /* renamed from: c */
        private final long f33202c;

        /* renamed from: d */
        private final AbstractC6539x[] f33203d;

        /* renamed from: e */
        private final long[] f33204e;

        C6446c(String str, long j, AbstractC6539x[] xVarArr, long[] jArr) {
            this.f33201b = str;
            this.f33202c = j;
            this.f33203d = xVarArr;
            this.f33204e = jArr;
        }

        /* renamed from: a */
        public String m1666a() {
            return this.f33201b;
        }

        @Nullable
        /* renamed from: b */
        public C6443a m1663b() throws IOException {
            return C6439d.this.m1699a(this.f33201b, this.f33202c);
        }

        /* renamed from: a */
        public AbstractC6539x m1665a(int i) {
            return this.f33203d[i];
        }

        /* renamed from: b */
        public long m1662b(int i) {
            return this.f33204e[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (AbstractC6539x xVar : this.f33203d) {
                C6448c.m1641a(xVar);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: okhttp3.internal.a.d$a */
    /* loaded from: classes2.dex */
    public final class C6443a {

        /* renamed from: a */
        final C6445b f33187a;

        /* renamed from: b */
        final boolean[] f33188b;

        /* renamed from: d */
        private boolean f33190d;

        C6443a(C6445b bVar) {
            this.f33187a = bVar;
            this.f33188b = bVar.f33196e ? null : new boolean[C6439d.this.f33168j];
        }

        /* renamed from: a */
        void m1676a() {
            if (this.f33187a.f33197f == this) {
                for (int i = 0; i < C6439d.this.f33168j; i++) {
                    try {
                        C6439d.this.f33166h.mo1485d(this.f33187a.f33195d[i]);
                    } catch (IOException unused) {
                    }
                }
                this.f33187a.f33197f = null;
            }
        }

        /* renamed from: a */
        public AbstractC6539x m1675a(int i) {
            synchronized (C6439d.this) {
                if (this.f33190d) {
                    throw new IllegalStateException();
                } else if (!this.f33187a.f33196e || this.f33187a.f33197f != this) {
                    return null;
                } else {
                    try {
                        return C6439d.this.f33166h.mo1489a(this.f33187a.f33194c[i]);
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        /* renamed from: b */
        public Sink m1673b(int i) {
            synchronized (C6439d.this) {
                if (this.f33190d) {
                    throw new IllegalStateException();
                } else if (this.f33187a.f33197f != this) {
                    return Okio.m717a();
                } else {
                    if (!this.f33187a.f33196e) {
                        this.f33188b[i] = true;
                    }
                    try {
                        return new FaultHidingSink(C6439d.this.f33166h.mo1487b(this.f33187a.f33195d[i])) { // from class: okhttp3.internal.a.d.a.1
                            @Override // okhttp3.internal.p320a.FaultHidingSink
                            /* renamed from: a */
                            protected void mo1661a(IOException iOException) {
                                synchronized (C6439d.this) {
                                    C6443a.this.m1676a();
                                }
                            }
                        };
                    } catch (FileNotFoundException unused) {
                        return Okio.m717a();
                    }
                }
            }
        }

        /* renamed from: b */
        public void m1674b() throws IOException {
            synchronized (C6439d.this) {
                if (!this.f33190d) {
                    if (this.f33187a.f33197f == this) {
                        C6439d.this.m1698a(this, true);
                    }
                    this.f33190d = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: c */
        public void m1672c() throws IOException {
            synchronized (C6439d.this) {
                if (!this.f33190d) {
                    if (this.f33187a.f33197f == this) {
                        C6439d.this.m1698a(this, false);
                    }
                    this.f33190d = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: d */
        public void m1671d() {
            synchronized (C6439d.this) {
                if (!this.f33190d && this.f33187a.f33197f == this) {
                    try {
                        C6439d.this.m1698a(this, false);
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: okhttp3.internal.a.d$b */
    /* loaded from: classes2.dex */
    public final class C6445b {

        /* renamed from: a */
        final String f33192a;

        /* renamed from: b */
        final long[] f33193b;

        /* renamed from: c */
        final File[] f33194c;

        /* renamed from: d */
        final File[] f33195d;

        /* renamed from: e */
        boolean f33196e;

        /* renamed from: f */
        C6443a f33197f;

        /* renamed from: g */
        long f33198g;

        C6445b(String str) {
            this.f33192a = str;
            this.f33193b = new long[C6439d.this.f33168j];
            this.f33194c = new File[C6439d.this.f33168j];
            this.f33195d = new File[C6439d.this.f33168j];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < C6439d.this.f33168j; i++) {
                sb.append(i);
                this.f33194c[i] = new File(C6439d.this.f33167i, sb.toString());
                sb.append(".tmp");
                this.f33195d[i] = new File(C6439d.this.f33167i, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        void m1668a(String[] strArr) throws IOException {
            if (strArr.length == C6439d.this.f33168j) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f33193b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m1667b(strArr);
                    }
                }
                return;
            }
            throw m1667b(strArr);
        }

        /* renamed from: a */
        void m1669a(BufferedSink dVar) throws IOException {
            for (long j : this.f33193b) {
                dVar.mo677m(32).mo674o(j);
            }
        }

        /* renamed from: b */
        private IOException m1667b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        C6446c m1670a() {
            if (Thread.holdsLock(C6439d.this)) {
                AbstractC6539x[] xVarArr = new AbstractC6539x[C6439d.this.f33168j];
                long[] jArr = (long[]) this.f33193b.clone();
                for (int i = 0; i < C6439d.this.f33168j; i++) {
                    try {
                        xVarArr[i] = C6439d.this.f33166h.mo1489a(this.f33194c[i]);
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < C6439d.this.f33168j && xVarArr[i2] != null; i2++) {
                            C6448c.m1641a(xVarArr[i2]);
                        }
                        try {
                            C6439d.this.m1697a(this);
                            return null;
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                }
                return new C6446c(this.f33192a, this.f33198g, xVarArr, jArr);
            }
            throw new AssertionError();
        }
    }
}
