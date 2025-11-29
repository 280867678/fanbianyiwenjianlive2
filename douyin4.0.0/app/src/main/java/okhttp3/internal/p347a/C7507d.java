package okhttp3.internal.p347a;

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
import okhttp3.internal.C7516c;
import okhttp3.internal.p351e.FileSystem;
import okhttp3.internal.p352f.Platform;
import okio.AbstractC7607x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;

/* compiled from: DiskLruCache.java */
/* renamed from: okhttp3.internal.a.d */
/* loaded from: classes2.dex */
public final class C7507d implements Closeable, Flushable {

    /* renamed from: a */
    static final String f36666a = "journal";

    /* renamed from: b */
    static final String f36667b = "journal.tmp";

    /* renamed from: c */
    static final String f36668c = "journal.bkp";

    /* renamed from: d */
    static final String f36669d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    static final String f36670e = "1";

    /* renamed from: f */
    static final long f36671f = -1;

    /* renamed from: t */
    private static final String f36674t = "CLEAN";

    /* renamed from: u */
    private static final String f36675u = "DIRTY";

    /* renamed from: v */
    private static final String f36676v = "REMOVE";

    /* renamed from: w */
    private static final String f36677w = "READ";

    /* renamed from: A */
    private final int f36678A;

    /* renamed from: B */
    private long f36679B;

    /* renamed from: E */
    private final Executor f36682E;

    /* renamed from: h */
    final FileSystem f36684h;

    /* renamed from: i */
    final File f36685i;

    /* renamed from: j */
    final int f36686j;

    /* renamed from: k */
    BufferedSink f36687k;

    /* renamed from: m */
    int f36689m;

    /* renamed from: n */
    boolean f36690n;

    /* renamed from: o */
    boolean f36691o;

    /* renamed from: p */
    boolean f36692p;

    /* renamed from: q */
    boolean f36693q;

    /* renamed from: r */
    boolean f36694r;

    /* renamed from: x */
    private final File f36695x;

    /* renamed from: y */
    private final File f36696y;

    /* renamed from: z */
    private final File f36697z;

    /* renamed from: s */
    static final /* synthetic */ boolean f36673s = !C7507d.class.desiredAssertionStatus();

    /* renamed from: g */
    static final Pattern f36672g = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: C */
    private long f36680C = 0;

    /* renamed from: l */
    final LinkedHashMap<String, C7513b> f36688l = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: D */
    private long f36681D = 0;

    /* renamed from: F */
    private final Runnable f36683F = new Runnable() { // from class: okhttp3.internal.a.d.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (C7507d.this) {
                if (!(!C7507d.this.f36691o) && !C7507d.this.f36692p) {
                    try {
                        C7507d.this.m1685h();
                    } catch (IOException unused) {
                        C7507d.this.f36693q = true;
                    }
                    try {
                        if (C7507d.this.m1687f()) {
                            C7507d.this.m1695b();
                            C7507d.this.f36689m = 0;
                        }
                    } catch (IOException unused2) {
                        C7507d.this.f36694r = true;
                        C7507d.this.f36687k = Okio.m708a(Okio.m717a());
                    }
                }
            }
        }
    };

    C7507d(FileSystem aVar, File file, int i, int i2, long j, Executor executor) {
        this.f36684h = aVar;
        this.f36685i = file;
        this.f36678A = i;
        this.f36695x = new File(file, f36666a);
        this.f36696y = new File(file, f36667b);
        this.f36697z = new File(file, f36668c);
        this.f36686j = i2;
        this.f36679B = j;
        this.f36682E = executor;
    }

    /* renamed from: a */
    public synchronized void m1702a() throws IOException {
        if (!f36673s && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.f36691o) {
            if (this.f36684h.mo1484e(this.f36697z)) {
                if (this.f36684h.mo1484e(this.f36695x)) {
                    this.f36684h.mo1485d(this.f36697z);
                } else {
                    this.f36684h.mo1488a(this.f36697z, this.f36695x);
                }
            }
            if (this.f36684h.mo1484e(this.f36695x)) {
                try {
                    m1681l();
                    m1679n();
                    this.f36691o = true;
                    return;
                } catch (IOException e) {
                    Platform c = Platform.m1446c();
                    c.mo1462a(5, "DiskLruCache " + this.f36685i + " is corrupt: " + e.getMessage() + ", removing", e);
                    m1684i();
                    this.f36692p = false;
                }
            }
            m1695b();
            this.f36691o = true;
        }
    }

    /* renamed from: a */
    public static C7507d m1696a(FileSystem aVar, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            return new C7507d(aVar, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C7516c.m1631a("OkHttp DiskLruCache", true)));
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: l */
    private void m1681l() throws IOException {
        BufferedSource a = Okio.m707a(this.f36684h.mo1489a(this.f36695x));
        try {
            String v = a.mo632v();
            String v2 = a.mo632v();
            String v3 = a.mo632v();
            String v4 = a.mo632v();
            String v5 = a.mo632v();
            if (!f36669d.equals(v) || !"1".equals(v2) || !Integer.toString(this.f36678A).equals(v3) || !Integer.toString(this.f36686j).equals(v4) || !"".equals(v5)) {
                throw new IOException("unexpected journal header: [" + v + ", " + v2 + ", " + v4 + ", " + v5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m1690d(a.mo632v());
                    i++;
                } catch (EOFException unused) {
                    this.f36689m = i - this.f36688l.size();
                    if (!a.mo648g()) {
                        m1695b();
                    } else {
                        this.f36687k = m1680m();
                    }
                    C7516c.m1641a(a);
                    return;
                }
            }
        } catch (Throwable th) {
            C7516c.m1641a(a);
            throw th;
        }
    }

    /* renamed from: m */
    private BufferedSink m1680m() throws FileNotFoundException {
        return Okio.m708a(new FaultHidingSink(this.f36684h.mo1486c(this.f36695x)) { // from class: okhttp3.internal.a.d.2

            /* renamed from: a */
            static final /* synthetic */ boolean f36699a = !C7507d.class.desiredAssertionStatus();

            @Override // okhttp3.internal.p347a.FaultHidingSink
            /* renamed from: a */
            protected void mo1661a(IOException iOException) {
                if (f36699a || Thread.holdsLock(C7507d.this)) {
                    C7507d.this.f36690n = true;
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
                if (indexOf == 6 && str.startsWith(f36676v)) {
                    this.f36688l.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C7513b bVar = this.f36688l.get(str2);
            if (bVar == null) {
                bVar = new C7513b(str2);
                this.f36688l.put(str2, bVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(f36674t)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                bVar.f36714e = true;
                bVar.f36715f = null;
                bVar.m1668a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(f36675u)) {
                bVar.f36715f = new C7511a(bVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(f36677w)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: n */
    private void m1679n() throws IOException {
        this.f36684h.mo1485d(this.f36696y);
        Iterator<C7513b> it = this.f36688l.values().iterator();
        while (it.hasNext()) {
            C7513b next = it.next();
            int i = 0;
            if (next.f36715f == null) {
                while (i < this.f36686j) {
                    this.f36680C += next.f36711b[i];
                    i++;
                }
            } else {
                next.f36715f = null;
                while (i < this.f36686j) {
                    this.f36684h.mo1485d(next.f36712c[i]);
                    this.f36684h.mo1485d(next.f36713d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: b */
    synchronized void m1695b() throws IOException {
        if (this.f36687k != null) {
            this.f36687k.close();
        }
        BufferedSink a = Okio.m708a(this.f36684h.mo1487b(this.f36696y));
        a.mo690b(f36669d).mo677m(10);
        a.mo690b("1").mo677m(10);
        a.mo674o(this.f36678A).mo677m(10);
        a.mo674o(this.f36686j).mo677m(10);
        a.mo677m(10);
        for (C7513b bVar : this.f36688l.values()) {
            if (bVar.f36715f != null) {
                a.mo690b(f36675u).mo677m(32);
                a.mo690b(bVar.f36710a);
                a.mo677m(10);
            } else {
                a.mo690b(f36674t).mo677m(32);
                a.mo690b(bVar.f36710a);
                bVar.m1669a(a);
                a.mo677m(10);
            }
        }
        a.close();
        if (this.f36684h.mo1484e(this.f36695x)) {
            this.f36684h.mo1488a(this.f36695x, this.f36697z);
        }
        this.f36684h.mo1488a(this.f36696y, this.f36695x);
        this.f36684h.mo1485d(this.f36697z);
        this.f36687k = m1680m();
        this.f36690n = false;
        this.f36694r = false;
    }

    /* renamed from: a */
    public synchronized C7514c m1700a(String str) throws IOException {
        m1702a();
        m1678o();
        m1688e(str);
        C7513b bVar = this.f36688l.get(str);
        if (bVar != null && bVar.f36714e) {
            C7514c a = bVar.m1670a();
            if (a == null) {
                return null;
            }
            this.f36689m++;
            this.f36687k.mo690b(f36677w).mo677m(32).mo690b(str).mo677m(10);
            if (m1687f()) {
                this.f36682E.execute(this.f36683F);
            }
            return a;
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public C7511a m1694b(String str) throws IOException {
        return m1699a(str, -1L);
    }

    /* renamed from: a */
    synchronized C7511a m1699a(String str, long j) throws IOException {
        m1702a();
        m1678o();
        m1688e(str);
        C7513b bVar = this.f36688l.get(str);
        if (j != -1 && (bVar == null || bVar.f36716g != j)) {
            return null;
        }
        if (bVar != null && bVar.f36715f != null) {
            return null;
        }
        if (!this.f36693q && !this.f36694r) {
            this.f36687k.mo690b(f36675u).mo677m(32).mo690b(str).mo677m(10);
            this.f36687k.flush();
            if (this.f36690n) {
                return null;
            }
            if (bVar == null) {
                bVar = new C7513b(str);
                this.f36688l.put(str, bVar);
            }
            C7511a aVar = new C7511a(bVar);
            bVar.f36715f = aVar;
            return aVar;
        }
        this.f36682E.execute(this.f36683F);
        return null;
    }

    /* renamed from: c */
    public File m1693c() {
        return this.f36685i;
    }

    /* renamed from: d */
    public synchronized long m1691d() {
        return this.f36679B;
    }

    /* renamed from: a */
    public synchronized void m1701a(long j) {
        this.f36679B = j;
        if (this.f36691o) {
            this.f36682E.execute(this.f36683F);
        }
    }

    /* renamed from: e */
    public synchronized long m1689e() throws IOException {
        m1702a();
        return this.f36680C;
    }

    /* renamed from: a */
    synchronized void m1698a(C7511a aVar, boolean z) throws IOException {
        C7513b bVar = aVar.f36705a;
        if (bVar.f36715f == aVar) {
            if (z && !bVar.f36714e) {
                for (int i = 0; i < this.f36686j; i++) {
                    if (!aVar.f36706b[i]) {
                        aVar.m1672c();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!this.f36684h.mo1484e(bVar.f36713d[i])) {
                        aVar.m1672c();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f36686j; i2++) {
                File file = bVar.f36713d[i2];
                if (!z) {
                    this.f36684h.mo1485d(file);
                } else if (this.f36684h.mo1484e(file)) {
                    File file2 = bVar.f36712c[i2];
                    this.f36684h.mo1488a(file, file2);
                    long j = bVar.f36711b[i2];
                    long f = this.f36684h.mo1483f(file2);
                    bVar.f36711b[i2] = f;
                    this.f36680C = (this.f36680C - j) + f;
                }
            }
            this.f36689m++;
            bVar.f36715f = null;
            if (bVar.f36714e || z) {
                bVar.f36714e = true;
                this.f36687k.mo690b(f36674t).mo677m(32);
                this.f36687k.mo690b(bVar.f36710a);
                bVar.m1669a(this.f36687k);
                this.f36687k.mo677m(10);
                if (z) {
                    long j2 = this.f36681D;
                    this.f36681D = 1 + j2;
                    bVar.f36716g = j2;
                }
            } else {
                this.f36688l.remove(bVar.f36710a);
                this.f36687k.mo690b(f36676v).mo677m(32);
                this.f36687k.mo690b(bVar.f36710a);
                this.f36687k.mo677m(10);
            }
            this.f36687k.flush();
            if (this.f36680C > this.f36679B || m1687f()) {
                this.f36682E.execute(this.f36683F);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: f */
    boolean m1687f() {
        int i = this.f36689m;
        return i >= 2000 && i >= this.f36688l.size();
    }

    /* renamed from: c */
    public synchronized boolean m1692c(String str) throws IOException {
        m1702a();
        m1678o();
        m1688e(str);
        C7513b bVar = this.f36688l.get(str);
        if (bVar == null) {
            return false;
        }
        boolean a = m1697a(bVar);
        if (a && this.f36680C <= this.f36679B) {
            this.f36693q = false;
        }
        return a;
    }

    /* renamed from: a */
    boolean m1697a(C7513b bVar) throws IOException {
        if (bVar.f36715f != null) {
            bVar.f36715f.m1676a();
        }
        for (int i = 0; i < this.f36686j; i++) {
            this.f36684h.mo1485d(bVar.f36712c[i]);
            this.f36680C -= bVar.f36711b[i];
            bVar.f36711b[i] = 0;
        }
        this.f36689m++;
        this.f36687k.mo690b(f36676v).mo677m(32).mo690b(bVar.f36710a).mo677m(10);
        this.f36688l.remove(bVar.f36710a);
        if (m1687f()) {
            this.f36682E.execute(this.f36683F);
        }
        return true;
    }

    /* renamed from: g */
    public synchronized boolean m1686g() {
        return this.f36692p;
    }

    /* renamed from: o */
    private synchronized void m1678o() {
        if (m1686g()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.f36691o) {
            m1678o();
            m1685h();
            this.f36687k.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        C7513b[] bVarArr;
        if (this.f36691o && !this.f36692p) {
            for (C7513b bVar : (C7513b[]) this.f36688l.values().toArray(new C7513b[this.f36688l.size()])) {
                if (bVar.f36715f != null) {
                    bVar.f36715f.m1672c();
                }
            }
            m1685h();
            this.f36687k.close();
            this.f36687k = null;
            this.f36692p = true;
            return;
        }
        this.f36692p = true;
    }

    /* renamed from: h */
    void m1685h() throws IOException {
        while (this.f36680C > this.f36679B) {
            m1697a(this.f36688l.values().iterator().next());
        }
        this.f36693q = false;
    }

    /* renamed from: i */
    public void m1684i() throws IOException {
        close();
        this.f36684h.mo1482g(this.f36685i);
    }

    /* renamed from: j */
    public synchronized void m1683j() throws IOException {
        m1702a();
        for (C7513b bVar : (C7513b[]) this.f36688l.values().toArray(new C7513b[this.f36688l.size()])) {
            m1697a(bVar);
        }
        this.f36693q = false;
    }

    /* renamed from: e */
    private void m1688e(String str) {
        if (!f36672g.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    /* renamed from: k */
    public synchronized Iterator<C7514c> m1682k() throws IOException {
        m1702a();
        return new Iterator<C7514c>() { // from class: okhttp3.internal.a.d.3

            /* renamed from: a */
            final Iterator<C7513b> f36701a;

            /* renamed from: b */
            C7514c f36702b;

            /* renamed from: c */
            C7514c f36703c;

            {
                this.f36701a = new ArrayList(C7507d.this.f36688l.values()).iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f36702b != null) {
                    return true;
                }
                synchronized (C7507d.this) {
                    if (C7507d.this.f36692p) {
                        return false;
                    }
                    while (this.f36701a.hasNext()) {
                        C7514c a = this.f36701a.next().m1670a();
                        if (a != null) {
                            this.f36702b = a;
                            return true;
                        }
                    }
                    return false;
                }
            }

            /* renamed from: a */
            public C7514c next() {
                if (hasNext()) {
                    this.f36703c = this.f36702b;
                    this.f36702b = null;
                    return this.f36703c;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                C7514c cVar = this.f36703c;
                if (cVar != null) {
                    try {
                        C7507d.this.m1692c(cVar.f36719b);
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        this.f36703c = null;
                        throw th;
                    }
                    this.f36703c = null;
                    return;
                }
                throw new IllegalStateException("remove() before next()");
            }
        };
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: okhttp3.internal.a.d$c */
    /* loaded from: classes2.dex */
    public final class C7514c implements Closeable {

        /* renamed from: b */
        private final String f36719b;

        /* renamed from: c */
        private final long f36720c;

        /* renamed from: d */
        private final AbstractC7607x[] f36721d;

        /* renamed from: e */
        private final long[] f36722e;

        C7514c(String str, long j, AbstractC7607x[] xVarArr, long[] jArr) {
            this.f36719b = str;
            this.f36720c = j;
            this.f36721d = xVarArr;
            this.f36722e = jArr;
        }

        /* renamed from: a */
        public String m1666a() {
            return this.f36719b;
        }

        @Nullable
        /* renamed from: b */
        public C7511a m1663b() throws IOException {
            return C7507d.this.m1699a(this.f36719b, this.f36720c);
        }

        /* renamed from: a */
        public AbstractC7607x m1665a(int i) {
            return this.f36721d[i];
        }

        /* renamed from: b */
        public long m1662b(int i) {
            return this.f36722e[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (AbstractC7607x xVar : this.f36721d) {
                C7516c.m1641a(xVar);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: okhttp3.internal.a.d$a */
    /* loaded from: classes2.dex */
    public final class C7511a {

        /* renamed from: a */
        final C7513b f36705a;

        /* renamed from: b */
        final boolean[] f36706b;

        /* renamed from: d */
        private boolean f36708d;

        C7511a(C7513b bVar) {
            this.f36705a = bVar;
            this.f36706b = bVar.f36714e ? null : new boolean[C7507d.this.f36686j];
        }

        /* renamed from: a */
        void m1676a() {
            if (this.f36705a.f36715f == this) {
                for (int i = 0; i < C7507d.this.f36686j; i++) {
                    try {
                        C7507d.this.f36684h.mo1485d(this.f36705a.f36713d[i]);
                    } catch (IOException unused) {
                    }
                }
                this.f36705a.f36715f = null;
            }
        }

        /* renamed from: a */
        public AbstractC7607x m1675a(int i) {
            synchronized (C7507d.this) {
                if (this.f36708d) {
                    throw new IllegalStateException();
                } else if (!this.f36705a.f36714e || this.f36705a.f36715f != this) {
                    return null;
                } else {
                    try {
                        return C7507d.this.f36684h.mo1489a(this.f36705a.f36712c[i]);
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        /* renamed from: b */
        public Sink m1673b(int i) {
            synchronized (C7507d.this) {
                if (this.f36708d) {
                    throw new IllegalStateException();
                } else if (this.f36705a.f36715f != this) {
                    return Okio.m717a();
                } else {
                    if (!this.f36705a.f36714e) {
                        this.f36706b[i] = true;
                    }
                    try {
                        return new FaultHidingSink(C7507d.this.f36684h.mo1487b(this.f36705a.f36713d[i])) { // from class: okhttp3.internal.a.d.a.1
                            @Override // okhttp3.internal.p347a.FaultHidingSink
                            /* renamed from: a */
                            protected void mo1661a(IOException iOException) {
                                synchronized (C7507d.this) {
                                    C7511a.this.m1676a();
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
            synchronized (C7507d.this) {
                if (!this.f36708d) {
                    if (this.f36705a.f36715f == this) {
                        C7507d.this.m1698a(this, true);
                    }
                    this.f36708d = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: c */
        public void m1672c() throws IOException {
            synchronized (C7507d.this) {
                if (!this.f36708d) {
                    if (this.f36705a.f36715f == this) {
                        C7507d.this.m1698a(this, false);
                    }
                    this.f36708d = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: d */
        public void m1671d() {
            synchronized (C7507d.this) {
                if (!this.f36708d && this.f36705a.f36715f == this) {
                    try {
                        C7507d.this.m1698a(this, false);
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
    public final class C7513b {

        /* renamed from: a */
        final String f36710a;

        /* renamed from: b */
        final long[] f36711b;

        /* renamed from: c */
        final File[] f36712c;

        /* renamed from: d */
        final File[] f36713d;

        /* renamed from: e */
        boolean f36714e;

        /* renamed from: f */
        C7511a f36715f;

        /* renamed from: g */
        long f36716g;

        C7513b(String str) {
            this.f36710a = str;
            this.f36711b = new long[C7507d.this.f36686j];
            this.f36712c = new File[C7507d.this.f36686j];
            this.f36713d = new File[C7507d.this.f36686j];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < C7507d.this.f36686j; i++) {
                sb.append(i);
                this.f36712c[i] = new File(C7507d.this.f36685i, sb.toString());
                sb.append(".tmp");
                this.f36713d[i] = new File(C7507d.this.f36685i, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        void m1668a(String[] strArr) throws IOException {
            if (strArr.length == C7507d.this.f36686j) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f36711b[i] = Long.parseLong(strArr[i]);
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
            for (long j : this.f36711b) {
                dVar.mo677m(32).mo674o(j);
            }
        }

        /* renamed from: b */
        private IOException m1667b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        C7514c m1670a() {
            if (Thread.holdsLock(C7507d.this)) {
                AbstractC7607x[] xVarArr = new AbstractC7607x[C7507d.this.f36686j];
                long[] jArr = (long[]) this.f36711b.clone();
                for (int i = 0; i < C7507d.this.f36686j; i++) {
                    try {
                        xVarArr[i] = C7507d.this.f36684h.mo1489a(this.f36712c[i]);
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < C7507d.this.f36686j && xVarArr[i2] != null; i2++) {
                            C7516c.m1641a(xVarArr[i2]);
                        }
                        try {
                            C7507d.this.m1697a(this);
                            return null;
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                }
                return new C7514c(this.f36710a, this.f36716g, xVarArr, jArr);
            }
            throw new AssertionError();
        }
    }
}
