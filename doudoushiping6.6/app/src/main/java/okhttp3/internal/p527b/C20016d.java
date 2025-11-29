package okhttp3.internal.p527b;

import com.tomatolive.library.utils.ConstantUtils;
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
import okhttp3.internal.C20026c;
import okhttp3.internal.p531f.AbstractC20064a;
import okhttp3.internal.p532g.C20075f;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.C20188o;

/* renamed from: okhttp3.internal.b.d */
/* loaded from: classes3.dex */
public final class C20016d implements Closeable, Flushable {

    /* renamed from: a */
    static final String f61616a = "journal";

    /* renamed from: b */
    static final String f61617b = "journal.tmp";

    /* renamed from: c */
    static final String f61618c = "journal.bkp";

    /* renamed from: d */
    static final String f61619d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    static final String f61620e = "1";

    /* renamed from: f */
    static final long f61621f = -1;

    /* renamed from: t */
    private static final String f61624t = "CLEAN";

    /* renamed from: u */
    private static final String f61625u = "DIRTY";

    /* renamed from: v */
    private static final String f61626v = "REMOVE";

    /* renamed from: w */
    private static final String f61627w = "READ";

    /* renamed from: A */
    private final int f61628A;

    /* renamed from: B */
    private long f61629B;

    /* renamed from: E */
    private final Executor f61632E;

    /* renamed from: h */
    final AbstractC20064a f61634h;

    /* renamed from: i */
    final File f61635i;

    /* renamed from: j */
    final int f61636j;

    /* renamed from: k */
    AbstractC20177d f61637k;

    /* renamed from: m */
    int f61639m;

    /* renamed from: n */
    boolean f61640n;

    /* renamed from: o */
    boolean f61641o;

    /* renamed from: p */
    boolean f61642p;

    /* renamed from: q */
    boolean f61643q;

    /* renamed from: r */
    boolean f61644r;

    /* renamed from: x */
    private final File f61645x;

    /* renamed from: y */
    private final File f61646y;

    /* renamed from: z */
    private final File f61647z;

    /* renamed from: s */
    static final /* synthetic */ boolean f61623s = !C20016d.class.desiredAssertionStatus();

    /* renamed from: g */
    static final Pattern f61622g = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: C */
    private long f61630C = 0;

    /* renamed from: l */
    final LinkedHashMap<String, C20022b> f61638l = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: D */
    private long f61631D = 0;

    /* renamed from: F */
    private final Runnable f61633F = new Runnable() { // from class: okhttp3.internal.b.d.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (C20016d.this) {
                if (!(!C20016d.this.f61641o) && !C20016d.this.f61642p) {
                    try {
                        C20016d.this.m8370h();
                    } catch (IOException unused) {
                        C20016d.this.f61643q = true;
                    }
                    try {
                        if (C20016d.this.m8372f()) {
                            C20016d.this.m8380b();
                            C20016d.this.f61639m = 0;
                        }
                    } catch (IOException unused2) {
                        C20016d.this.f61644r = true;
                        C20016d.this.f61637k = C20188o.m7402a(C20188o.m7411a());
                    }
                }
            }
        }
    };

    C20016d(AbstractC20064a aVar, File file, int i, int i2, long j, Executor executor) {
        this.f61634h = aVar;
        this.f61635i = file;
        this.f61628A = i;
        this.f61645x = new File(file, f61616a);
        this.f61646y = new File(file, f61617b);
        this.f61647z = new File(file, f61618c);
        this.f61636j = i2;
        this.f61629B = j;
        this.f61632E = executor;
    }

    /* renamed from: a */
    public synchronized void m8387a() throws IOException {
        if (!f61623s && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.f61641o) {
            if (this.f61634h.mo8172e(this.f61647z)) {
                if (this.f61634h.mo8172e(this.f61645x)) {
                    this.f61634h.mo8173d(this.f61647z);
                } else {
                    this.f61634h.mo8176a(this.f61647z, this.f61645x);
                }
            }
            if (this.f61634h.mo8172e(this.f61645x)) {
                try {
                    m8366l();
                    m8364n();
                    this.f61641o = true;
                    return;
                } catch (IOException e) {
                    C20075f c = C20075f.m8134c();
                    c.mo8150a(5, "DiskLruCache " + this.f61635i + " is corrupt: " + e.getMessage() + ", removing", e);
                    m8369i();
                    this.f61642p = false;
                }
            }
            m8380b();
            this.f61641o = true;
        }
    }

    /* renamed from: a */
    public static C20016d m8381a(AbstractC20064a aVar, File file, int i, int i2, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i2 > 0) {
            return new C20016d(aVar, file, i, i2, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C20026c.m8326a("OkHttp DiskLruCache", true)));
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    /* renamed from: l */
    private void m8366l() throws IOException {
        AbstractC20178e a = C20188o.m7401a(this.f61634h.mo8177a(this.f61645x));
        try {
            String u = a.mo7326u();
            String u2 = a.mo7326u();
            String u3 = a.mo7326u();
            String u4 = a.mo7326u();
            String u5 = a.mo7326u();
            if (!f61619d.equals(u) || !"1".equals(u2) || !Integer.toString(this.f61628A).equals(u3) || !Integer.toString(this.f61636j).equals(u4) || !"".equals(u5)) {
                throw new IOException("unexpected journal header: [" + u + ", " + u2 + ", " + u4 + ", " + u5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m8375d(a.mo7326u());
                    i++;
                } catch (EOFException unused) {
                    this.f61639m = i - this.f61638l.size();
                    if (!a.mo7343f()) {
                        m8380b();
                    } else {
                        this.f61637k = m8365m();
                    }
                    C20026c.m8336a(a);
                    return;
                }
            }
        } catch (Throwable th) {
            C20026c.m8336a(a);
            throw th;
        }
    }

    /* renamed from: m */
    private AbstractC20177d m8365m() throws FileNotFoundException {
        return C20188o.m7402a(new C20024e(this.f61634h.mo8174c(this.f61645x)) { // from class: okhttp3.internal.b.d.2

            /* renamed from: a */
            static final /* synthetic */ boolean f61649a = !C20016d.class.desiredAssertionStatus();

            @Override // okhttp3.internal.p527b.C20024e
            /* renamed from: a */
            protected void mo8346a(IOException iOException) {
                if (f61649a || Thread.holdsLock(C20016d.this)) {
                    C20016d.this.f61640n = true;
                    return;
                }
                throw new AssertionError();
            }
        });
    }

    /* renamed from: d */
    private void m8375d(String str) throws IOException {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i = indexOf + 1;
            int indexOf2 = str.indexOf(32, i);
            if (indexOf2 == -1) {
                str2 = str.substring(i);
                if (indexOf == 6 && str.startsWith(f61626v)) {
                    this.f61638l.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i, indexOf2);
            }
            C20022b bVar = this.f61638l.get(str2);
            if (bVar == null) {
                bVar = new C20022b(str2);
                this.f61638l.put(str2, bVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(f61624t)) {
                String[] split = str.substring(indexOf2 + 1).split(ConstantUtils.PLACEHOLDER_STR_ONE);
                bVar.f61664e = true;
                bVar.f61665f = null;
                bVar.m8353a(split);
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(f61625u)) {
                bVar.f61665f = new C20020a(bVar);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(f61627w)) {
                throw new IOException("unexpected journal line: " + str);
            }
        } else {
            throw new IOException("unexpected journal line: " + str);
        }
    }

    /* renamed from: n */
    private void m8364n() throws IOException {
        this.f61634h.mo8173d(this.f61646y);
        Iterator<C20022b> it2 = this.f61638l.values().iterator();
        while (it2.hasNext()) {
            C20022b next = it2.next();
            int i = 0;
            if (next.f61665f == null) {
                while (i < this.f61636j) {
                    this.f61630C += next.f61661b[i];
                    i++;
                }
            } else {
                next.f61665f = null;
                while (i < this.f61636j) {
                    this.f61634h.mo8173d(next.f61662c[i]);
                    this.f61634h.mo8173d(next.f61663d[i]);
                    i++;
                }
                it2.remove();
            }
        }
    }

    /* renamed from: b */
    synchronized void m8380b() throws IOException {
        if (this.f61637k != null) {
            this.f61637k.close();
        }
        AbstractC20177d a = C20188o.m7402a(this.f61634h.mo8175b(this.f61646y));
        a.mo7384b(f61619d).mo7371m(10);
        a.mo7384b("1").mo7371m(10);
        a.mo7368o(this.f61628A).mo7371m(10);
        a.mo7368o(this.f61636j).mo7371m(10);
        a.mo7371m(10);
        for (C20022b bVar : this.f61638l.values()) {
            if (bVar.f61665f != null) {
                a.mo7384b(f61625u).mo7371m(32);
                a.mo7384b(bVar.f61660a);
                a.mo7371m(10);
            } else {
                a.mo7384b(f61624t).mo7371m(32);
                a.mo7384b(bVar.f61660a);
                bVar.m8354a(a);
                a.mo7371m(10);
            }
        }
        a.close();
        if (this.f61634h.mo8172e(this.f61645x)) {
            this.f61634h.mo8176a(this.f61645x, this.f61647z);
        }
        this.f61634h.mo8176a(this.f61646y, this.f61645x);
        this.f61634h.mo8173d(this.f61647z);
        this.f61637k = m8365m();
        this.f61640n = false;
        this.f61644r = false;
    }

    /* renamed from: a */
    public synchronized C20023c m8385a(String str) throws IOException {
        m8387a();
        m8363o();
        m8373e(str);
        C20022b bVar = this.f61638l.get(str);
        if (bVar != null && bVar.f61664e) {
            C20023c a = bVar.m8355a();
            if (a == null) {
                return null;
            }
            this.f61639m++;
            this.f61637k.mo7384b(f61627w).mo7371m(32).mo7384b(str).mo7371m(10);
            if (m8372f()) {
                this.f61632E.execute(this.f61633F);
            }
            return a;
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public C20020a m8379b(String str) throws IOException {
        return m8384a(str, -1L);
    }

    /* renamed from: a */
    synchronized C20020a m8384a(String str, long j) throws IOException {
        m8387a();
        m8363o();
        m8373e(str);
        C20022b bVar = this.f61638l.get(str);
        if (j != -1 && (bVar == null || bVar.f61666g != j)) {
            return null;
        }
        if (bVar != null && bVar.f61665f != null) {
            return null;
        }
        if (!this.f61643q && !this.f61644r) {
            this.f61637k.mo7384b(f61625u).mo7371m(32).mo7384b(str).mo7371m(10);
            this.f61637k.flush();
            if (this.f61640n) {
                return null;
            }
            if (bVar == null) {
                bVar = new C20022b(str);
                this.f61638l.put(str, bVar);
            }
            C20020a aVar = new C20020a(bVar);
            bVar.f61665f = aVar;
            return aVar;
        }
        this.f61632E.execute(this.f61633F);
        return null;
    }

    /* renamed from: c */
    public File m8378c() {
        return this.f61635i;
    }

    /* renamed from: d */
    public synchronized long m8376d() {
        return this.f61629B;
    }

    /* renamed from: a */
    public synchronized void m8386a(long j) {
        this.f61629B = j;
        if (this.f61641o) {
            this.f61632E.execute(this.f61633F);
        }
    }

    /* renamed from: e */
    public synchronized long m8374e() throws IOException {
        m8387a();
        return this.f61630C;
    }

    /* renamed from: a */
    synchronized void m8383a(C20020a aVar, boolean z) throws IOException {
        C20022b bVar = aVar.f61655a;
        if (bVar.f61665f == aVar) {
            if (z && !bVar.f61664e) {
                for (int i = 0; i < this.f61636j; i++) {
                    if (!aVar.f61656b[i]) {
                        aVar.m8357c();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!this.f61634h.mo8172e(bVar.f61663d[i])) {
                        aVar.m8357c();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f61636j; i2++) {
                File file = bVar.f61663d[i2];
                if (!z) {
                    this.f61634h.mo8173d(file);
                } else if (this.f61634h.mo8172e(file)) {
                    File file2 = bVar.f61662c[i2];
                    this.f61634h.mo8176a(file, file2);
                    long j = bVar.f61661b[i2];
                    long f = this.f61634h.mo8171f(file2);
                    bVar.f61661b[i2] = f;
                    this.f61630C = (this.f61630C - j) + f;
                }
            }
            this.f61639m++;
            bVar.f61665f = null;
            if (bVar.f61664e || z) {
                bVar.f61664e = true;
                this.f61637k.mo7384b(f61624t).mo7371m(32);
                this.f61637k.mo7384b(bVar.f61660a);
                bVar.m8354a(this.f61637k);
                this.f61637k.mo7371m(10);
                if (z) {
                    long j2 = this.f61631D;
                    this.f61631D = 1 + j2;
                    bVar.f61666g = j2;
                }
            } else {
                this.f61638l.remove(bVar.f61660a);
                this.f61637k.mo7384b(f61626v).mo7371m(32);
                this.f61637k.mo7384b(bVar.f61660a);
                this.f61637k.mo7371m(10);
            }
            this.f61637k.flush();
            if (this.f61630C > this.f61629B || m8372f()) {
                this.f61632E.execute(this.f61633F);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: f */
    boolean m8372f() {
        int i = this.f61639m;
        return i >= 2000 && i >= this.f61638l.size();
    }

    /* renamed from: c */
    public synchronized boolean m8377c(String str) throws IOException {
        m8387a();
        m8363o();
        m8373e(str);
        C20022b bVar = this.f61638l.get(str);
        if (bVar == null) {
            return false;
        }
        boolean a = m8382a(bVar);
        if (a && this.f61630C <= this.f61629B) {
            this.f61643q = false;
        }
        return a;
    }

    /* renamed from: a */
    boolean m8382a(C20022b bVar) throws IOException {
        if (bVar.f61665f != null) {
            bVar.f61665f.m8361a();
        }
        for (int i = 0; i < this.f61636j; i++) {
            this.f61634h.mo8173d(bVar.f61662c[i]);
            this.f61630C -= bVar.f61661b[i];
            bVar.f61661b[i] = 0;
        }
        this.f61639m++;
        this.f61637k.mo7384b(f61626v).mo7371m(32).mo7384b(bVar.f61660a).mo7371m(10);
        this.f61638l.remove(bVar.f61660a);
        if (m8372f()) {
            this.f61632E.execute(this.f61633F);
        }
        return true;
    }

    /* renamed from: g */
    public synchronized boolean m8371g() {
        return this.f61642p;
    }

    /* renamed from: o */
    private synchronized void m8363o() {
        if (m8371g()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.f61641o) {
            m8363o();
            m8370h();
            this.f61637k.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        C20022b[] bVarArr;
        if (this.f61641o && !this.f61642p) {
            for (C20022b bVar : (C20022b[]) this.f61638l.values().toArray(new C20022b[this.f61638l.size()])) {
                if (bVar.f61665f != null) {
                    bVar.f61665f.m8357c();
                }
            }
            m8370h();
            this.f61637k.close();
            this.f61637k = null;
            this.f61642p = true;
            return;
        }
        this.f61642p = true;
    }

    /* renamed from: h */
    void m8370h() throws IOException {
        while (this.f61630C > this.f61629B) {
            m8382a(this.f61638l.values().iterator().next());
        }
        this.f61643q = false;
    }

    /* renamed from: i */
    public void m8369i() throws IOException {
        close();
        this.f61634h.mo8170g(this.f61635i);
    }

    /* renamed from: j */
    public synchronized void m8368j() throws IOException {
        m8387a();
        for (C20022b bVar : (C20022b[]) this.f61638l.values().toArray(new C20022b[this.f61638l.size()])) {
            m8382a(bVar);
        }
        this.f61643q = false;
    }

    /* renamed from: e */
    private void m8373e(String str) {
        if (!f61622g.matcher(str).matches()) {
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
    }

    /* renamed from: k */
    public synchronized Iterator<C20023c> m8367k() throws IOException {
        m8387a();
        return new Iterator<C20023c>() { // from class: okhttp3.internal.b.d.3

            /* renamed from: a */
            final Iterator<C20022b> f61651a;

            /* renamed from: b */
            C20023c f61652b;

            /* renamed from: c */
            C20023c f61653c;

            {
                this.f61651a = new ArrayList(C20016d.this.f61638l.values()).iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f61652b != null) {
                    return true;
                }
                synchronized (C20016d.this) {
                    if (C20016d.this.f61642p) {
                        return false;
                    }
                    while (this.f61651a.hasNext()) {
                        C20023c a = this.f61651a.next().m8355a();
                        if (a != null) {
                            this.f61652b = a;
                            return true;
                        }
                    }
                    return false;
                }
            }

            /* renamed from: a */
            public C20023c next() {
                if (hasNext()) {
                    this.f61653c = this.f61652b;
                    this.f61652b = null;
                    return this.f61653c;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                C20023c cVar = this.f61653c;
                if (cVar != null) {
                    try {
                        C20016d.this.m8377c(cVar.f61669b);
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        this.f61653c = null;
                        throw th;
                    }
                    this.f61653c = null;
                    return;
                }
                throw new IllegalStateException("remove() before next()");
            }
        };
    }

    /* renamed from: okhttp3.internal.b.d$c */
    /* loaded from: classes3.dex */
    public final class C20023c implements Closeable {

        /* renamed from: b */
        private final String f61669b;

        /* renamed from: c */
        private final long f61670c;

        /* renamed from: d */
        private final AbstractC20204w[] f61671d;

        /* renamed from: e */
        private final long[] f61672e;

        C20023c(String str, long j, AbstractC20204w[] wVarArr, long[] jArr) {
            this.f61669b = str;
            this.f61670c = j;
            this.f61671d = wVarArr;
            this.f61672e = jArr;
        }

        /* renamed from: a */
        public String m8351a() {
            return this.f61669b;
        }

        @Nullable
        /* renamed from: b */
        public C20020a m8348b() throws IOException {
            return C20016d.this.m8384a(this.f61669b, this.f61670c);
        }

        /* renamed from: a */
        public AbstractC20204w m8350a(int i) {
            return this.f61671d[i];
        }

        /* renamed from: b */
        public long m8347b(int i) {
            return this.f61672e[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (AbstractC20204w wVar : this.f61671d) {
                C20026c.m8336a(wVar);
            }
        }
    }

    /* renamed from: okhttp3.internal.b.d$a */
    /* loaded from: classes3.dex */
    public final class C20020a {

        /* renamed from: a */
        final C20022b f61655a;

        /* renamed from: b */
        final boolean[] f61656b;

        /* renamed from: d */
        private boolean f61658d;

        C20020a(C20022b bVar) {
            this.f61655a = bVar;
            this.f61656b = bVar.f61664e ? null : new boolean[C20016d.this.f61636j];
        }

        /* renamed from: a */
        void m8361a() {
            if (this.f61655a.f61665f == this) {
                for (int i = 0; i < C20016d.this.f61636j; i++) {
                    try {
                        C20016d.this.f61634h.mo8173d(this.f61655a.f61663d[i]);
                    } catch (IOException unused) {
                    }
                }
                this.f61655a.f61665f = null;
            }
        }

        /* renamed from: a */
        public AbstractC20204w m8360a(int i) {
            synchronized (C20016d.this) {
                if (this.f61658d) {
                    throw new IllegalStateException();
                } else if (!this.f61655a.f61664e || this.f61655a.f61665f != this) {
                    return null;
                } else {
                    try {
                        return C20016d.this.f61634h.mo8177a(this.f61655a.f61662c[i]);
                    } catch (FileNotFoundException unused) {
                        return null;
                    }
                }
            }
        }

        /* renamed from: b */
        public AbstractC20203v m8358b(int i) {
            synchronized (C20016d.this) {
                if (this.f61658d) {
                    throw new IllegalStateException();
                } else if (this.f61655a.f61665f != this) {
                    return C20188o.m7411a();
                } else {
                    if (!this.f61655a.f61664e) {
                        this.f61656b[i] = true;
                    }
                    try {
                        return new C20024e(C20016d.this.f61634h.mo8175b(this.f61655a.f61663d[i])) { // from class: okhttp3.internal.b.d.a.1
                            @Override // okhttp3.internal.p527b.C20024e
                            /* renamed from: a */
                            protected void mo8346a(IOException iOException) {
                                synchronized (C20016d.this) {
                                    C20020a.this.m8361a();
                                }
                            }
                        };
                    } catch (FileNotFoundException unused) {
                        return C20188o.m7411a();
                    }
                }
            }
        }

        /* renamed from: b */
        public void m8359b() throws IOException {
            synchronized (C20016d.this) {
                if (!this.f61658d) {
                    if (this.f61655a.f61665f == this) {
                        C20016d.this.m8383a(this, true);
                    }
                    this.f61658d = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: c */
        public void m8357c() throws IOException {
            synchronized (C20016d.this) {
                if (!this.f61658d) {
                    if (this.f61655a.f61665f == this) {
                        C20016d.this.m8383a(this, false);
                    }
                    this.f61658d = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        /* renamed from: d */
        public void m8356d() {
            synchronized (C20016d.this) {
                if (!this.f61658d && this.f61655a.f61665f == this) {
                    try {
                        C20016d.this.m8383a(this, false);
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.b.d$b */
    /* loaded from: classes.dex */
    public final class C20022b {

        /* renamed from: a */
        final String f61660a;

        /* renamed from: b */
        final long[] f61661b;

        /* renamed from: c */
        final File[] f61662c;

        /* renamed from: d */
        final File[] f61663d;

        /* renamed from: e */
        boolean f61664e;

        /* renamed from: f */
        C20020a f61665f;

        /* renamed from: g */
        long f61666g;

        C20022b(String str) {
            this.f61660a = str;
            this.f61661b = new long[C20016d.this.f61636j];
            this.f61662c = new File[C20016d.this.f61636j];
            this.f61663d = new File[C20016d.this.f61636j];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < C20016d.this.f61636j; i++) {
                sb.append(i);
                this.f61662c[i] = new File(C20016d.this.f61635i, sb.toString());
                sb.append(".tmp");
                this.f61663d[i] = new File(C20016d.this.f61635i, sb.toString());
                sb.setLength(length);
            }
        }

        /* renamed from: a */
        void m8353a(String[] strArr) throws IOException {
            if (strArr.length == C20016d.this.f61636j) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.f61661b[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw m8352b(strArr);
                    }
                }
                return;
            }
            throw m8352b(strArr);
        }

        /* renamed from: a */
        void m8354a(AbstractC20177d dVar) throws IOException {
            for (long j : this.f61661b) {
                dVar.mo7371m(32).mo7368o(j);
            }
        }

        /* renamed from: b */
        private IOException m8352b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* renamed from: a */
        C20023c m8355a() {
            if (Thread.holdsLock(C20016d.this)) {
                AbstractC20204w[] wVarArr = new AbstractC20204w[C20016d.this.f61636j];
                long[] jArr = (long[]) this.f61661b.clone();
                for (int i = 0; i < C20016d.this.f61636j; i++) {
                    try {
                        wVarArr[i] = C20016d.this.f61634h.mo8177a(this.f61662c[i]);
                    } catch (FileNotFoundException unused) {
                        for (int i2 = 0; i2 < C20016d.this.f61636j && wVarArr[i2] != null; i2++) {
                            C20026c.m8336a(wVarArr[i2]);
                        }
                        try {
                            C20016d.this.m8382a(this);
                            return null;
                        } catch (IOException unused2) {
                            return null;
                        }
                    }
                }
                return new C20023c(this.f61660a, this.f61666g, wVarArr, jArr);
            }
            throw new AssertionError();
        }
    }
}
