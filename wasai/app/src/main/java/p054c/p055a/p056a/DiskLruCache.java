package p054c.p055a.p056a;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import p054c.p055a.p061f.FileSystem;
import p462d.BufferedSink;

/* renamed from: c.a.a.d */
/* loaded from: classes.dex */
public final class DiskLruCache implements Closeable, Flushable {

    /* renamed from: b */
    final FileSystem f4448b;

    /* renamed from: c */
    final int f4449c;

    /* renamed from: d */
    BufferedSink f4450d;

    /* renamed from: e */
    final LinkedHashMap<String, C0830b> f4451e;

    /* renamed from: f */
    int f4452f;

    /* renamed from: g */
    boolean f4453g;

    /* renamed from: h */
    boolean f4454h;

    /* renamed from: i */
    boolean f4455i;

    /* renamed from: k */
    private long f4456k;

    /* renamed from: l */
    private long f4457l;

    /* renamed from: m */
    private long f4458m;

    /* renamed from: n */
    private final Executor f4459n;

    /* renamed from: o */
    private final Runnable f4460o;

    /* renamed from: j */
    static final /* synthetic */ boolean f4447j = !DiskLruCache.class.desiredAssertionStatus();

    /* renamed from: a */
    static final Pattern f4446a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: a */
    synchronized void m21549a(C0829a aVar, boolean z) throws IOException {
        C0830b bVar = aVar.f4461a;
        if (bVar.f4470f == aVar) {
            if (z && !bVar.f4469e) {
                for (int i = 0; i < this.f4449c; i++) {
                    if (!aVar.f4462b[i]) {
                        aVar.m21543b();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                    } else if (!this.f4448b.mo21249b(bVar.f4468d[i])) {
                        aVar.m21543b();
                        return;
                    }
                }
            }
            for (int i2 = 0; i2 < this.f4449c; i2++) {
                File file = bVar.f4468d[i2];
                if (!z) {
                    this.f4448b.mo21251a(file);
                } else if (this.f4448b.mo21249b(file)) {
                    File file2 = bVar.f4467c[i2];
                    this.f4448b.mo21250a(file, file2);
                    long j = bVar.f4466b[i2];
                    long c = this.f4448b.mo21248c(file2);
                    bVar.f4466b[i2] = c;
                    this.f4457l = (this.f4457l - j) + c;
                }
            }
            this.f4452f++;
            bVar.f4470f = null;
            if (bVar.f4469e || z) {
                bVar.f4469e = true;
                this.f4450d.mo243b("CLEAN").mo237k(32);
                this.f4450d.mo243b(bVar.f4465a);
                bVar.m21542a(this.f4450d);
                this.f4450d.mo237k(10);
                if (z) {
                    long j2 = this.f4458m;
                    this.f4458m = 1 + j2;
                    bVar.f4471g = j2;
                }
            } else {
                this.f4451e.remove(bVar.f4465a);
                this.f4450d.mo243b("REMOVE").mo237k(32);
                this.f4450d.mo243b(bVar.f4465a);
                this.f4450d.mo237k(10);
            }
            this.f4450d.flush();
            if (this.f4457l > this.f4456k || m21550a()) {
                this.f4459n.execute(this.f4460o);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    boolean m21550a() {
        int i = this.f4452f;
        return i >= 2000 && i >= this.f4451e.size();
    }

    /* renamed from: a */
    boolean m21548a(C0830b bVar) throws IOException {
        if (bVar.f4470f != null) {
            bVar.f4470f.m21544a();
        }
        for (int i = 0; i < this.f4449c; i++) {
            this.f4448b.mo21251a(bVar.f4467c[i]);
            this.f4457l -= bVar.f4466b[i];
            bVar.f4466b[i] = 0;
        }
        this.f4452f++;
        this.f4450d.mo243b("REMOVE").mo237k(32).mo243b(bVar.f4465a).mo237k(10);
        this.f4451e.remove(bVar.f4465a);
        if (m21550a()) {
            this.f4459n.execute(this.f4460o);
        }
        return true;
    }

    /* renamed from: b */
    public synchronized boolean m21547b() {
        return this.f4454h;
    }

    /* renamed from: d */
    private synchronized void m21545d() {
        if (m21547b()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.f4453g) {
            m21545d();
            m21546c();
            this.f4450d.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        C0830b[] bVarArr;
        if (this.f4453g && !this.f4454h) {
            for (C0830b bVar : (C0830b[]) this.f4451e.values().toArray(new C0830b[this.f4451e.size()])) {
                if (bVar.f4470f != null) {
                    bVar.f4470f.m21543b();
                }
            }
            m21546c();
            this.f4450d.close();
            this.f4450d = null;
            this.f4454h = true;
            return;
        }
        this.f4454h = true;
    }

    /* renamed from: c */
    void m21546c() throws IOException {
        while (this.f4457l > this.f4456k) {
            m21548a(this.f4451e.values().iterator().next());
        }
        this.f4455i = false;
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: c.a.a.d$a */
    /* loaded from: classes.dex */
    public final class C0829a {

        /* renamed from: a */
        final C0830b f4461a;

        /* renamed from: b */
        final boolean[] f4462b;

        /* renamed from: c */
        final /* synthetic */ DiskLruCache f4463c;

        /* renamed from: d */
        private boolean f4464d;

        /* renamed from: a */
        void m21544a() {
            if (this.f4461a.f4470f == this) {
                for (int i = 0; i < this.f4463c.f4449c; i++) {
                    try {
                        this.f4463c.f4448b.mo21251a(this.f4461a.f4468d[i]);
                    } catch (IOException unused) {
                    }
                }
                this.f4461a.f4470f = null;
            }
        }

        /* renamed from: b */
        public void m21543b() throws IOException {
            synchronized (this.f4463c) {
                if (!this.f4464d) {
                    if (this.f4461a.f4470f == this) {
                        this.f4463c.m21549a(this, false);
                    }
                    this.f4464d = true;
                } else {
                    throw new IllegalStateException();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: c.a.a.d$b */
    /* loaded from: classes.dex */
    public final class C0830b {

        /* renamed from: a */
        final String f4465a;

        /* renamed from: b */
        final long[] f4466b;

        /* renamed from: c */
        final File[] f4467c;

        /* renamed from: d */
        final File[] f4468d;

        /* renamed from: e */
        boolean f4469e;

        /* renamed from: f */
        C0829a f4470f;

        /* renamed from: g */
        long f4471g;

        /* renamed from: a */
        void m21542a(BufferedSink dVar) throws IOException {
            for (long j : this.f4466b) {
                dVar.mo237k(32).mo235o(j);
            }
        }
    }
}
